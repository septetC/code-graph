package com.qrx.scanner.infrastructure.parser.engine;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ParserConfiguration;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.symbolsolver.JavaSymbolSolver;
import com.github.javaparser.symbolsolver.resolution.typesolvers.CombinedTypeSolver;
import com.github.javaparser.symbolsolver.resolution.typesolvers.JavaParserTypeSolver;
import com.github.javaparser.symbolsolver.resolution.typesolvers.ReflectionTypeSolver;
import com.qrx.scanner.infrastructure.parser.classifier.JavaFileClassifier;
import com.qrx.scanner.infrastructure.parser.extractor.ControllerExtractor;
import com.qrx.scanner.infrastructure.parser.extractor.EntityExtractor;
import com.qrx.scanner.infrastructure.parser.extractor.MapperExtractor;
import com.qrx.scanner.infrastructure.parser.extractor.ServiceExtractor;
import com.qrx.scanner.infrastructure.parser.config.ParserProperties;
import com.qrx.scanner.infrastructure.common.constant.ParserConstant;
import com.qrx.scanner.domain.java.ParseResult;
import com.qrx.scanner.domain.java.ParsedFile;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.stream.Collectors;

/**
 * Java解析引擎核心类
 * <p>
 * 负责批量解析Java源文件，提取Controller、Service、Mapper、Entity等信息
 *
 * @author yourcompany
 * @since 0.1.0
 */
@Component
@RequiredArgsConstructor
public class JavaParserEngine {
    private static final Logger logger = LogManager.getLogger(JavaParserEngine.class);

    private final ParserProperties parserProperties;
    private final JavaFileClassifier classifier;
    private final ControllerExtractor controllerExtractor;
    private final ServiceExtractor serviceExtractor;
    private final MapperExtractor mapperExtractor;
    private final EntityExtractor entityExtractor;

    private JavaParser javaParser;
    private ForkJoinPool parsePool;

    /**
     * 初始化解析器
     */
    @PostConstruct
    public void init() {
        this.parsePool = new ForkJoinPool(parserProperties.getThreadPool().getCoreSize());
        this.javaParser = createJavaParser();
        logger.info("JavaParserEngine initialized with {} threads",
                parserProperties.getThreadPool().getCoreSize());
    }

    /**
     * 创建JavaParser实例
     *
     * @return JavaParser实例
     */
    private JavaParser createJavaParser() {
        CombinedTypeSolver typeSolver = new CombinedTypeSolver();
        typeSolver.add(new ReflectionTypeSolver());

        try {
            typeSolver.add(new JavaParserTypeSolver(Path.of("src/main/java").toFile()));
        } catch (Exception e) {
            logger.warn("Could not add source root to type solver: {}", e.getMessage());
        }

        ParserConfiguration config = new ParserConfiguration()
                .setSymbolResolver(new JavaSymbolSolver(typeSolver))
                .setLanguageLevel(ParserConfiguration.LanguageLevel.JAVA_17);

        return new JavaParser(config);
    }

    /**
     * 批量解析Java文件
     *
     * @param javaFiles Java文件路径列表
     * @param taskId    任务ID
     * @return 解析结果
     */
    public ParseResult parseBatch(List<Path> javaFiles, String taskId) {
        long startTime = System.currentTimeMillis();
        ParseResult result = new ParseResult();

        if (javaFiles == null || javaFiles.isEmpty()) {
            logger.warn("Task {}: No Java files to parse", taskId);
            return result;
        }

        try {
            List<ParsedFile> parsedFiles = parsePool.submit(() ->
                    javaFiles.parallelStream()
                            .map(this::parseFileSafely)
                            .filter(Objects::nonNull)
                            .collect(Collectors.toList())
            ).get(parserProperties.getParseTimeoutSeconds(), TimeUnit.SECONDS);

            for (ParsedFile file : parsedFiles) {
                classifyAndAdd(result, file);
            }

            logParseStatistics(taskId, parsedFiles.size(), result);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.error("Task {}: Parse interrupted", taskId, e);
            result.setError("解析任务被中断");
        } catch (ExecutionException e) {
            logger.error("Task {}: Parse execution failed", taskId, e);
            result.setError("解析执行失败: " + e.getCause().getMessage());
        } catch (TimeoutException e) {
            logger.error("Task {}: Parse timeout after {} seconds", taskId,
                    parserProperties.getParseTimeoutSeconds());
            result.setError("解析超时");
        } catch (Exception e) {
            logger.error("Task {}: Parse batch failed", taskId, e);
            result.setError(e.getMessage());
        }

        result.setParseTimeMs(System.currentTimeMillis() - startTime);
        return result;
    }

