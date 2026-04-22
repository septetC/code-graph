package com.qrx.common.exception;

/**
 * 业务异常类
 *
 * <p>用于处理业务逻辑中的异常情况，通常由业务校验失败或业务规则不满足时抛出</p>
 *
 * <p>示例场景：</p>
 * <ul>
 *   <li>用户不存在</li>
 *   <li>余额不足</li>
 *   <li>订单状态不正确</li>
 *   <li>权限不足</li>
 * </ul>
 *
 * @author qrx
 * @version 1.0.0
 * @since 2024-01-01
 */
public class BusinessException extends BaseException {

    private static final long serialVersionUID = 1L;

    /**
     * 错误数据（携带异常相关的上下文数据）
     */
    private Object data;

    /**
     * 构造函数（使用默认错误码）
     *
     * @param message 错误信息
     */
    public BusinessException(final String message) {
        super(400, message, true);
    }

    /**
     * 构造函数
     *
     * @param code    错误码
     * @param message 错误信息
     */
    public BusinessException(final int code, final String message) {
        super(code, message, true);
    }

    /**
     * 构造函数（带原始异常）
     *
     * @param message 错误信息
     * @param cause   原始异常
     */
    public BusinessException(final String message, final Throwable cause) {
        super(400, message, cause, true);
    }

    /**
     * 构造函数
     *
     * @param code    错误码
     * @param message 错误信息
     * @param cause   原始异常
     */
    public BusinessException(final int code, final String message, final Throwable cause) {
        super(code, message, cause, true);
    }

    /**
     * 构造函数
     *
     * @param code    错误码
     * @param message 错误信息
     * @param detail  详细错误信息
     */
    public BusinessException(final int code, final String message, final String detail) {
        super(code, message, detail, true);
    }

    /**
     * 构造函数
     *
     * @param code    错误码
     * @param message 错误信息
     * @param detail  详细错误信息
     * @param cause  原始异常
     */
    public BusinessException(final int code, final String message, final String detail, final Throwable cause) {
        super(code, message, detail, true);
        this.initCause(cause);
    }

    /**
     * 构造函数（带错误数据）
     *
     * @param code    错误码
     * @param message 错误信息
     * @param data    错误数据
     */
    public BusinessException(final int code, final String message, final Object data) {
        super(code, message, true);
        this.data = data;
    }

    /**
     * 构造函数（带错误数据和详细错误信息）
     *
     * @param code    错误码
     * @param message 错误信息
     * @param detail  详细错误信息
     * @param data    错误数据
     */
    public BusinessException(final int code, final String message, final String detail, final Object data) {
        super(code, message, detail, true);
        this.data = data;
    }

    /**
     * 获取错误数据
     *
     * @return 错误数据
     */
    public Object getData() {
        return data;
    }

    /**
     * 设置错误数据
     *
     * @param data 错误数据
     */
    public void setData(final Object data) {
        this.data = data;
    }

    /**
     * 创建业务异常（静态工厂方法）
     *
     * @param message 错误信息
     * @return BusinessException实例
     */
    public static BusinessException of(final String message) {
        return new BusinessException(message);
    }

    /**
     * 创建业务异常（静态工厂方法）
     *
     * @param code    错误码
     * @param message 错误信息
     * @return BusinessException实例
     */
    public static BusinessException of(final int code, final String message) {
        return new BusinessException(code, message);
    }

    /**
     * 创建业务异常（静态工厂方法）
     *
     * @param message 错误信息
     * @param data    错误数据
     * @return BusinessException实例
     */
    public static BusinessException of(final String message, final Object data) {
        return new BusinessException(400, message, data);
    }

    /**
     * 创建业务异常（静态工厂方法）
     *
     * @param code    错误码
     * @param message 错误信息
     * @param data    错误数据
     * @return BusinessException实例
     */
    public static BusinessException of(final int code, final String message, final Object data) {
        return new BusinessException(code, message, data);
    }

    /**
     * 创建业务异常（静态工厂方法，带详细错误信息）
     *
     * @param code    错误码
     * @param message 错误信息
     * @param detail  详细错误信息
     * @param data    错误数据
     * @return BusinessException实例
     */
    public static BusinessException of(final int code, final String message, final String detail, final Object data) {
        return new BusinessException(code, message, detail, data);
    }
}
