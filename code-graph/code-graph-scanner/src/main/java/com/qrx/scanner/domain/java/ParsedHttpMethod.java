package com.qrx.scanner.domain.java;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/**
 * 解析后的HTTP方法模型
 *
 * @author yourcompany
 * @since 0.1.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ParsedHttpMethod {

    /**
     * 方法名
     */
    private String methodName;

    /**
     * HTTP方法类型（GET/POST/PUT/DELETE）
     */
    private String httpMethod;

    /**
     * 请求路径
     */
    private String path;

    /**
     * 返回类型
     */
    private String returnType;

    /**
     * 参数列表
     */
    private List<String> parameters = new ArrayList<>();

    /**
     * 调用的Service名称列表
     */
    private List<String> calledServices = new ArrayList<>();
}