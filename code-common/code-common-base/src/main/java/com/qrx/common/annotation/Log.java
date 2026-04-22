package com.qrx.common.annotation;

import java.lang.annotation.*;

/**
 * 日志记录注解
 *
 * <p>用于标记需要记录日志的方法，自动记录方法调用信息</p>
 *
 * <p>使用示例：</p>
 * <pre>
 * &#64;Log(value = "User login", type = LogType.LOGIN)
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
public @interface Log {

    /**
     * 日志描述
     *
     * @return 日志描述信息
     */
    String value() default "";

    /**
     * 日志类型
     *
     * @return 日志类型
     */
    LogType type() default LogType.OPERATION;

    /**
     * 是否记录方法参数
     *
     * @return true-记录，false-不记录
     */
    boolean logParams() default true;

    /**
     * 是否记录方法返回值
     *
     * @return true-记录，false-不记录
     */
    boolean logResult() default false;

    /**
     * 是否记录执行时间
     *
     * @return true-记录，false-不记录
     */
    boolean logExecutionTime() default true;

    /**
     * 是否记录异常信息
     *
     * @return true-记录，false-不记录
     */
    boolean logException() default true;

    /**
     * 参数脱敏前缀长度
     *
     * <p>设置为大于0的值时，字符串参数将只显示前N个字符</p>
     *
     * @return 脱敏前缀长度，0表示不脱敏
     */
    int maskParamsLength() default 0;

    /**
     * 需要排除的参数名称
     *
     * <p>这些参数不会被记录到日志中</p>
     *
     * @return 需要排除的参数名称数组
     */
    String[] excludeParams() default {"password", "token", "secret", "authorization"};

    /**
     * 日志类型枚举
     */
    enum LogType {
        /**
         * 操作日志
         */
        OPERATION,

        /**
         * 登录日志
         */
        LOGIN,

        /**
         * 登出日志
         */
        LOGOUT,

        /**
         * 创建操作
         */
        CREATE,

        /**
         * 更新操作
         */
        UPDATE,

        /**
         * 删除操作
         */
        DELETE,

        /**
         * 查询操作
         */
        QUERY,

        /**
         * 导出操作
         */
        EXPORT,

        /**
         * 导入操作
         */
        IMPORT,

        /**
         * 审核操作
         */
        AUDIT,

        /**
         * 其他操作
         */
        OTHER
    }
}
