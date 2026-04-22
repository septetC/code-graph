package com.qrx.common.annotation;

import java.lang.annotation.*;
import java.util.concurrent.TimeUnit;

/**
 * 缓存更新注解
 *
 * <p>用于标记更新缓存的方法，在方法执行后自动更新缓存</p>
 *
 * <p>使用示例：</p>
 * <pre>
 * &#64;CacheEvict(key = "'user:' + #userId")
 * public void updateUser(Long userId, User user) {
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
@Inherited
@interface CacheEvict {

    /**
     * 缓存key
     *
     * <p>支持SpEL表达式</p>
     *
     * @return 缓存key
     */
    String key();

    /**
     * 是否删除所有匹配的缓存
     *
     * @return true-删除所有，false-只删除指定key
     */
    boolean allEntries() default false;

    /**
     * 删除条件
     *
     * <p>SpEL表达式，为true时才会执行删除</p>
     *
     * @return 删除条件表达式
     */
    String condition() default "";

    /**
     * 是否启用
     *
     * @return true-启用，false-禁用
     */
    boolean enabled() default true;
}

/**
 * 缓存清除注解
 *
 * <p>用于标记清除缓存的方法，在方法执行后自动清除缓存</p>
 *
 * @author qrx
 * @version 1.0.0
 * @since 2024-01-01
 */
@Documented
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Inherited
@interface CachePut {

    /**
     * 缓存key
     *
     * <p>支持SpEL表达式</p>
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
}
