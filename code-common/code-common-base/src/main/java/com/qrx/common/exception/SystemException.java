package com.qrx.common.exception;

/**
 * 系统异常类
 *
 * <p>用于处理系统层面的异常情况，通常由外部依赖故障或系统配置错误引起</p>
 *
 * <p>示例场景：</p>
 * <ul>
 *   <li>数据库连接失败</li>
 *   <li>Redis连接失败</li>
 *   <li>第三方服务调用失败</li>
 *   <li>配置文件缺失或错误</li>
 *   <li>网络通信异常</li>
 * </ul>
 *
 * @author qrx
 * @version 1.0.0
 * @since 2024-01-01
 */
public class SystemException extends BaseException {

    private static final long serialVersionUID = 1L;

    /**
     * 默认系统错误码
     */
    public static final int DEFAULT_SYSTEM_ERROR_CODE = 500;

    /**
     * 构造函数（使用默认错误码）
     *
     * @param message 错误信息
     */
    public SystemException(final String message) {
        super(DEFAULT_SYSTEM_ERROR_CODE, message, false);
    }

    /**
     * 构造函数
     *
     * @param code    错误码
     * @param message 错误信息
     */
    public SystemException(final int code, final String message) {
        super(code, message, false);
    }

    /**
     * 构造函数（带原始异常）
     *
     * @param message 错误信息
     * @param cause   原始异常
     */
    public SystemException(final String message, final Throwable cause) {
        super(DEFAULT_SYSTEM_ERROR_CODE, message, cause, false);
    }

    /**
     * 构造函数
     *
     * @param code    错误码
     * @param message 错误信息
     * @param cause   原始异常
     */
    public SystemException(final int code, final String message, final Throwable cause) {
        super(code, message, cause, false);
    }

    /**
     * 构造函数（带详细错误信息）
     *
     * @param code    错误码
     * @param message 错误信息
     * @param detail  详细错误信息
     */
    public SystemException(final int code, final String message, final String detail) {
        super(code, message, detail, false);
    }

    /**
     * 构造函数（带详细错误信息和原始异常）
     *
     * @param code    错误码
     * @param message 错误信息
     * @param detail  详细错误信息
     * @param cause   原始异常
     */
    public SystemException(final int code, final String message, final String detail, final Throwable cause) {
        super(code, message, detail, false);
        this.initCause(cause);
    }

    /**
     * 创建系统异常（静态工厂方法）
     *
     * @param message 错误信息
     * @return SystemException实例
     */
    public static SystemException of(final String message) {
        return new SystemException(message);
    }

    /**
     * 创建系统异常（静态工厂方法）
     *
     * @param code    错误码
     * @param message 错误信息
     * @return SystemException实例
     */
    public static SystemException of(final int code, final String message) {
        return new SystemException(code, message);
    }

    /**
     * 创建系统异常（静态工厂方法，带原始异常）
     *
     * @param message 错误信息
     * @param cause   原始异常
     * @return SystemException实例
     */
    public static SystemException of(final String message, final Throwable cause) {
        return new SystemException(message, cause);
    }

    /**
     * 创建系统异常（静态工厂方法）
     *
     * @param code    错误码
     * @param message 错误信息
     * @param cause   原始异常
     * @return SystemException实例
     */
    public static SystemException of(final int code, final String message, final Throwable cause) {
        return new SystemException(code, message, cause);
    }

    /**
     * 创建系统异常（静态工厂方法，带详细错误信息）
     *
     * @param code    错误码
     * @param message 错误信息
     * @param detail  详细错误信息
     * @return SystemException实例
     */
    public static SystemException of(final int code, final String message, final String detail) {
        return new SystemException(code, message, detail);
    }

    /**
     * 创建系统异常（静态工厂方法，带详细错误信息和原始异常）
     *
     * @param code    错误码
     * @param message 错误信息
     * @param detail  详细错误信息
     * @param cause   原始异常
     * @return SystemException实例
     */
    public static SystemException of(final int code, final String message, final String detail, final Throwable cause) {
        return new SystemException(code, message, detail, cause);
    }

    /**
     * 创建数据库异常（便捷方法）
     *
     * @param message 错误信息
     * @return SystemException实例
     */
    public static SystemException database(final String message) {
        return new SystemException(5001, "Database error: " + message);
    }

    /**
     * 创建数据库异常（便捷方法）
     *
     * @param message 错误信息
     * @param cause   原始异常
     * @return SystemException实例
     */
    public static SystemException database(final String message, final Throwable cause) {
        return new SystemException(5001, "Database error: " + message, cause);
    }

    /**
     * 创建缓存异常（便捷方法）
     *
     * @param message 错误信息
     * @return SystemException实例
     */
    public static SystemException cache(final String message) {
        return new SystemException(5002, "Cache error: " + message);
    }

    /**
     * 创建缓存异常（便捷方法）
     *
     * @param message 错误信息
     * @param cause   原始异常
     * @return SystemException实例
     */
    public static SystemException cache(final String message, final Throwable cause) {
        return new SystemException(5002, "Cache error: " + message, cause);
    }

    /**
     * 创建网络异常（便捷方法）
     *
     * @param message 错误信息
     * @return SystemException实例
     */
    public static SystemException network(final String message) {
        return new SystemException(5003, "Network error: " + message);
    }

    /**
     * 创建网络异常（便捷方法）
     *
     * @param message 错误信息
     * @param cause   原始异常
     * @return SystemException实例
     */
    public static SystemException network(final String message, final Throwable cause) {
        return new SystemException(5003, "Network error: " + message, cause);
    }

    /**
     * 创建第三方服务异常（便捷方法）
     *
     * @param service 服务名称
     * @param message 错误信息
     * @return SystemException实例
     */
    public static SystemException thirdParty(final String service, final String message) {
        return new SystemException(5004, "Third-party service [" + service + "] error: " + message);
    }

    /**
     * 创建第三方服务异常（便捷方法）
     *
     * @param service 服务名称
     * @param message 错误信息
     * @param cause   原始异常
     * @return SystemException实例
     */
    public static SystemException thirdParty(final String service, final String message, final Throwable cause) {
        return new SystemException(5004, "Third-party service [" + service + "] error: " + message, cause);
    }
}
