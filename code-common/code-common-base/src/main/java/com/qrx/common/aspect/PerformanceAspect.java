package com.qrx.common.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 性能监控切面
 *
 * <p>自动拦截所有Spring管理的Bean方法，记录方法执行时间和调用统计</p>
 *
 * <p>监控内容包括：</p>
 * <ul>
 *   <li>方法执行时间</li>
 *   <li>方法调用次数</li>
 *   <li>平均执行时间</li>
 *   <li>最大执行时间</li>
 *   <li>最小执行时间</li>
 * </ul>
 *
 * @author qrx
 * @version 1.0.0
 * @since 2024-01-01
 */
@Aspect
@Component
public class PerformanceAspect {

    private static final Logger logger = LoggerFactory.getLogger(PerformanceAspect.class);

    private static final long SLOW_METHOD_THRESHOLD_MS = 3000;

    private final ConcurrentHashMap<String, MethodStats> methodStatsMap = new ConcurrentHashMap<>();

    /**
     * 定义切点：所有Spring管理的Bean方法
     */
    @Pointcut("execution(* com.qrx.common..*(..)) || execution(* com.qrx..controller..*(..))")
    public void performancePointcut() {
    }

    /**
     * 环绕通知：监控方法性能
     *
     * @param joinPoint 连接点
     * @return 方法返回值
     * @throws Throwable 如果方法执行抛出异常
     */
    @Around("performancePointcut()")
    public Object around(final ProceedingJoinPoint joinPoint) throws Throwable {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = signature.getMethod().getName();
        String methodKey = className + "." + methodName;

        long startTime = System.currentTimeMillis();

        try {
            return joinPoint.proceed();
        } finally {
            long executionTime = System.currentTimeMillis() - startTime;

            MethodStats stats = methodStatsMap.computeIfAbsent(methodKey, k -> new MethodStats());
            stats.record(executionTime);

            if (executionTime > SLOW_METHOD_THRESHOLD_MS) {
                logger.warn("[PERFORMANCE] Slow method detected: {}.{} - execution time: {}ms",
                        className, methodName, executionTime);
            }
        }
    }

    /**
     * 获取方法统计信息
     *
     * @param methodKey 方法标识
     * @return 方法统计信息，如果不存在返回null
     */
    public MethodStats getMethodStats(final String methodKey) {
        return methodStatsMap.get(methodKey);
    }

    /**
     * 获取所有方法统计信息
     *
     * @return 所有方法统计信息
     */
    public ConcurrentHashMap<String, MethodStats> getAllMethodStats() {
        return methodStatsMap;
    }

    /**
     * 清除所有统计信息
     */
    public void clearStats() {
        methodStatsMap.clear();
    }

    /**
     * 打印统计信息
     */
    public void printStats() {
        logger.info("========== Method Performance Statistics ==========");
        methodStatsMap.forEach((key, stats) -> {
            logger.info("Method: {} - Calls: {}, Avg: {}ms, Min: {}ms, Max: {}ms",
                    key, stats.getCount(), stats.getAverageTime(), stats.getMinTime(), stats.getMaxTime());
        });
        logger.info("==================================================");
    }

    /**
     * 方法统计信息类
     */
    public static class MethodStats {
        private final AtomicLong count = new AtomicLong(0);
        private final AtomicLong totalTime = new AtomicLong(0);
        private final AtomicLong minTime = new AtomicLong(Long.MAX_VALUE);
        private final AtomicLong maxTime = new AtomicLong(0);

        /**
         * 记录方法执行
         *
         * @param executionTime 执行时间（毫秒）
         */
        public void record(final long executionTime) {
            count.incrementAndGet();
            totalTime.addAndGet(executionTime);

            long currentMin = minTime.get();
            while (executionTime < currentMin) {
                if (minTime.compareAndSet(currentMin, executionTime)) {
                    break;
                }
                currentMin = minTime.get();
            }

            long currentMax = maxTime.get();
            while (executionTime > currentMax) {
                if (maxTime.compareAndSet(currentMax, executionTime)) {
                    break;
                }
                currentMax = maxTime.get();
            }
        }

        /**
         * 获取调用次数
         *
         * @return 调用次数
         */
        public long getCount() {
            return count.get();
        }

        /**
         * 获取总执行时间
         *
         * @return 总执行时间（毫秒）
         */
        public long getTotalTime() {
            return totalTime.get();
        }

        /**
         * 获取平均执行时间
         *
         * @return 平均执行时间（毫秒）
         */
        public long getAverageTime() {
            long cnt = count.get();
            return cnt > 0 ? totalTime.get() / cnt : 0;
        }

        /**
         * 获取最小执行时间
         *
         * @return 最小执行时间（毫秒）
         */
        public long getMinTime() {
            long min = minTime.get();
            return min == Long.MAX_VALUE ? 0 : min;
        }

        /**
         * 获取最大执行时间
         *
         * @return 最大执行时间（毫秒）
         */
        public long getMaxTime() {
            return maxTime.get();
        }

        @Override
        public String toString() {
            return "MethodStats{" +
                    "count=" + count +
                    ", avgTime=" + getAverageTime() +
                    ", minTime=" + getMinTime() +
                    ", maxTime=" + getMaxTime() +
                    '}';
        }
    }
}