    /**
     * 安全解析单个文件
     *
     * @param filePath 文件路径
     * @return 解析后的文件，失败返回null
     */
    private ParsedFile parseFileSafely(Path filePath) {
        try {
            if (shouldSkip(filePath)) {
                return null;
            }

            String content = readFileWithFallbackEncoding(filePath);
            if (content == null || content.trim().isEmpty()) {
                logger.debug("Empty file: {}", filePath);
                return null;
            }

            if (!isValidJavaFile(content)) {
                logger.debug("Skipping non-java content: {}", filePath);
                return null;
            }

            Optional<CompilationUnit> cuOpt = javaParser.parse(content).getResult();

            return cuOpt.map(cu -> ParsedFile.builder()
                    .filePath(filePath)
                    .compilationUnit(cu)
                    .build()).orElse(null);

        } catch (AssertionError e) {
            logger.debug("JavaParser assertion error in file: {} - {}", filePath, e.getMessage());
            return null;
        } catch (Exception e) {
            String errorMsg = e.getMessage();
            if (errorMsg != null && errorMsg.contains("Unable to categorise token")) {
                logger.debug("Token categorization error in file: {}", filePath);
            } else {
                logger.debug("Parse error in file: {} - {}", filePath, errorMsg);
            }
            return null;
        }
    }

    /**
     * 尝试多种编码读取文件
     *
     * @param filePath 文件路径
     * @return 文件内容，失败返回null
     */
    private String readFileWithFallbackEncoding(Path filePath) {
        // 首先读取原始字节
        byte[] bytes;
        try {
            bytes = Files.readAllBytes(filePath);
        } catch (IOException e) {
            logger.debug("Failed to read file bytes: {}", filePath);
            return null;
        }

        if (bytes.length == 0) {
            return null;
        }

        // 1. 检查并处理 BOM 头
        String content = handleBomAndDecode(bytes);
        if (content != null && isValidContent(content)) {
            logger.debug("Successfully read with BOM handling: {}", filePath);
            return content;
        }

        // 2. 尝试各种编码
        String[] charsetNames = {"UTF-8", "GBK", "GB2312", "GB18030", "ISO-8859-1", "windows-1252"};

        for (String charsetName : charsetNames) {
            try {
                Charset charset = Charset.forName(charsetName);
                String decoded = new String(bytes, charset);

                // 移除可能的 BOM 头
                if (decoded.startsWith("\uFEFF")) {
                    decoded = decoded.substring(1);
                }

                if (isValidContent(decoded)) {
                    // 验证是否包含正常的 Java 关键字
                    if (decoded.contains("package ") || decoded.contains("import ")
                            || decoded.contains("class ") || decoded.contains("interface ")) {
                        logger.debug("Successfully read with charset {}: {}", charsetName, filePath);
                        return decoded;
                    }
                }
            } catch (Exception e) {
                continue;
            }
        }

        logger.warn("Failed to read file with any encoding: {}", filePath);
        return null;
    }

    /**
     * 处理 BOM 头并解码
     */
    private String handleBomAndDecode(byte[] bytes) {
        if (bytes.length >= 3
                && bytes[0] == (byte) 0xEF
                && bytes[1] == (byte) 0xBB
                && bytes[2] == (byte) 0xBF) {
            // UTF-8 BOM
            return new String(bytes, 3, bytes.length - 3, StandardCharsets.UTF_8);
        }

        if (bytes.length >= 2
                && bytes[0] == (byte) 0xFE
                && bytes[1] == (byte) 0xFF) {
            // UTF-16 BE BOM
            return new String(bytes, 2, bytes.length - 2, StandardCharsets.UTF_16BE);
        }

        if (bytes.length >= 2
                && bytes[0] == (byte) 0xFF
                && bytes[1] == (byte) 0xFE) {
            // UTF-16 LE BOM
            return new String(bytes, 2, bytes.length - 2, StandardCharsets.UTF_16LE);
        }

        // 无 BOM，尝试 UTF-8
        String content = new String(bytes, StandardCharsets.UTF_8);
        if (isValidContent(content)) {
            return content;
        }

        return null;
    }

