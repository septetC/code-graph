package com.qrx.scanner.infrastructure.parser.extractor;

import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.qrx.scanner.domain.java.ParsedMapper;
import com.qrx.scanner.domain.java.ParsedMapperMethod;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Component;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Mapper信息提取器
 * <p>
 * 支持解析 MyBatis Mapper 接口的方法签名、注解 SQL 和 XML 映射文件
 *
 * @author yourcompany
 * @since 0.1.0
 */
@Component
@RequiredArgsConstructor
public class MapperExtractor {
    private static final Logger logger = LogManager.getLogger(MapperExtractor.class);

    /**
     * SQL 关键字集合
     */
    private static final Set<String> SQL_KEYWORDS = Set.of(
            "SELECT", "INSERT", "UPDATE", "DELETE", "FROM", "WHERE",
            "JOIN", "LEFT", "RIGHT", "INNER", "OUTER", "ON", "AS",
            "ORDER", "GROUP", "HAVING", "LIMIT", "OFFSET", "UNION",
            "SET", "VALUES", "INTO", "DISTINCT", "COUNT", "SUM", "AVG"
    );

    /**
     * 提取Mapper信息（无XML文件）
     *
     * @param clazz       类声明
     * @param packageName 包名
     * @return Mapper信息
     */
    public ParsedMapper extract(ClassOrInterfaceDeclaration clazz, String packageName) {
        return extract(clazz, packageName, null);
    }

    /**
     * 提取Mapper信息（支持XML文件）
     *
     * @param clazz       类声明
     * @param packageName 包名
     * @param xmlPath     XML文件路径（可为null）
     * @return Mapper信息
     */
    public ParsedMapper extract(ClassOrInterfaceDeclaration clazz, String packageName, Path xmlPath) {
        String className = clazz.getNameAsString();

        // 解析XML（如果存在）
        Map<String, XmlMethodInfo> xmlMethodInfoMap = parseXmlFile(xmlPath);

        // 解析接口方法
        List<ParsedMapperMethod> methods = clazz.getMethods().stream()
                .map(method -> extractMethod(method, xmlMethodInfoMap))
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

        logger.debug("Extracted mapper: {}, methods: {}, xmlMethods: {}",
                className, methods.size(), xmlMethodInfoMap.size());

        return ParsedMapper.builder()
                .className(className)
                .packageName(packageName)
                .methods(methods)
                .build();
    }

