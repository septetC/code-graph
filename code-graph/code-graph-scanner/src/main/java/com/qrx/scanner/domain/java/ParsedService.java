package com.qrx.scanner.domain.java;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/**
 * 解析后的Service模型
 *
 * @author yourcompany
 * @since 0.1.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ParsedService {

    /**
     * 类名
     */
    private String className;

    /**
     * 包名
     */
    private String packageName;

    /**
     * 实现的接口名
     */
    private String interfaceName;

    /**
     * 方法列表
     */
    private List<ParsedServiceMethod> methods = new ArrayList<>();

    /**
     * 是否有事务注解
     */
    private Boolean hasTransactional;
}