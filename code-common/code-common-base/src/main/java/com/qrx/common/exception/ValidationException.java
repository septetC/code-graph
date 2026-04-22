package com.qrx.common.exception;

/**
 * 参数验证异常类
 *
 * <p>用于处理参数校验失败的情况，通常在接口参数不符合预期时抛出</p>
 *
 * <p>示例场景：</p>
 * <ul>
 *   <li>必填参数为空</li>
 *   <li>参数格式不正确</li>
 *   <li>参数值超出有效范围</li>
 *   <li>参数长度不符合要求</li>
 * </ul>
 *
 * @author qrx
 * @version 1.0.0
 * @since 2024-01-01
 */
public class ValidationException extends BaseException {

    private static final long serialVersionUID = 1L;

    /**
     * 默认参数验证错误码
     */
    public static final int DEFAULT_VALIDATION_ERROR_CODE = 400;

    /**
     * 违反约束的参数名
     */
    private String fieldName;

    /**
     * 违反约束的参数值
     */
    private Object rejectedValue;

    /**
     * 约束类型
     */
    private String constraintType;

    /**
     * 构造函数
     *
     * @param message 错误信息
     */
    public ValidationException(final String message) {
        super(DEFAULT_VALIDATION_ERROR_CODE, message, true);
    }

    /**
     * 构造函数
     *
     * @param code    错误码
     * @param message 错误信息
     */
    public ValidationException(final int code, final String message) {
        super(code, message, true);
    }

    /**
     * 构造函数（带原始异常）
     *
     * @param message 错误信息
     * @param cause   原始异常
     */
    public ValidationException(final String message, final Throwable cause) {
        super(DEFAULT_VALIDATION_ERROR_CODE, message, cause, true);
    }

    /**
     * 构造函数
     *
     * @param message     错误信息
     * @param fieldName   字段名称
     * @param rejectedValue 拒绝的值
     */
    public ValidationException(final String message, final String fieldName, final Object rejectedValue) {
        super(DEFAULT_VALIDATION_ERROR_CODE, message, true);
        this.fieldName = fieldName;
        this.rejectedValue = rejectedValue;
    }

    /**
     * 构造函数
     *
     * @param code          错误码
     * @param message       错误信息
     * @param fieldName     字段名称
     * @param rejectedValue 拒绝的值
     */
    public ValidationException(final int code, final String message, final String fieldName, final Object rejectedValue) {
        super(code, message, true);
        this.fieldName = fieldName;
        this.rejectedValue = rejectedValue;
    }

    /**
     * 构造函数
     *
     * @param message        错误信息
     * @param fieldName      字段名称
     * @param rejectedValue  拒绝的值
     * @param constraintType 约束类型
     */
    public ValidationException(final String message, final String fieldName, final Object rejectedValue, final String constraintType) {
        super(DEFAULT_VALIDATION_ERROR_CODE, message, true);
        this.fieldName = fieldName;
        this.rejectedValue = rejectedValue;
        this.constraintType = constraintType;
    }

    /**
     * 获取字段名称
     *
     * @return 字段名称
     */
    public String getFieldName() {
        return fieldName;
    }

    /**
     * 设置字段名称
     *
     * @param fieldName 字段名称
     */
    public void setFieldName(final String fieldName) {
        this.fieldName = fieldName;
    }

    /**
     * 获取被拒绝的值
     *
     * @return 被拒绝的值
     */
    public Object getRejectedValue() {
        return rejectedValue;
    }

    /**
     * 设置被拒绝的值
     *
     * @param rejectedValue 被拒绝的值
     */
    public void setRejectedValue(final Object rejectedValue) {
        this.rejectedValue = rejectedValue;
    }

    /**
     * 获取约束类型
     *
     * @return 约束类型
     */
    public String getConstraintType() {
        return constraintType;
    }

