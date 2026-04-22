package com.qrx.scanner.infrastructure.parser.config;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;
import java.util.concurrent.ForkJoinPool;

/**
 * 解析器配置类
 *
 * @author yourcompany
 * @since 0.1.0
 */
@EnableAsync
@Configuration
public class ParserConfig {
    private static final Logger logger = LogManager.getLogger(ParserConfig.class);

    /**
     * 创建解析线程池
     *
     * @param properties 解析器属性配置
     * @return ForkJoinPool实例
     */
    @Bean
    public ForkJoinPool parsePool(ParserProperties properties) {
        int coreSize = properties.getThreadPool().getCoreSize();
        logger.info("Creating ForkJoinPool with core size: {}", coreSize);
        return new ForkJoinPool(coreSize);
    }

    /**
     * 创建异步任务执行器
     *
     * @return 线程池执行器
     */
    @Bean(name = "asyncTaskExecutor")
    public Executor asyncTaskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(4);
        executor.setMaxPoolSize(8);
        executor.setQueueCapacity(100);
        executor.setThreadNamePrefix("async-");
        executor.setAllowCoreThreadTimeOut(true);
        executor.setKeepAliveSeconds(60);
        executor.setRejectedExecutionHandler(
                new java.util.concurrent.ThreadPoolExecutor.CallerRunsPolicy());
        executor.initialize();
        logger.info("Created async task executor with coreSize=4, maxSize=8, queueCapacity=100");
        return executor;
    }
}