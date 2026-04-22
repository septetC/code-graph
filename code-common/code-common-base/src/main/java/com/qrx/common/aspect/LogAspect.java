package com.qrx.common.aspect;

import com.qrx.common.annotation.Log;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * 日志切面
 *
 * <p>自动拦截标注了@Log注解的方法，记录方法调用日志</p>
 *
 * <p>日志内容包括：</p>
 * <ul>
 *   <li>方法名称和类名</li>
 *   <li>方法参数（可配置脱敏）</li>
 *   <li>方法返回值（可配置）</li>
 *   <li>方法执行时间</li>
 *   <li>异常信息（如果有）</li>
 * </ul>
 *
 * @author qrx
 * @version 1.0.0
 * @since 2024-01-01
 */
@Aspect
@Component
public class LogAspect {

    private static final Logger logger = LoggerFactory.getLogger(LogAspect.class);

    private static final String TRACE_ID_KEY = "trac eId";
    private static final String METHOD_KEY = "method";
    private static final String CLASS_KEY = "class";

    /**
     * 定义切点：所有标注@Log注解的方法
     */
    @Pointcut("@annotation(com.qrx.common.annotation.Log)")
    public void logPointcut() {
    }

    /**
     * 环绕通知：记录方法调用
     *
     * @param joinPoint 连接点
     * @param log       日志注解
     * @return 方法返回值
     * @throws Throwable 如果方法执行抛出异常
     */
    @Around("logPointcut() && @annotation(log)")
    public Object around(final ProceedingJoinPoint joinPoint, final Log log) throws Throwable {
        String traceId = UUID.randomUUID().toString().replace("-", "").substring(0, 16);
        long startTime = System.currentTimeMillis();

        try {
            MDC.put(TRACE_ID_KEY, traceId);

            MethodSignature signature = (MethodSignature) joinPoint.getSignature();
            Method method = signature.getMethod();
            String className = joinPoint.getTarget().getClass().getSimpleName();
            String methodName = method.getName();

            MDC.put(CLASS_KEY, className);
            MDC.put(METHOD_KEY, methodName);

            String logDescription = log.value();
            Log.LogType logType = log.type();

            if (logDescription.isEmpty()) {
                logDescription = methodName;
            }

            Object[] args = joinPoint.getArgs();
            Map<String, Object> params = new HashMap<>();

            if (log.logParams() && args != null && args.length > 0) {
                Parameter[] parameters = method.getParameters();
                for (int i = 0; i < args.length; i++) {
                    String paramName = parameters[i].getName();
                    Object paramValue = args[i];
                    if (isExcludeParam(paramName, log.excludeParams())) {
                        paramValue = "***";
                    } else if (log.maskParamsLength() > 0 && paramValue instanceof String) {
                        String strValue = (String) paramValue;
                        paramValue = strValue.length() > log.maskParamsLength()
                                ? strValue.substring(0, log.maskParamsLength()) + "..."
                                : strValue;
                    }
                    params.put(paramName, paramValue);
                }
            }

            logger.info("[{}] {} - {}.{} - params: {}",
                    logType.name(),
                    logDescription,
                    className,
                    methodName,
                    params);

            Object result = joinPoint.proceed();

            if (log.logResult()) {
                logger.info("[{}] {} - {}.{} - result: {}",
                        logType.name(),
                        logDescription,
                        className,
                        methodName,
                        result);
            }

            return result;

        } catch (Throwable e) {
            if (log.logException()) {
                MethodSignature signature = (MethodSignature) joinPoint.getSignature();
                String className = joinPoint.getTarget().getClass().getSimpleName();
                String methodName = signature.getMethod().getName();

                logger.error("[{}] {} - {}.{} - exception: {} - message: {}",
                        log.type().name(),
                        log.value(),
                        className,
                        methodName,
                        e.getClass().getSimpleName(),
                        e.getMessage());
            }
            throw e;

        } finally {
            if (log.logExecutionTime()) {
                long executionTime = System.currentTimeMillis() - startTime;
                MethodSignature signature = (MethodSignature) joinPoint.getSignature();
                String className = joinPoint.getTarget().getClass().getSimpleName();
                String methodName = signature.getMethod().getName();

                logger.info("[{}] {} - {}.{} - execution time: {}ms",
                        log.type().name(),
                        log.value(),
                        className,
                        methodName,
                        executionTime);
            }

            MDC.remove(TRACE_ID_KEY);
            MDC.remove(METHOD_KEY);
            MDC.remove(CLASS_KEY);
        }
    }

    /**
     * 判断参数是否应该被排除
     *
     * @param paramName       参数名称
     * @param excludeParams   排除参数列表
     * @return true-排除，false-不排除
     */
    private boolean isExcludeParam(final String paramName, final String[] excludeParams) {
        if (excludeParams == null || excludeParams.length == 0) {
            return false;
        }
        return Arrays.asList(excludeParams).contains(paramName.toLowerCase());
    }
}