    /**
     * 设置约束类型
     *
     * @param constraintType 约束类型
     */
    public void setConstraintType(final String constraintType) {
        this.constraintType = constraintType;
    }

    /**
     * 创建验证异常（静态工厂方法）
     *
     * @param message 错误信息
     * @return ValidationException实例
     */
    public static ValidationException of(final String message) {
        return new ValidationException(message);
    }

    /**
     * 创建验证异常（静态工厂方法）
     *
     * @param code    错误码
     * @param message 错误信息
     * @return ValidationException实例
     */
    public static ValidationException of(final int code, final String message) {
        return new ValidationException(code, message);
    }

    /**
     * 创建验证异常（静态工厂方法）
     *
     * @param message       错误信息
     * @param fieldName     字段名称
     * @param rejectedValue 被拒绝的值
     * @return ValidationException实例
     */
    public static ValidationException of(final String message, final String fieldName, final Object rejectedValue) {
        return new ValidationException(message, fieldName, rejectedValue);
    }

    /**
     * 创建验证异常（静态工厂方法）
     *
     * @param code          错误码
     * @param message       错误信息
     * @param fieldName     字段名称
     * @param rejectedValue 被拒绝的值
     * @return ValidationException实例
     */
    public static ValidationException of(final int code, final String message, final String fieldName, final Object rejectedValue) {
        return new ValidationException(code, message, fieldName, rejectedValue);
    }

    /**
     * 创建验证异常（静态工厂方法）
     *
     * @param message        错误信息
     * @param fieldName      字段名称
     * @param rejectedValue  被拒绝的值
     * @param constraintType 约束类型
     * @return ValidationException实例
     */
    public static ValidationException of(final String message, final String fieldName, final Object rejectedValue, final String constraintType) {
        return new ValidationException(message, fieldName, rejectedValue, constraintType);
    }

    /**
     * 创建必填验证异常（便捷方法）
     *
     * @param fieldName 字段名称
     * @return ValidationException实例
     */
    public static ValidationException required(final String fieldName) {
        return new ValidationException("Field '" + fieldName + "' is required", fieldName, null, "NOT_NULL");
    }

    /**
     * 创建长度验证异常（便捷方法）
     *
     * @param fieldName 字段名称
     * @param minLength 最小长度
     * @param maxLength 最大长度
     * @param actualLength 实际长度
     * @return ValidationException实例
     */
    public static ValidationException length(final String fieldName, final int minLength, final int maxLength, final int actualLength) {
        return new ValidationException(
                "Field '" + fieldName + "' length must be between " + minLength + " and " + maxLength,
                fieldName, actualLength, "LENGTH"
        );
    }

    /**
     * 创建范围验证异常（便捷方法）
     *
     * @param fieldName 字段名称
     * @param min       最小值
     * @param max       最大值
     * @param actual    实际值
     * @return ValidationException实例
     */
    public static ValidationException range(final String fieldName, final double min, final double max, final double actual) {
        return new ValidationException(
                "Field '" + fieldName + "' must be between " + min + " and " + max,
                fieldName, actual, "RANGE"
        );
    }

    /**
     * 创建格式验证异常（便捷方法）
     *
     * @param fieldName 字段名称
     * @param format    期望的格式
     * @param actual    实际值
     * @return ValidationException实例
     */
    public static ValidationException format(final String fieldName, final String format, final String actual) {
        return new ValidationException(
                "Field '" + fieldName + "' must match format: " + format,
                fieldName, actual, "FORMAT"
        );
    }

    @Override
    public String getFullMessage() {
        String baseMessage = super.getFullMessage();
        if (fieldName != null) {
            baseMessage += " [field=" + fieldName + "]";
        }
        if (rejectedValue != null) {
            baseMessage += " [rejectedValue=" + rejectedValue + "]";
        }
        if (constraintType != null) {
            baseMessage += " [constraintType=" + constraintType + "]";
        }
        return baseMessage;
    }
}
