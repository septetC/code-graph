package com.qrx.common.annotation;

import java.lang.annotation.*;
import java.util.concurrent.TimeUnit;

/**
 * 缓存注解
 *
 * <p>用于标记需要缓存的方法，支持缓存读取、缓存写入、缓存更新等操作</p>
 *
 * <p>使用示例：</p>
 * <pre>
 * &#64;Cacheable(key = "'user:' + #userId", expire = 3600)
 * public User getUser(Long userId) {
 *     return userDao.findById(userId);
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
public @interface Cacheable {

    /**
     * 缓存key
     *
     * <p>支持SpEL表达式，如：'user:' + #userId</p>
     *
     * @return 缓存key
     */
    String key();

    /**
     * 缓存过期时间
     *
     * @return 过期时间数值
     */
    long expire() default 3600;

    /**
     * 时间单位
     *
     * @return 时间单位
     */
    TimeUnit unit() default TimeUnit.SECONDS;

    /**
     * 缓存条件
     *
     * <p>SpEL表达式，为true时才会进行缓存</p>
     *
     * @return 缓存条件表达式
     */
    String condition() default "";

    /**
     * 是否启用
     *
     * @return true-启用，false-禁用
     */
    boolean enabled() default true;

    /**
     * 缓存描述
     *
     * @return 缓存描述
     */
    String description() default "";
}