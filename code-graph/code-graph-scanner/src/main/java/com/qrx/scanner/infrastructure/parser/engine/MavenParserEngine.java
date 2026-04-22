package com.qrx.scanner.infrastructure.parser.engine;


import com.qrx.scanner.domain.maven.ArchitectureProject;
import com.qrx.scanner.domain.convert.MavenModelConverter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.maven.model.Model;
import org.apache.maven.model.io.xpp3.MavenXpp3Reader;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Maven 工程解析器
 *
 * <p>负责解析 pom.xml 并转换为平台统一架构模型
 */
public class MavenParserEngine {
    private static final Logger logger = LogManager.getLogger(MavenParserEngine.class);

    private final MavenModelConverter converter;

    public MavenParserEngine(MavenModelConverter converter) {
        this.converter = converter;
    }

    /**
     * 解析 pom.xml
     *
     * @param pomPath pom.xml 路径
     * @return ArchitectureProject
     */
    public ArchitectureProject parse(Path pomPath) {
        if (!Files.exists(pomPath)) {
            throw new IllegalArgumentException("pom.xml does not exist: " + pomPath);
        }

        try (InputStream is = Files.newInputStream(pomPath)) {
            MavenXpp3Reader reader = new MavenXpp3Reader();
            Model model = reader.read(is);
            return converter.convert(model);
        } catch (Exception e) {
            logger.error("Failed to parse pom.xml, path={}", pomPath, e);
            throw new RuntimeException("Parse pom.xml failed", e);
        }
    }
}