package com.qrx.scanner.infrastructure.parser.extractor;

import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.FieldDeclaration;
import com.qrx.scanner.infrastructure.common.constant.ParserConstant;
import com.qrx.scanner.domain.java.ParsedEntity;
import com.qrx.scanner.domain.java.ParsedField;
import com.qrx.scanner.infrastructure.common.utils.AnnotationUtil;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Entity信息提取器
 *
 * @author yourcompany
 * @since 0.1.0
 */
@Component
public class EntityExtractor {
    private static final Logger logger = LogManager.getLogger(EntityExtractor.class);

    /**
     * 提取Entity信息
     *
     * @param clazz       类声明
     * @param packageName 包名
     * @return Entity信息
     */
    public ParsedEntity extract(ClassOrInterfaceDeclaration clazz, String packageName) {
        logger.debug("Extracting Entity information from: {}.{}", packageName, clazz.getNameAsString());
        String tableName = extractTableName(clazz);

        List<ParsedField> fields = clazz.getFields().stream()
                .map(this::extractField)
                .collect(Collectors.toList());

        ParsedEntity entity = ParsedEntity.builder()
                .className(clazz.getNameAsString())
                .packageName(packageName)
                .tableName(tableName)
                .fields(fields)
                .build();
        
        logger.debug("Extracted Entity: {} with table name '{}' and {} fields", 
                entity.getClassName(), tableName, fields.size());
        return entity;
    }

    /**
     * 提取表名
     *
     * @param clazz 类声明
     * @return 表名
     */
    private String extractTableName(ClassOrInterfaceDeclaration clazz) {
        return clazz.getAnnotationByName(ParserConstant.Annotation.TABLE)
                .flatMap(a -> AnnotationUtil.extractValue(a, "name"))
                .orElse(StringUtils.uncapitalize(clazz.getNameAsString()));
    }

    /**
     * 提取字段信息
     *
     * @param field 字段声明
     * @return 字段信息
     */
    private ParsedField extractField(FieldDeclaration field) {
        String fieldName = field.getVariable(0).getNameAsString();
        String fieldType = field.getVariable(0).getType().asString();
        String columnName = extractColumnName(field, fieldName);
        boolean isPrimaryKey = field.getAnnotationByName(ParserConstant.Annotation.ID).isPresent();

        return ParsedField.builder()
                .fieldName(fieldName)
                .fieldType(fieldType)
                .columnName(columnName)
                .isPrimaryKey(isPrimaryKey)
                .build();
    }

    /**
     * 提取列名
     *
     * @param field     字段声明
     * @param fieldName 字段名
     * @return 列名
     */
    private String extractColumnName(FieldDeclaration field, String fieldName) {
        return field.getAnnotationByName(ParserConstant.Annotation.COLUMN)
                .flatMap(a -> AnnotationUtil.extractValue(a, "name"))
                .orElse(fieldName);
    }
}