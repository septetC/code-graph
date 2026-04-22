package com.qrx.scanner.domain.java;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/**
 * 调用链模型
 *
 * @author yourcompany
 * @since 0.1.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CallChain {

    /**
     * Controller信息
     */
    private ParsedController controller;

    /**
     * Controller方法
     */
    private ParsedHttpMethod controllerMethod;

    /**
     * Service信息
     */
    private ParsedService service;

    /**
     * Service方法
     */
    private ParsedServiceMethod serviceMethod;

    /**
     * Mapper列表
     */
    private List<ParsedMapper> mappers = new ArrayList<>();

    /**
     * 操作的表名列表
     */
    private List<String> tables = new ArrayList<>();

    /**
     * 操作的字段列表
     */
    private List<String> fields = new ArrayList<>();
}
