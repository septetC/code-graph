package com.qrx.scanner.domain.java;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 规则执行结果模型
 *
 * @author yourcompany
 * @since 0.1.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RuleResult {

    /**
     * 规则编码
     */
    private String ruleCode;

    /**
     * 规则名称
     */
    private String ruleName;

    /**
     * 风险等级
     */
    private String riskLevel;

    /**
     * 是否触发
     */
    private Boolean triggered;

    /**
     * 证据链
     */
    private String evidence;

    /**
     * 创建触发结果
     *
     * @param rule     规则定义
     * @param evidence 证据链
     * @return 触发的结果
     */
    public static RuleResult triggered(RuleDefinition rule, String evidence) {
        return RuleResult.builder()
                .ruleCode(rule.getCode())
                .ruleName(rule.getName())
                .riskLevel(rule.getRiskLevel())
                .triggered(true)
                .evidence(evidence)
                .build();
    }

    /**
     * 创建未触发结果
     *
     * @param rule 规则定义
     * @return 未触发的结果
     */
    public static RuleResult notTriggered(RuleDefinition rule) {
        return RuleResult.builder()
                .ruleCode(rule.getCode())
                .ruleName(rule.getName())
                .riskLevel(rule.getRiskLevel())
                .triggered(false)
                .build();
    }
}