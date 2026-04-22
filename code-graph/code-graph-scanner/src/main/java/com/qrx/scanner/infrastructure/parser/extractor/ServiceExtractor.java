package com.qrx.scanner.infrastructure.parser.extractor;


import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.expr.MethodCallExpr;
import com.qrx.scanner.infrastructure.common.constant.ParserConstant;
import com.qrx.scanner.domain.java.ParsedService;
import com.qrx.scanner.domain.java.ParsedServiceMethod;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Service信息提取器
 *
 * @author yourcompany
 * @since 0.1.0
 */
@Component
public class ServiceExtractor {
    private static final Logger logger = LogManager.getLogger(ServiceExtractor.class);

    /**
     * 提取Service信息
     *
     * @param clazz       类声明
     * @param packageName 包名
     * @return Service信息
     */
    public ParsedService extract(ClassOrInterfaceDeclaration clazz, String packageName) {
        logger.debug("Extracting Service information from: {}.{}", packageName, clazz.getNameAsString());
        boolean hasTransactional = checkTransactional(clazz);

        List<ParsedServiceMethod> methods = clazz.getMethods().stream()
                .filter(m -> m.isPublic() && !m.isStatic())
                .map(this::extractServiceMethod)
                .collect(Collectors.toList());

        ParsedService service = ParsedService.builder()
                .className(clazz.getNameAsString())
                .packageName(packageName)
                .methods(methods)
                .hasTransactional(hasTransactional)
                .build();
        
        logger.debug("Extracted Service: {} with {} methods", service.getClassName(), methods.size());
        return service;
    }

    /**
     * 检查是否有事务注解
     *
     * @param clazz 类声明
     * @return true-有事务注解
     */
    private boolean checkTransactional(ClassOrInterfaceDeclaration clazz) {
        return clazz.getAnnotationByName(ParserConstant.Annotation.TRANSACTIONAL).isPresent()
                || clazz.getMethods().stream()
                .anyMatch(m -> m.getAnnotationByName(ParserConstant.Annotation.TRANSACTIONAL).isPresent());
    }

    /**
     * 提取Service方法信息
     *
     * @param method 方法声明
     * @return Service方法信息
     */
    private ParsedServiceMethod extractServiceMethod(MethodDeclaration method) {
        List<String> calledMappers = extractMapperCalls(method);

        List<String> parameters = method.getParameters().stream()
                .map(p -> p.getType().asString())
                .collect(Collectors.toList());

        return ParsedServiceMethod.builder()
                .methodName(method.getNameAsString())
                .returnType(method.getType().asString())
                .parameters(parameters)
                .calledMappers(calledMappers)
                .executedSqls(new ArrayList<>())
                .build();
    }

    /**
     * 提取Mapper调用
     *
     * @param method 方法声明
     * @return Mapper名称列表
     */
    private List<String> extractMapperCalls(MethodDeclaration method) {
        Set<String> mappers = new HashSet<>();

        method.findAll(MethodCallExpr.class).forEach(call ->
                call.getScope().ifPresent(scope -> {
                    String scopeName = scope.toString().toLowerCase();
                    if (scopeName.contains("mapper")
                            || scopeName.contains("dao")
                            || scopeName.contains("repository")) {
                        mappers.add(scope.toString());
                    }
                })
        );

        return new ArrayList<>(mappers);
    }
}