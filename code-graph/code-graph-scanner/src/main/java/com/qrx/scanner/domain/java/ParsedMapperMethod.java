package com.qrx.scanner.domain.java;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/**
 * 解析后的Mapper方法模型
 *
 * @author yourcompany
 * @since 0.1.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ParsedMapperMethod {

    /**
     * 方法名
     */
    private String methodName;

    /**
     * SQL类型（SELECT/INSERT/UPDATE/DELETE）
     */
    private String sqlType;

    /**
     * 操作的表名列表
     */
    @Builder.Default
    private List<String> operatedTables = new ArrayList<>();

    /**
     * 操作的字段列表
     */
    @Builder.Default
    private List<String> operatedFields = new ArrayList<>();

    /**
     * 参数列表
     */
    @Builder.Default
    private List<String> parameters = new ArrayList<>();

    /**
     * 是否有注解SQL
     */
    private Boolean hasAnnotationSql;

    /**
     * 是否有XML SQL
     */
    private Boolean hasXmlSql;
}