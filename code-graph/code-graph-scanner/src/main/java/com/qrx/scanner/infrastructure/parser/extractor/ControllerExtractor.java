package com.qrx.scanner.infrastructure.parser.extractor;


import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.expr.AnnotationExpr;
import com.github.javaparser.ast.expr.MethodCallExpr;
import com.qrx.scanner.infrastructure.parser.classifier.JavaFileClassifier;
import com.qrx.scanner.infrastructure.common.constant.ParserConstant;
import com.qrx.scanner.domain.java.ParsedController;
import com.qrx.scanner.domain.java.ParsedHttpMethod;
import com.qrx.scanner.infrastructure.common.utils.AnnotationUtil;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Controller信息提取器
 *
 * @author yourcompany
 * @since 0.1.0
 */
@Component
@RequiredArgsConstructor
public class ControllerExtractor {
    private static final Logger logger = LogManager.getLogger(ControllerExtractor.class);

    private final JavaFileClassifier classifier;

    /**
     * 提取Controller信息
     *
     * @param clazz       类声明
     * @param packageName 包名
     * @return Controller信息
     */
    public ParsedController extract(ClassOrInterfaceDeclaration clazz, String packageName) {
        logger.debug("Extracting Controller information from: {}.{}", packageName, clazz.getNameAsString());
        String basePath = extractBasePath(clazz);

        List<ParsedHttpMethod> methods = clazz.getMethods().stream()
                .filter(classifier::isHttpMethod)
                .map(m -> extractHttpMethod(m, clazz))
                .collect(Collectors.toList());

        ParsedController controller = ParsedController.builder()
                .className(clazz.getNameAsString())
                .packageName(packageName)
                .basePath(basePath)
                .methods(methods)
                .build();
        
        logger.debug("Extracted Controller: {} with base path '{}' and {} HTTP methods", 
                controller.getClassName(), basePath, methods.size());
        return controller;
    }

    /**
     * 提取基础路径
     *
     * @param clazz 类声明
     * @return 基础路径
     */
    private String extractBasePath(ClassOrInterfaceDeclaration clazz) {
        Optional<AnnotationExpr> requestMapping =
                clazz.getAnnotationByName(ParserConstant.Annotation.REQUEST_MAPPING);
        return requestMapping.map(AnnotationUtil::extractPathValue).orElse("");
    }

    /**
     * 提取HTTP方法信息
     *
     * @param method 方法声明
     * @param clazz  类声明
     * @return HTTP方法信息
     */
    private ParsedHttpMethod extractHttpMethod(MethodDeclaration method,
                                               ClassOrInterfaceDeclaration clazz) {
        String httpMethodType = extractHttpMethodType(method);
        String path = extractMethodPath(method);
        String returnType = method.getType().asString();

        List<String> parameters = method.getParameters().stream()
                .map(p -> p.getType().asString() + " " + p.getNameAsString())
                .collect(Collectors.toList());

        List<String> calledServices = extractServiceCalls(method);

        return ParsedHttpMethod.builder()
                .methodName(method.getNameAsString())
                .httpMethod(httpMethodType)
                .path(path)
                .returnType(returnType)
                .parameters(parameters)
                .calledServices(calledServices)
                .build();
    }

    /**
     * 提取HTTP方法类型
     *
     * @param method 方法声明
     * @return HTTP方法类型
     */
    private String extractHttpMethodType(MethodDeclaration method) {
        if (method.getAnnotationByName(ParserConstant.Annotation.GET_MAPPING).isPresent()) {
            return ParserConstant.HttpMethod.GET;
        }
        if (method.getAnnotationByName(ParserConstant.Annotation.POST_MAPPING).isPresent()) {
            return ParserConstant.HttpMethod.POST;
        }
        if (method.getAnnotationByName(ParserConstant.Annotation.PUT_MAPPING).isPresent()) {
            return ParserConstant.HttpMethod.PUT;
        }
        if (method.getAnnotationByName(ParserConstant.Annotation.DELETE_MAPPING).isPresent()) {
            return ParserConstant.HttpMethod.DELETE;
        }
        return ParserConstant.HttpMethod.GET;
    }

    /**
     * 提取方法路径
     *
     * @param method 方法声明
     * @return 方法路径
     */
    private String extractMethodPath(MethodDeclaration method) {
        Optional<AnnotationExpr> mapping =
                method.getAnnotationByName(ParserConstant.Annotation.GET_MAPPING)
                        .map(a -> (AnnotationExpr) a)
                        .or(() -> method.getAnnotationByName(ParserConstant.Annotation.POST_MAPPING))
                        .or(() -> method.getAnnotationByName(ParserConstant.Annotation.PUT_MAPPING))
                        .or(() -> method.getAnnotationByName(ParserConstant.Annotation.DELETE_MAPPING))
                        .or(() -> method.getAnnotationByName(ParserConstant.Annotation.REQUEST_MAPPING));

        return mapping.map(AnnotationUtil::extractPathValue).orElse("");
    }

    /**
     * 提取Service调用
     *
     * @param method 方法声明
     * @return Service名称列表
     */
    private List<String> extractServiceCalls(MethodDeclaration method) {
        Set<String> services = new HashSet<>();

        method.findAll(MethodCallExpr.class).forEach(call ->
                call.getScope().ifPresent(scope -> {
                    String scopeName = scope.toString();
                    if (scopeName.toLowerCase().contains("service")) {
                        services.add(scopeName);
                    }
                })
        );

        return new ArrayList<>(services);
    }
}