    /**
     * 验证内容是否有效（无明显乱码）
     */
    private boolean isValidContent(String content) {
        if (content == null || content.isEmpty()) {
            return false;
        }

        // 检查是否包含大量乱码字符
        long replacementCharCount = content.chars()
                .filter(ch -> ch == 0xFFFD || ch == '�' || ch == '锟' || ch == '斤')
                .count();

        // 如果乱码字符超过总字符的 5%，认为无效
        if (replacementCharCount * 20 > content.length()) {
            return false;
        }

        // 检查是否包含基本可打印字符
        int printableCount = 0;
        for (char c : content.toCharArray()) {
            if (c >= 32 && c <= 126 || c == '\n' || c == '\r' || c == '\t' || c > 255) {
                printableCount++;
            }
        }

        // 可打印字符应该占大多数
        return printableCount * 100 / content.length() > 50;
    }

    /**
     * 快速检查是否为有效的Java文件
     *
     * @param content 文件内容
     * @return true-有效
     */
    private boolean isValidJavaFile(String content) {
        if (content == null || content.trim().isEmpty()) {
            return false;
        }
        String trimmed = content.trim();
        return trimmed.contains("package ")
                || trimmed.contains("import ")
                || trimmed.contains("class ")
                || trimmed.contains("interface ")
                || trimmed.contains("enum ")
                || trimmed.contains("@interface ");
    }

    /**
     * 判断是否跳过该文件
     *
     * @param filePath 文件路径
     * @return true-跳过
     */
    private boolean shouldSkip(Path filePath) {
        String fileName = filePath.getFileName().toString();

        // 跳过测试文件
        if (fileName.endsWith(ParserConstant.FileSuffix.TEST + ParserConstant.FileSuffix.JAVA)
                || fileName.endsWith(ParserConstant.FileSuffix.TESTS + ParserConstant.FileSuffix.JAVA)) {
            return true;
        }

        // 跳过非Java文件
        if (!fileName.endsWith(ParserConstant.FileSuffix.JAVA)) {
            return true;
        }

        // 跳过已知有问题的文件（可配置）
        Set<String> problemFiles = Set.of();
        if (problemFiles.contains(fileName)) {
            logger.info("Skipping known problematic file: {}", filePath);
            return true;
        }

        return false;
    }

    /**
     * 分类并添加到结果集
     *
     * @param result 解析结果
     * @param file   解析后的文件
     */
    private void classifyAndAdd(ParseResult result, ParsedFile file) {
        CompilationUnit cu = file.getCompilationUnit();
        Path filePath = file.getFilePath();

        // 添加详细的调试日志
        logger.debug("Processing file: {}", filePath);

        Optional<com.github.javaparser.ast.PackageDeclaration> pkgOpt = cu.getPackageDeclaration();
        String packageName = pkgOpt.map(pd -> pd.getNameAsString()).orElse("");

        // 如果包名为空，记录警告
        if (packageName.isEmpty()) {
            logger.warn("Empty package name for file: {}", filePath);
            // 检查文件是否真的有 package 语句
            if (cu.toString().contains("package ")) {
                logger.warn("File contains 'package' but JavaParser failed to extract it: {}", filePath);
            }
        }

        List<ClassOrInterfaceDeclaration> classes = cu.findAll(ClassOrInterfaceDeclaration.class);
        logger.debug("Found {} classes/interfaces in {}", classes.size(), filePath.getFileName());

        for (ClassOrInterfaceDeclaration clazz : classes) {
            String className = clazz.getNameAsString();
            logger.debug("Checking class: {}", className);

            boolean isController = classifier.isController(clazz);
            boolean isService = classifier.isService(clazz);
            boolean isMapper = classifier.isMapper(clazz);
            boolean isEntity = classifier.isEntity(clazz);

            logger.debug("  - isController: {}, isService: {}, isMapper: {}, isEntity: {}",
                    isController, isService, isMapper, isEntity);

            if (isController) {
                result.getControllers().add(controllerExtractor.extract(clazz, packageName));
                logger.debug("Added as Controller: {}", className);
            } else if (isService) {
                result.getServices().add(serviceExtractor.extract(clazz, packageName));
                logger.debug("Added as Service: {}", className);
            } else if (isMapper) {
                processMapperClass(result, clazz, packageName, className, filePath);
                logger.debug("Added as Mapper: {}", className);
            } else if (isEntity) {
                result.getEntities().add(entityExtractor.extract(clazz, packageName));
                logger.debug("Added as Entity: {}", className);
            } else {
                logger.debug("Skipped (no matching type): {}", className);
            }
        }
    }