    /**
     * 解析XML文件
     *
     * @param xmlPath XML文件路径
     * @return 方法名 -> XML方法信息的映射
     */
    private Map<String, XmlMethodInfo> parseXmlFile(Path xmlPath) {
        if (xmlPath == null || !Files.exists(xmlPath)) {
            return Collections.emptyMap();
        }

        Map<String, XmlMethodInfo> result = new HashMap<>();

        try (InputStream is = Files.newInputStream(xmlPath)) {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(false);
            factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);

            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(is);
            Element root = doc.getDocumentElement();

            // 获取 namespace
            String namespace = root.getNamespaceURI();

            NodeList children = root.getChildNodes();
            for (int i = 0; i < children.getLength(); i++) {
                Node node = children.item(i);
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element elem = (Element) node;
                    String tagName = elem.getTagName();

                    // 处理各种 SQL 标签
                    if (isSqlTag(tagName)) {
                        String methodId = elem.getAttribute("id");
                        if (methodId != null && !methodId.isEmpty()) {
                            String sqlContent = elem.getTextContent();
                            String sqlType = tagName.toUpperCase();
                            List<String> tables = extractTableNamesFromSql(sqlType, sqlContent);

                            result.put(methodId, new XmlMethodInfo(sqlType, sqlContent, tables));
                        }
                    }
                }
            }

        } catch (Exception e) {
            logger.debug("Failed to parse MyBatis XML: {} - {}", xmlPath, e.getMessage());
        }

        return result;
    }

    /**
     * 判断是否为SQL标签
     *
     * @param tagName 标签名
     * @return true-是SQL标签
     */
    private boolean isSqlTag(String tagName) {
        return "select".equals(tagName)
                || "insert".equals(tagName)
                || "update".equals(tagName)
                || "delete".equals(tagName);
    }

    /**
     * 提取单个方法信息
     *
     * @param method          方法声明
     * @param xmlMethodInfoMap XML方法信息映射
     * @return Mapper方法信息
     */
    private ParsedMapperMethod extractMethod(MethodDeclaration method,
                                             Map<String, XmlMethodInfo> xmlMethodInfoMap) {
        String methodName = method.getNameAsString();

        // 1. 检查是否有注解SQL
        AnnotationSqlInfo annotationSqlInfo = extractAnnotationSql(method);

        // 2. 检查是否有XML配置
        XmlMethodInfo xmlMethodInfo = xmlMethodInfoMap.get(methodName);

        // 3. 确定SQL类型
        String sqlType = determineSqlType(methodName, annotationSqlInfo, xmlMethodInfo);

        // 4. 收集操作的表名
        List<String> operatedTables = new ArrayList<>();
        if (annotationSqlInfo != null && !annotationSqlInfo.getTables().isEmpty()) {
            operatedTables.addAll(annotationSqlInfo.getTables());
        }
        if (xmlMethodInfo != null && !xmlMethodInfo.getTables().isEmpty()) {
            operatedTables.addAll(xmlMethodInfo.getTables());
        }
        operatedTables = operatedTables.stream().distinct().collect(Collectors.toList());

        // 5. 提取参数信息
        List<String> parameters = extractParameters(method);

        return ParsedMapperMethod.builder()
                .methodName(methodName)
                .sqlType(sqlType)
                .operatedTables(operatedTables)
                .operatedFields(new ArrayList<>())
                .parameters(parameters)
                .hasAnnotationSql(annotationSqlInfo != null)
                .hasXmlSql(xmlMethodInfo != null)
                .build();
    }

    /**
     * 从注解中提取SQL信息
     *
     * @param method 方法声明
     * @return 注解SQL信息
     */
    private AnnotationSqlInfo extractAnnotationSql(MethodDeclaration method) {
        // 检查 MyBatis 常用注解
        String[] annotations = {"Select", "Insert", "Update", "Delete"};

        for (String annoName : annotations) {
            Optional<com.github.javaparser.ast.expr.AnnotationExpr> annoOpt =
                    method.getAnnotationByName(annoName);

            if (annoOpt.isPresent()) {
                String sql = extractSqlFromAnnotation(annoOpt.get());
                if (sql != null && !sql.isEmpty()) {
                    List<String> tables = extractTableNamesFromSql(annoName.toUpperCase(), sql);
                    return new AnnotationSqlInfo(annoName.toUpperCase(), sql, tables);
                }
            }
        }

        return null;
    }

    /**
     * 从注解中提取SQL语句
     *
     * @param annotation 注解表达式
     * @return SQL语句
     */
    private String extractSqlFromAnnotation(com.github.javaparser.ast.expr.AnnotationExpr annotation) {
        if (annotation.isNormalAnnotationExpr()) {
            return annotation.asNormalAnnotationExpr().getPairs().stream()
                    .filter(p -> p.getNameAsString().equals("value")
                            || p.getNameAsString().isEmpty())
                    .findFirst()
                    .map(p -> p.getValue().toString().replaceAll("^\"|\"$", ""))
                    .orElse("");
        } else if (annotation.isSingleMemberAnnotationExpr()) {
            return annotation.asSingleMemberAnnotationExpr()
                    .getMemberValue().toString().replaceAll("^\"|\"$", "");
        }
        return "";
    }

    /**
     * 确定SQL类型
     *
     * @param methodName       方法名
     * @param annotationSqlInfo 注解SQL信息
     * @param xmlMethodInfo     XML方法信息
     * @return SQL类型
     */
    private String determineSqlType(String methodName,
                                    AnnotationSqlInfo annotationSqlInfo,
                                    XmlMethodInfo xmlMethodInfo) {
        // 优先使用注解类型
        if (annotationSqlInfo != null) {
            return annotationSqlInfo.getSqlType();
        }

        // 其次使用XML类型
        if (xmlMethodInfo != null) {
            return xmlMethodInfo.getSqlType();
        }

        // 最后根据方法名推测
        return guessSqlTypeByMethodName(methodName);
    }

    /**
     * 根据方法名推测SQL类型
     *
     * @param methodName 方法名
     * @return SQL类型
     */
    private String guessSqlTypeByMethodName(String methodName) {
        String name = methodName.toLowerCase();

        if (name.startsWith("find") || name.startsWith("get")
                || name.startsWith("query") || name.startsWith("select")
                || name.startsWith("list") || name.startsWith("count")
                || name.startsWith("search") || name.startsWith("load")) {
            return "SELECT";
        }
        if (name.startsWith("insert") || name.startsWith("save")
                || name.startsWith("add") || name.startsWith("create")) {
            return "INSERT";
        }
        if (name.startsWith("update") || name.startsWith("modify")
                || name.startsWith("change") || name.startsWith("edit")) {
            return "UPDATE";
        }
        if (name.startsWith("delete") || name.startsWith("remove")
                || name.startsWith("del")) {
            return "DELETE";
        }

        return "UNKNOWN";
    }

    /**
     * 从SQL语句中提取表名
     *
     * @param sqlType SQL类型
     * @param sql     SQL语句
     * @return 表名列表
     */
    private List<String> extractTableNamesFromSql(String sqlType, String sql) {
        if (sql == null || sql.trim().isEmpty()) {
            return Collections.emptyList();
        }

        List<String> tables = new ArrayList<>();
        String upperSql = sql.toUpperCase().replaceAll("\\s+", " ").trim();

        switch (sqlType.toUpperCase()) {
            case "INSERT":
                extractFromInsert(upperSql, tables);
                break;
            case "UPDATE":
                extractFromUpdate(upperSql, tables);
                break;
            case "DELETE":
                extractFromDelete(upperSql, tables);
                break;
            case "SELECT":
                extractFromSelect(upperSql, tables);
                break;
            default:
                break;
        }

        return tables.stream()
                .map(t -> t.replace("`", "")
                        .replace("\"", "")
                        .replace("'", "")
                        .replace("[", "")
                        .replace("]", ""))
                .filter(t -> !t.isEmpty() && !isSqlKeyword(t))
                .distinct()
                .collect(Collectors.toList());
    }

    /**
     * 从INSERT语句提取表名
     */
    private void extractFromInsert(String upperSql, List<String> tables) {
        int intoIdx = upperSql.indexOf("INTO ");
        if (intoIdx >= 0) {
            String afterInto = upperSql.substring(intoIdx + 5).trim();
            int endIdx = findFirstOf(afterInto, ' ', '(', '\n', '\r');
            if (endIdx > 0) {
                tables.add(afterInto.substring(0, endIdx).trim());
            }
        }
    }

    /**
     * 从UPDATE语句提取表名
     */
    private void extractFromUpdate(String upperSql, List<String> tables) {
        int updateIdx = upperSql.indexOf("UPDATE ");
        if (updateIdx >= 0) {
            String afterUpdate = upperSql.substring(updateIdx + 7).trim();
            int endIdx = findFirstOf(afterUpdate, ' ', '\n', '\r');
            int setIdx = afterUpdate.indexOf(" SET");
            if (setIdx >= 0 && setIdx < endIdx) {
                endIdx = setIdx;
            }
            if (endIdx > 0) {
                tables.add(afterUpdate.substring(0, endIdx).trim());
            }
        }
    }

    /**
     * 从DELETE语句提取表名
     */
    private void extractFromDelete(String upperSql, List<String> tables) {
        int fromIdx = upperSql.indexOf("FROM ");
        if (fromIdx >= 0) {
            String afterFrom = upperSql.substring(fromIdx + 5).trim();
            int endIdx = findFirstOf(afterFrom, ' ', '\n', '\r');
            int whereIdx = afterFrom.indexOf(" WHERE");
            if (whereIdx >= 0 && whereIdx < endIdx) {
                endIdx = whereIdx;
            }
            if (endIdx > 0) {
                tables.add(afterFrom.substring(0, endIdx).trim());
            }
        }
    }

    /**
     * 从SELECT语句提取表名
     */
    private void extractFromSelect(String upperSql, List<String> tables) {
        int fromIdx = upperSql.indexOf("FROM ");
        if (fromIdx < 0) {
            return;
        }

        String afterFrom = upperSql.substring(fromIdx + 5);
        int endIdx = findEndOfFromClause(afterFrom);
        String tablePart = afterFrom.substring(0, endIdx);

        // 处理 JOIN
        extractJoinTables(tablePart, tables);

        // 处理逗号分隔的多表
        for (String part : tablePart.split(",")) {
            String table = part.trim().split(" ")[0].split("\\(")[0];
            if (!table.isEmpty() && !table.startsWith("JOIN") && !table.startsWith("LEFT")
                    && !table.startsWith("RIGHT") && !table.startsWith("INNER")) {
                tables.add(table);
            }
        }
    }

    /**
     * 提取JOIN中的表名
     */
    private void extractJoinTables(String sql, List<String> tables) {
        String upperSql = sql.toUpperCase();
        String[] joinKeywords = {" JOIN ", " LEFT JOIN ", " RIGHT JOIN ", " INNER JOIN ", " OUTER JOIN "};

        for (String keyword : joinKeywords) {
            int idx = 0;
            while ((idx = upperSql.indexOf(keyword, idx)) >= 0) {
                idx += keyword.length();
                String afterJoin = upperSql.substring(idx).trim();
                int endIdx = findFirstOf(afterJoin, ' ', '\n', '\r', '(');
                if (endIdx > 0) {
                    String table = afterJoin.substring(0, endIdx).trim();
                    if (!isSqlKeyword(table)) {
                        tables.add(table);
                    }
                }
            }
        }
    }

    /**
     * 查找FROM子句的结束位置
     */
    private int findEndOfFromClause(String sql) {
        String upperSql = sql.toUpperCase();
        int whereIdx = upperSql.indexOf(" WHERE");
        int groupIdx = upperSql.indexOf(" GROUP BY");
        int orderIdx = upperSql.indexOf(" ORDER BY");
        int limitIdx = upperSql.indexOf(" LIMIT");
        int havingIdx = upperSql.indexOf(" HAVING");
        int unionIdx = upperSql.indexOf(" UNION");

        int endIdx = sql.length();
        endIdx = Math.min(endIdx, whereIdx >= 0 ? whereIdx : Integer.MAX_VALUE);
        endIdx = Math.min(endIdx, groupIdx >= 0 ? groupIdx : Integer.MAX_VALUE);
        endIdx = Math.min(endIdx, orderIdx >= 0 ? orderIdx : Integer.MAX_VALUE);
        endIdx = Math.min(endIdx, limitIdx >= 0 ? limitIdx : Integer.MAX_VALUE);
        endIdx = Math.min(endIdx, havingIdx >= 0 ? havingIdx : Integer.MAX_VALUE);
        endIdx = Math.min(endIdx, unionIdx >= 0 ? unionIdx : Integer.MAX_VALUE);

        return endIdx;
    }

    /**
     * 查找第一个匹配字符的位置
     */
    private int findFirstOf(String str, char... chars) {
        int minIdx = Integer.MAX_VALUE;
        for (char c : chars) {
            int idx = str.indexOf(c);
            if (idx >= 0 && idx < minIdx) {
                minIdx = idx;
            }
        }
        return minIdx == Integer.MAX_VALUE ? str.length() : minIdx;
    }

    /**
     * 判断是否为SQL关键字
     */
    private boolean isSqlKeyword(String word) {
        return SQL_KEYWORDS.contains(word.toUpperCase());
    }

    /**
     * 提取方法参数
     *
     * @param method 方法声明
     * @return 参数列表
     */
    private List<String> extractParameters(MethodDeclaration method) {
        return method.getParameters().stream()
                .map(p -> {
                    String paramType = p.getType().asString();
                    String paramName = p.getNameAsString();
                    return paramType + " " + paramName;
                })
                .collect(Collectors.toList());
    }

    // ==================== 内部类 ====================

    /**
     * XML方法信息
     */
    private static class XmlMethodInfo {
        private final String sqlType;
        private final String sqlContent;
        private final List<String> tables;

        public XmlMethodInfo(String sqlType, String sqlContent, List<String> tables) {
            this.sqlType = sqlType;
            this.sqlContent = sqlContent;
            this.tables = tables;
        }

        public String getSqlType() {
            return sqlType;
        }

        public String getSqlContent() {
            return sqlContent;
        }

        public List<String> getTables() {
            return tables;
        }
    }

    /**
     * 注解SQL信息
     */
    private static class AnnotationSqlInfo {
        private final String sqlType;
        private final String sqlContent;
        private final List<String> tables;

        public AnnotationSqlInfo(String sqlType, String sqlContent, List<String> tables) {
            this.sqlType = sqlType;
            this.sqlContent = sqlContent;
            this.tables = tables;
        }

        public String getSqlType() {
            return sqlType;
        }

        public String getSqlContent() {
            return sqlContent;
        }

        public List<String> getTables() {
            return tables;
        }
    }
}