package com.qrx.scanner.test;

import com.qrx.scanner.infrastructure.parser.engine.MavenParserEngine;
import com.qrx.scanner.domain.maven.ArchitectureProject;
import com.qrx.scanner.domain.maven.Dependency;
import com.qrx.scanner.domain.convert.MavenModelConverter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.nio.file.Path;

/**
 * 解析引擎测试类
 *
 * @author yourcompany
 * @since 0.1.0
 */
@SpringBootTest
public class MavenEngineTest {
    private static final Logger logger = LogManager.getLogger(MavenEngineTest.class);

    @Test
    void testMavenEngineTest() throws Exception {
        logger.info("Starting MavenEngineTest...");
        MavenParserEngine parser = new MavenParserEngine(new MavenModelConverter());
        ArchitectureProject architectureProject = parser.parse(Path.of("F:\\cursor_workspace\\backend\\pom.xml"));

        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                    Maven 解析结果                              ║");
        System.out.println("╠══════════════════════════════════════════════════════════════╣");
        System.out.printf("║ Project Name: %-47s ║%n", architectureProject.getProjectName());
        System.out.printf("║ Group Id:     %-47s ║%n", architectureProject.getGroupId());
        System.out.printf("║ Artifact Id:  %-47s ║%n", architectureProject.getArtifactId());
        System.out.printf("║ Version:      %-47s ║%n", architectureProject.getVersion());
        int depCount = architectureProject.getDependencies() != null ? architectureProject.getDependencies().size() : 0;
        System.out.printf("║ Dependencies: %-47s ║%n", depCount);
        System.out.println("╚══════════════════════════════════════════════════════════════╝");

        if (architectureProject.getDependencies() != null && !architectureProject.getDependencies().isEmpty()) {
            System.out.println("┌──────────────────────────────────────────────────────────────┐");
            System.out.println("│                        Dependencies                           │");
            System.out.println("├──────────────────────────────────────────────────────────────┤");
            for (Dependency dep : architectureProject.getDependencies()) {
                String depStr = String.format("%s:%s:%s",
                        dep.getGroupId(),
                        dep.getArtifactId(),
                        dep.getVersion() != null ? dep.getVersion() : "N/A");
                System.out.printf("│ %-60s │%n", depStr);
            }
            System.out.println("└──────────────────────────────────────────────────────────────┘");
        }
    }
}