package com.qrx.common.model.vo;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.io.Serializable;

/**
 * 统一响应结果类
 *
 * <p>提供标准化的API响应格式，包含状态码、消息、数据等字段</p>
 *
 * <p>响应格式示例：</p>
 * <pre>
 * {
 *     "code": 200,
 *     "message": "success",
 *     "data": {...},
 *     "timestamp": 1704067200000
 * }
 * </pre>
 *
 * @author qrx
 * @version 1.0.0
 * @since 2024-01-01
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Response<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 状态码
     */
    private int code;

    /**
     * 消息
     */
    private String message;

    /**
     * 数据
     */
    private T data;

    /**
     * 时间戳
     */
    private long timestamp;

    /**
     * 私有构造函数
     */
    private Response() {
        this.timestamp = System.currentTimeMillis();
    }

    /**
     * 私有构造函数
     *
     * @param code    状态码
     * @param message 消息
     */
    private Response(final int code, final String message) {
        this();
        this.code = code;
        this.message = message;
    }

    /**
     * 私有构造函数
     *
     * @param code    状态码
     * @param message 消息
     * @param data    数据
     */
    private Response(final int code, final String message, final T data) {
        this();
        this.code = code;
        this.message = message;
        this.data = data;
    }

    /**
     * 创建成功响应（无数据）
     *
     * @return Response实例
     */
    public static <T> Response<T> success() {
        return new Response<>(ResponseCode.SUCCESS.getCode(), ResponseCode.SUCCESS.getMessage());
    }

    /**
     * 创建成功响应（带数据）
     *
     * @param data 响应数据
     * @param <T>  数据类型
     * @return Response实例
     */
    public static <T> Response<T> success(final T data) {
        return new Response<>(ResponseCode.SUCCESS.getCode(), ResponseCode.SUCCESS.getMessage(), data);
    }

    /**
     * 创建成功响应（带自定义消息）
     *
     * @param message 成功消息
     * @return Response实例
     */
    public static <T> Response<T> success(final String message) {
        return new Response<>(ResponseCode.SUCCESS.getCode(), message);
    }

    /**
     * 创建成功响应（带自定义消息和数据）
     *
     * @param message 成功消息
     * @param data   响应数据
     * @param <T>    数据类型
     * @return Response实例
     */
    public static <T> Response<T> success(final String message, final T data) {
        return new Response<>(ResponseCode.SUCCESS.getCode(), message, data);
    }

    /**
     * 创建错误响应
     *
     * @param code    错误码
     * @param message 错误消息
     * @param <T>     数据类型
     * @return Response实例
     */
    public static <T> Response<T> error(final int code, final String message) {
        return new Response<>(code, message);
    }

    /**
     * 创建错误响应
     *
     * @param errorCode 错误码枚举
     * @param <T>       数据类型
     * @return Response实例
     */
    public static <T> Response<T> error(final ResponseCode errorCode) {
        return new Response<>(errorCode.getCode(), errorCode.getMessage());
    }

    /**
     * 创建错误响应
     *
     * @param errorCode 错误码枚举
     * @param message   错误消息
     * @param <T>       数据类型
     * @return Response实例
     */
    public static <T> Response<T> error(final ResponseCode errorCode, final String message) {
        return new Response<>(errorCode.getCode(), message);
    }

    /**
     * 创建错误响应（带数据）
     *
     * @param code    错误码
     * @param message 错误消息
     * @param data    错误数据
     * @param <T>     数据类型
     * @return Response实例
     */
    public static <T> Response<T> error(final int code, final String message, final T data) {
        return new Response<>(code, message, data);
    }

    /**
     * 创建错误响应（带错误详情数据）
     *
     * @param code    错误码
     * @param message 错误消息
     * @param data    错误详情数据
     * @param <T>     数据类型
     * @return Response实例
     */
    public static <T> Response<T> errorWithDetails(final int code, final String message, final Object data) {
        Response<T> response = new Response<>();
        response.setCode(code);
        response.setMessage(message);
        response.setData((T) data);
        response.setTimestamp(System.currentTimeMillis());
        return response;
    }

    /**
     * 判断是否为成功响应
     *
     * @return true-成功，false-失败
     */
    public boolean isSuccess() {
        return this.code == ResponseCode.SUCCESS.getCode();
    }

    /**
     * 获取状态码
     *
     * @return 状态码
     */
    public int getCode() {
        return code;
    }

    /**
     * 设置状态码
     *
     * @param code 状态码
     */
    public void setCode(final int code) {
        this.code = code;
    }

    /**
     * 获取消息
     *
     * @return 消息
     */
    public String getMessage() {
        return message;
    }

    /**
     * 设置消息
     *
     * @param message 消息
     */
    public void setMessage(final String message) {
        this.message = message;
    }

    /**
     * 获取数据
     *
     * @return 数据
     */
    public T getData() {
        return data;
    }

    /**
     * 设置数据
     *
     * @param data 数据
     */
    public void setData(final T data) {
        this.data = data;
    }

    /**
     * 获取时间戳
     *
     * @return 时间戳
     */
    public long getTimestamp() {
        return timestamp;
    }

    /**
     * 设置时间戳
     *
     * @param timestamp 时间戳
     */
    public void setTimestamp(final long timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return "Response{" +
                "code=" + code +
                ", message='" + message + '\'' +
                ", data=" + data +
                ", timestamp=" + timestamp +
                '}';
    }

    /**
     * 响应码枚举
     */
    public enum ResponseCode {

        /**
         * 成功
         */
        SUCCESS(200, "success"),

        /**
         * 请求错误
         */
        BAD_REQUEST(400, "Bad request"),

        /**
         * 未授权
         */
        UNAUTHORIZED(401, "Unauthorized"),

        /**
         * 禁止访问
         */
        FORBIDDEN(403, "Forbidden"),

        /**
         * 未找到
         */
        NOT_FOUND(404, "Not found"),

        /**
         * 请求方法不支持
         */
        METHOD_NOT_ALLOWED(405, "Method not allowed"),

        /**
         * 资源冲突
         */
        CONFLICT(409, "Conflict"),

        /**
         * 请求参数错误
         */
        INVALID_PARAMETER(422, "Invalid parameter"),

        /**
         * 系统内部错误
         */
        INTERNAL_SERVER_ERROR(500, "Internal server error"),

        /**
         * 服务不可用
         */
        SERVICE_UNAVAILABLE(503, "Service unavailable");

        private final int code;
        private final String message;

        ResponseCode(final int code, final String message) {
            this.code = code;
            this.message = message;
        }

        public int getCode() {
            return code;
        }

        public String getMessage() {
            return message;
        }
    }
}
