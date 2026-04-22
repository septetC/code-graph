package com.qrx.scanner.domain.java;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 规则定义模型
 *
 * @author yourcompany
 * @since 0.1.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RuleDefinition {

    /**
     * 规则编码
     */
    private String code;

    /**
     * 规则名称
     */
    private String name;

    /**
     * 规则表达式
     */
    private String expression;

    /**
     * 风险等级（HIGH/MEDIUM/LOW）
     */
    private String riskLevel;

    /**
     * 规则描述
     */
    private String description;

    /**
     * 是否启用
     */
    private Boolean enabled;
}