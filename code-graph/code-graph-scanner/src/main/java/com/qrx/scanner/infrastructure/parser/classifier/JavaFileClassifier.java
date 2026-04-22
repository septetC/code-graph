package com.qrx.scanner.infrastructure.parser.classifier;

import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.qrx.scanner.infrastructure.common.constant.ParserConstant;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Component;

/**
 * Java文件类型分类器
 *
 * @author yourcompany
 * @since 0.1.0
 */
@Component
public class JavaFileClassifier {
    private static final Logger logger = LogManager.getLogger(JavaFileClassifier.class);

    /**
     * 判断是否为Controller
     *
     * @param clazz 类声明
     * @return true-是Controller
     */
    public boolean isController(ClassOrInterfaceDeclaration clazz) {
        return clazz.getAnnotationByName(ParserConstant.Annotation.REST_CONTROLLER).isPresent()
                || clazz.getAnnotationByName(ParserConstant.Annotation.CONTROLLER).isPresent();
    }

    /**
     * 判断是否为Service
     *
     * @param clazz 类声明
     * @return true-是Service
     */
    public boolean isService(ClassOrInterfaceDeclaration clazz) {
        String name = clazz.getNameAsString().toLowerCase();
        return name.endsWith(ParserConstant.ClassSuffix.SERVICE_SUFFIX)
                || name.endsWith(ParserConstant.ClassSuffix.SERVICE_IMPL_SUFFIX)
                || clazz.getAnnotationByName(ParserConstant.Annotation.SERVICE).isPresent();
    }

    /**
     * 判断是否为Mapper
     *
     * @param clazz 类声明
     * @return true-是Mapper
     */
    public boolean isMapper(ClassOrInterfaceDeclaration clazz) {
        String name = clazz.getNameAsString().toLowerCase();
        return name.endsWith(ParserConstant.ClassSuffix.MAPPER_SUFFIX)
                || name.endsWith(ParserConstant.ClassSuffix.DAO_SUFFIX)
                || name.endsWith(ParserConstant.ClassSuffix.REPOSITORY_SUFFIX)
                || clazz.getAnnotationByName(ParserConstant.Annotation.MAPPER).isPresent()
                || clazz.getAnnotationByName(ParserConstant.Annotation.REPOSITORY).isPresent();
    }

    /**
     * 判断是否为Entity
     *
     * @param clazz 类声明
     * @return true-是Entity
     */
    public boolean isEntity(ClassOrInterfaceDeclaration clazz) {
        return clazz.getAnnotationByName(ParserConstant.Annotation.ENTITY).isPresent()
                || clazz.getAnnotationByName(ParserConstant.Annotation.TABLE).isPresent();
    }

    /**
     * 判断是否为HTTP方法
     *
     * @param method 方法声明
     * @return true-是HTTP方法
     */
    public boolean isHttpMethod(com.github.javaparser.ast.body.MethodDeclaration method) {
        return method.getAnnotationByName(ParserConstant.Annotation.GET_MAPPING).isPresent()
                || method.getAnnotationByName(ParserConstant.Annotation.POST_MAPPING).isPresent()
                || method.getAnnotationByName(ParserConstant.Annotation.PUT_MAPPING).isPresent()
                || method.getAnnotationByName(ParserConstant.Annotation.DELETE_MAPPING).isPresent()
                || method.getAnnotationByName(ParserConstant.Annotation.REQUEST_MAPPING).isPresent();
    }


}