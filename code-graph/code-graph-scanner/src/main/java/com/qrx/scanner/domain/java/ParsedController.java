package com.qrx.scanner.domain.java;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/**
 * 解析后的Controller模型
 *
 * @author yourcompany
 * @since 0.1.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ParsedController {

    /**
     * 类名
     */
    private String className;

    /**
     * 包名
     */
    private String packageName;

    /**
     * 基础路径
     */
    private String basePath;

    /**
     * HTTP方法列表
     */
    private List<ParsedHttpMethod> methods = new ArrayList<>();
}