package com.qrx.common.exception;

import com.qrx.common.model.vo.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;

import javax.servlet.http.HttpServletRequest;
import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * 全局异常处理器
 *
 * <p>统一处理项目中的所有异常，提供标准化的错误响应</p>
 *
 * <p>支持的异常类型：</p>
 * <ul>
 *   <li>BusinessException - 业务异常</li>
 *   <li>SystemException - 系统异常</li>
 *   <li>ValidationException - 参数验证异常</li>
 *   <li>MethodArgumentNotValidException - 方法参数验证异常</li>
 *   <li>ConstraintViolationException - 约束违反异常</li>
 *   <li>BindException - 参数绑定异常</li>
 *   <li>MissingServletRequestParameterException - 缺少请求参数异常</li>
 *   <li>MethodArgumentTypeMismatchException - 方法参数类型不匹配异常</li>
 *   <li>HttpRequestMethodNotSupportedException - HTTP请求方法不支持异常</li>
 *   <li>NoHandlerFoundException - 未找到处理器异常</li>
 * </ul>
 *
 * @author qrx
 * @version 1.0.0
 * @since 2024-01-01
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * 处理业务异常
     *
     * @param request HTTP请求对象
     * @param e       业务异常
     * @return 标准响应对象
     */
    @ExceptionHandler(BusinessException.class)
    public Response<?> handleBusinessException(final HttpServletRequest request, final BusinessException e) {
        logger.warn("Business exception occurred: {} [path={}]", e.getFullMessage(), request.getRequestURI());
        return Response.error(e.getCode(), e.getMessage());
    }

    /**
     * 处理系统异常
     *
     * @param request HTTP请求对象
     * @param e       系统异常
     * @return 标准响应对象
     */
    @ExceptionHandler(SystemException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Response<?> handleSystemException(final HttpServletRequest request, final SystemException e) {
        logger.error("System exception occurred: {} [path={}]", e.getFullMessage(), request.getRequestURI(), e);
        return Response.error(e.getCode(), "System error: " + e.getMessage());
    }

    /**
     * 处理验证异常
     *
     * @param request HTTP请求对象
     * @param e       验证异常
     * @return 标准响应对象
     */
    @ExceptionHandler(ValidationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Response<?> handleValidationException(final HttpServletRequest request, final ValidationException e) {
        logger.warn("Validation exception occurred: {} [path={}]", e.getFullMessage(), request.getRequestURI());
        Map<String, Object> errorDetails = new HashMap<>();
        errorDetails.put("fieldName", e.getFieldName());
        errorDetails.put("rejectedValue", e.getRejectedValue());
        errorDetails.put("constraintType", e.getConstraintType());
        return Response.error(e.getCode(), e.getMessage(), errorDetails);
    }

    /**
     * 处理方法参数验证异常（@Valid注解）
     *
     * @param request HTTP请求对象
     * @param e       方法参数验证异常
     * @return 标准响应对象
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Response<?> handleMethodArgumentNotValidException(final HttpServletRequest request,
                                                            final MethodArgumentNotValidException e) {
        logger.warn("Method argument not valid exception occurred: [path={}]", request.getRequestURI());
        Map<String, Object> errors = new HashMap<>();
        for (FieldError error : e.getBindingResult().getFieldErrors()) {
            errors.put(error.getField(), error.getDefaultMessage());
        }
        return Response.error(400, "Validation failed", errors);
    }

    /**
     * 处理约束违反异常（@Validated注解）
     *
     * @param request HTTP请求对象
     * @param e       约束违反异常
     * @return 标准响应对象
     */
    @ExceptionHandler(ConstraintViolationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Response<?> handleConstraintViolationException(final HttpServletRequest request,
                                                          final ConstraintViolationException e) {
        logger.warn("Constraint violation exception occurred: [path={}]", request.getRequestURI());
        Map<String, Object> errors = new HashMap<>();
        Set<ConstraintViolation<?>> violations = e.getConstraintViolations();
        for (ConstraintViolation<?> violation : violations) {
            String path = violation.getPropertyPath().toString();
            String message = violation.getMessage();
            errors.put(path, message);
        }
        return Response.error(400, "Constraint violation", errors);
    }

    /**
     * 处理参数绑定异常
     *
     * @param request HTTP请求对象
     * @param e       参数绑定异常
     * @return 标准响应对象
     */
    @ExceptionHandler(BindException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Response<?> handleBindException(final HttpServletRequest request, final BindException e) {
        logger.warn("Bind exception occurred: [path={}]", request.getRequestURI());
        Map<String, Object> errors = new HashMap<>();
        for (FieldError error : e.getFieldErrors()) {
            errors.put(error.getField(), error.getDefaultMessage());
        }
        return Response.error(400, "Parameter binding failed", errors);
    }

    /**
     * 处理缺少请求参数异常
     *
     * @param request HTTP请求对象
     * @param e       缺少请求参数异常
     * @return 标准响应对象
     */
    @ExceptionHandler(MissingServletRequestParameterException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Response<?> handleMissingServletRequestParameterException(final HttpServletRequest request,
                                                                     final MissingServletRequestParameterException e) {
        logger.warn("Missing servlet request parameter: {} [path={}]", e.getParameterName(), request.getRequestURI());
        Map<String, Object> errorDetails = new HashMap<>();
        errorDetails.put("parameterName", e.getParameterName());
        errorDetails.put("parameterType", e.getParameterType());
        return Response.error(400, "Missing required parameter: " + e.getParameterName(), errorDetails);
    }

    /**
     * 处理方法参数类型不匹配异常
     *
     * @param request HTTP请求对象
     * @param e       方法参数类型不匹配异常
     * @return 标准响应对象
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Response<?> handleMethodArgumentTypeMismatchException(final HttpServletRequest request,
                                                                  final MethodArgumentTypeMismatchException e) {
        logger.warn("Method argument type mismatch: {} [path={}]", e.getName(), request.getRequestURI());
        Map<String, Object> errorDetails = new HashMap<>();
        errorDetails.put("parameterName", e.getName());
        errorDetails.put("requiredType", e.getRequiredType() != null ? e.getRequiredType().getName() : "unknown");
        errorDetails.put("providedValue", e.getValue());
        return Response.error(400, "Invalid parameter type for: " + e.getName(), errorDetails);
    }

    /**
     * 处理HTTP请求方法不支持异常
     *
     * @param request HTTP请求对象
     * @param e       HTTP请求方法不支持异常
     * @return 标准响应对象
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    @ResponseStatus(HttpStatus.METHOD_NOT_ALLOWED)
    public Response<?> handleHttpRequestMethodNotSupportedException(final HttpServletRequest request,
                                                                      final HttpRequestMethodNotSupportedException e) {
        logger.warn("HTTP request method not supported: {} [path={}]", e.getMethod(), request.getRequestURI());
        Map<String, Object> errorDetails = new HashMap<>();
        errorDetails.put("method", e.getMethod());
        errorDetails.put("supportedMethods", e.getSupportedMethods());
        return Response.error(405, "HTTP method " + e.getMethod() + " is not supported", errorDetails);
    }

    /**
     * 处理未找到处理器异常
     *
     * @param request HTTP请求对象
     * @param e       未找到处理器异常
     * @return 标准响应对象
     */
    @ExceptionHandler(NoHandlerFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Response<?> handleNoHandlerFoundException(final HttpServletRequest request,
                                                      final NoHandlerFoundException e) {
        logger.warn("No handler found: {} [path={}]", e.getHttpMethod(), request.getRequestURI());
        Map<String, Object> errorDetails = new HashMap<>();
        errorDetails.put("httpMethod", e.getHttpMethod());
        errorDetails.put("requestURL", e.getRequestURL());
        return Response.error(404, "Resource not found: " + request.getRequestURI(), errorDetails);
    }

    /**
     * 处理非法参数异常
     *
     * @param request HTTP请求对象
     * @param e       非法参数异常
     * @return 标准响应对象
     */
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Response<?> handleIllegalArgumentException(final HttpServletRequest request,
                                                      final IllegalArgumentException e) {
        logger.warn("Illegal argument exception occurred: {} [path={}]", e.getMessage(), request.getRequestURI());
        return Response.error(400, "Invalid argument: " + e.getMessage());
    }

    /**
     * 处理非法状态异常
     *
     * @param request HTTP请求对象
     * @param e       非法状态异常
     * @return 标准响应对象
     */
    @ExceptionHandler(IllegalStateException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Response<?> handleIllegalStateException(final HttpServletRequest request,
                                                   final IllegalStateException e) {
        logger.warn("Illegal state exception occurred: {} [path={}]", e.getMessage(), request.getRequestURI());
        return Response.error(400, "Invalid state: " + e.getMessage());
    }

    /**
     * 处理所有未捕获的异常
     *
     * @param request HTTP请求对象
     * @param e       异常
     * @return 标准响应对象
     */
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Response<?> handleException(final HttpServletRequest request, final Exception e) {
        logger.error("Unhandled exception occurred: [path={}]", request.getRequestURI(), e);
        String message = e.getClass().getSimpleName() + ": " + e.getMessage();
        if (message.length() > 200) {
            message = message.substring(0, 200) + "...";
        }
        return Response.error(500, "Internal server error: " + message);
    }
}
