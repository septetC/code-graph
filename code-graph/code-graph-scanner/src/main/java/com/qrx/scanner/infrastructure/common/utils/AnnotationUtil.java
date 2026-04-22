package com.qrx.scanner.infrastructure.common.utils;

import com.github.javaparser.ast.expr.AnnotationExpr;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Optional;

/**
 * 注解解析工具类
 *
 * @author yourcompany
 * @since 0.1.0
 */
public final class AnnotationUtil {
    private static final Logger logger = LogManager.getLogger(AnnotationUtil.class);

    private AnnotationUtil() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    /**
     * 从注解中提取指定属性的值
     *
     * @param annotation 注解表达式
     * @param attribute  属性名
     * @return 属性值的Optional
     */
    public static Optional<String> extractValue(AnnotationExpr annotation, String attribute) {
        if (annotation == null) {
            return Optional.empty();
        }

        if (annotation.isNormalAnnotationExpr()) {
            return annotation.asNormalAnnotationExpr().getPairs().stream()
                    .filter(p -> p.getNameAsString().equals(attribute))
                    .findFirst()
                    .map(p -> p.getValue().toString().replaceAll("\"", ""));
        } else if (annotation.isSingleMemberAnnotationExpr()) {
            return Optional.of(annotation.asSingleMemberAnnotationExpr()
                    .getMemberValue().toString().replaceAll("\"", ""));
        }

        return Optional.empty();
    }

    /**
     * 提取RequestMapping的路径值
     *
     * @param annotation 注解
     * @return 路径值
     */
    public static String extractPathValue(AnnotationExpr annotation) {
        Optional<String> value = extractValue(annotation, "value");
        Optional<String> path = extractValue(annotation, "path");
        return value.orElse(path.orElse(""));
    }
}