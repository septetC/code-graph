package com.qrx.common.exception;

/**
 * 基础异常类
 *
 * <p>所有业务异常的基类，提供统一的异常结构和处理方式</p>
 *
 * @author qrx
 * @version 1.0.0
 * @since 2024-01-01
 */
public class BaseException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * 错误码
     */
    private final int code;

    /**
     * 错误信息
     */
    private final String message;

    /**
     * 详细错误信息（用于调试）
     */
    private final String detail;

    /**
     * 是否为已知异常（用于区分系统异常和业务异常）
     */
    private final boolean known;

    /**
     * 构造函数
     *
     * @param code    错误码
     * @param message 错误信息
     */
    public BaseException(final int code, final String message) {
        this(code, message, (Throwable) null, false);
    }

    /**
     * 构造函数
     *
     * @param code    错误码
     * @param message 错误信息
     * @param known   是否为已知异常
     */
    public BaseException(final int code, final String message, final boolean known) {
        this(code, message, (Throwable) null, known);
    }

    /**
     * 构造函数
     *
     * @param code    错误码
     * @param message 错误信息
     * @param cause   原始异常
     */
    public BaseException(final int code, final String message, final Throwable cause) {
        this(code, message, cause, false);
    }

    /**
     * 构造函数
     *
     * @param code    错误码
     * @param message 错误信息
     * @param cause   原始异常
     * @param known   是否为已知异常
     */
    public BaseException(final int code, final String message, final Throwable cause, final boolean known) {
        super(message, cause);
        this.code = code;
        this.message = message;
        this.detail = cause != null ? cause.getMessage() : null;
        this.known = known;
    }

    /**
     * 构造函数
     *
     * @param code    错误码
     * @param message 错误信息
     * @param detail  详细错误信息
     */
    public BaseException(final int code, final String message, final String detail) {
        this(code, message, detail, false);
    }

    /**
     * 构造函数
     *
     * @param code    错误码
     * @param message 错误信息
     * @param detail  详细错误信息
     * @param known   是否为已知异常
     */
    public BaseException(final int code, final String message, final String detail, final boolean known) {
        super(message);
        this.code = code;
        this.message = message;
        this.detail = detail;
        this.known = known;
    }

    /**
     * 获取错误码
     *
     * @return 错误码
     */
    public int getCode() {
        return code;
    }

    /**
     * 获取错误信息
     *
     * @return 错误信息
     */
    @Override
    public String getMessage() {
        return message;
    }

    /**
     * 获取详细错误信息
     *
     * @return 详细错误信息
     */
    public String getDetail() {
        return detail;
    }

    /**
     * 是否为已知异常
     *
     * @return true-已知异常，false-系统异常
     */
    public boolean isKnown() {
        return known;
    }

    /**
     * 获取完整的错误描述
     *
     * @return 完整的错误描述
     */
    public String getFullMessage() {
        StringBuilder sb = new StringBuilder();
        sb.append("[code=").append(code).append("]");
        sb.append("[message=").append(message).append("]");
        if (detail != null) {
            sb.append("[detail=").append(detail).append("]");
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return getFullMessage();
    }
}
