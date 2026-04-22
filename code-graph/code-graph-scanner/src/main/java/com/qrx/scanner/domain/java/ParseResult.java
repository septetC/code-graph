package com.qrx.scanner.domain.java;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/**
 * 解析结果聚合模型
 *
 * @author yourcompany
 * @since 0.1.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ParseResult {

    /**
     * Controller列表
     */
    private List<ParsedController> controllers = new ArrayList<>();

    /**
     * Service列表
     */
    private List<ParsedService> services = new ArrayList<>();

    /**
     * Mapper列表
     */
    private List<ParsedMapper> mappers = new ArrayList<>();

    /**
     * Entity列表
     */
    private List<ParsedEntity> entities = new ArrayList<>();

    /**
     * 错误信息
     */
    private String error;

    /**
     * 解析耗时（毫秒）
     */
    private Long parseTimeMs;
}