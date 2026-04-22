package com.qrx.scanner.test;

import com.qrx.scanner.infrastructure.parser.engine.JavaParserEngine;
import com.qrx.scanner.infrastructure.parser.matcher.CallChainMatcher;
import com.qrx.scanner.domain.java.CallChain;
import com.qrx.scanner.domain.java.ParseResult;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 解析引擎测试类
 *
 * @author yourcompany
 * @since 0.1.0
 */
@SpringBootTest
class ParserEngineTest {

    @Autowired
    private JavaParserEngine parserEngine;

    @Autowired
    private CallChainMatcher callChainMatcher;

    @Test
    void testParseLocalProject() throws Exception {
        Path srcPath = Paths.get("F:\\cursor_workspace\\backend\\src\\main\\java");

        List<Path> javaFiles = Files.walk(srcPath)
                .filter(Files::isRegularFile)
                .filter(p -> p.toString().endsWith(".java"))
                .collect(Collectors.toList());

        System.out.println("Found " + javaFiles.size() + " Java files");

        ParseResult result = parserEngine.parseBatch(javaFiles, "test-task-001");

        printParseResult(result);

        if (result.getError() != null) {
            System.err.println("Error: " + result.getError());
        }

        List<CallChain> chains = callChainMatcher.buildChains(result);
        System.out.println("Call chains: " + chains.size());
    }

    private void printParseResult(ParseResult result) {
        System.out.println("=== Parse Result ===");
        System.out.println("Controllers: " + result.getControllers().size());
        System.out.println("Services: " + result.getServices().size());
        System.out.println("Mappers: " + result.getMappers().size());
        System.out.println("Entities: " + result.getEntities().size());
        System.out.println("Parse time: " + result.getParseTimeMs() + "ms");
    }
}