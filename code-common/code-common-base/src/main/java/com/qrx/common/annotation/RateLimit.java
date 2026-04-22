package com.qrx.common.annotation;

import java.lang.annotation.*;

/**
 * 限流注解
 *
 * <p>用于标记需要限流的方法，防止接口被恶意调用或突发流量冲击</p>
 *
 * <p>使用示例：</p>
 * <pre>
 * &#64;RateLimit(key = "user:login", limit = 10, period = 60)
 * public void login(String username, String password) {
 *     // ...
 * }
 * </pre>
 *
 * @author qrx
 * @version 1.0.0
 * @since 2024-01-01
 */
@Documented
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface RateLimit {

    /**
     * 限流key
     *
     * <p>支持SpEL表达式，如：#userId</p>
     *
     * @return 限流key
     */
    String key() default "";

    /**
     * 限流次数
     *
     * <p>在指定时间周期内允许的最大请求次数</p>
     *
     * @return 限流次数
     */
    int limit() default 100;

    /**
     * 时间周期（秒）
     *
     * <p>限流的时间窗口</p>
     *
     * @return 时间周期（秒）
     */
    int period() default 60;

    /**
     * 限流类型
     *
     * @return 限流类型
     */
    LimitType type() default LimitType.DEFAULT;

    /**
     * 触发限流时的提示消息
     *
     * @return 提示消息
     */
    String message() default "Too many requests, please try again later";

    /**
     * 是否启用
     *
     * @return true-启用，false-禁用
     */
    boolean enabled() default true;

    /**
     * 限流策略
     */
    enum LimitStrategy {
        /**
         * 丢弃请求
         */
        REJECT,

        /**
         * 等待后重试
         */
        WAIT,

        /**
         * 降级处理
         */
        FALLBACK
    }

    /**
     * 限流类型
     */
    enum LimitType {
        /**
         * 默认限流（基于IP）
         */
        DEFAULT,

        /**
         * 基于用户限流
         */
        USER,

        /**
         * 基于接口限流
         */
        METHOD,

        /**
         * 基于IP+用户组合限流
         */
        IP_USER,

        /**
         * 基于IP+方法组合限流
         */
        IP_METHOD
    }
}