    /**
     * 处理Mapper类
     *
     * @param result      解析结果
     * @param clazz       类声明
     * @param packageName 包名
     * @param className   类名
     * @param filePath    文件路径
     */
    private void processMapperClass(ParseResult result, ClassOrInterfaceDeclaration clazz,
                                    String packageName, String className, Path filePath) {
        String fullClassName = packageName.isEmpty()
                ? className
                : packageName + "." + className;

        Path xmlPath = findMapperXmlFile(filePath, fullClassName);

        if (xmlPath != null) {
            logger.debug("Found XML for mapper: {} -> {}", fullClassName, xmlPath);
        } else {
            logger.debug("No XML found for mapper: {}", fullClassName);
        }

        result.getMappers().add(mapperExtractor.extract(clazz, packageName, xmlPath));
    }

    /**
     * 查找Mapper对应的XML文件
     *
     * @param javaFile  Java文件路径
     * @param className 完整类名
     * @return XML文件路径，找不到返回null
     */
    private Path findMapperXmlFile(Path javaFile, String className) {
        String xmlFileName = className.replace(".", "/") + ".xml";

        Path projectRoot = findProjectRoot(javaFile);
        if (projectRoot == null) {
            return null;
        }

        List<String> searchPaths = Arrays.asList(
                "src/main/resources/mapper",
                "src/main/resources/mybatis",
                "src/main/resources/mappers",
                "src/main/resources"
        );

        // 1. 先尝试完整路径
        for (String searchPath : searchPaths) {
            Path xmlPath = projectRoot.resolve(searchPath).resolve(xmlFileName);
            if (Files.exists(xmlPath)) {
                return xmlPath;
            }
        }

        // 2. 再尝试只用简单文件名搜索
        String simpleFileName = className.substring(className.lastIndexOf('.') + 1) + ".xml";
        for (String searchPath : searchPaths) {
            try {
                Path searchDir = projectRoot.resolve(searchPath);
                if (Files.exists(searchDir)) {
                    Optional<Path> found = Files.walk(searchDir, 3)
                            .filter(Files::isRegularFile)
                            .filter(p -> p.getFileName().toString().equals(simpleFileName))
                            .findFirst();
                    if (found.isPresent()) {
                        return found.get();
                    }
                }
            } catch (IOException e) {
                logger.debug("Error searching for XML file: {}", e.getMessage());
            }
        }

        return null;
    }

    /**
     * 查找项目根目录
     *
     * @param filePath 文件路径
     * @return 项目根目录，找不到返回null
     */
    private Path findProjectRoot(Path filePath) {
        Path current = filePath;
        while (current != null) {
            if (Files.exists(current.resolve("pom.xml"))
                    || Files.exists(current.resolve("build.gradle"))
                    || Files.exists(current.resolve(".git"))) {
                return current;
            }
            current = current.getParent();
        }
        return null;
    }

    /**
     * 记录解析统计信息
     *
     * @param taskId    任务ID
     * @param fileCount 文件数量
     * @param result    解析结果
     */
    private void logParseStatistics(String taskId, int fileCount, ParseResult result) {
        logger.info("Task {}: Parsed {} files, found {} controllers, {} services, {} mappers, {} entities",
                taskId,
                fileCount,
                result.getControllers().size(),
                result.getServices().size(),
                result.getMappers().size(),
                result.getEntities().size());
    }
}