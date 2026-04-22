package com.qrx.scanner.domain.java;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/**
 * 解析后的Service方法模型
 *
 * @author yourcompany
 * @since 0.1.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ParsedServiceMethod {

    /**
     * 方法名
     */
    private String methodName;

    /**
     * 返回类型
     */
    private String returnType;

    /**
     * 参数类型列表
     */
    private List<String> parameters = new ArrayList<>();

    /**
     * 调用的Mapper名称列表
     */
    private List<String> calledMappers = new ArrayList<>();

    /**
     * 执行的SQL列表
     */
    private List<String> executedSqls = new ArrayList<>();
}