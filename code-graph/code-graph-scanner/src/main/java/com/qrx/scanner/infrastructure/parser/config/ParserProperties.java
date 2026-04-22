package com.qrx.scanner.infrastructure.parser.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * 解析器属性配置类
 *
 * @author yourcompany
 * @since 0.1.0
 */
@Data
@Component
@ConfigurationProperties(prefix = "parser")
public class ParserProperties {

    /**
     * 最大文件大小，默认5MB
     */
    private String maxFileSize = "5MB";

    /**
     * 批处理大小
     */
    private Integer batchSize = 500;

    /**
     * 解析超时时间（秒）
     */
    private Long parseTimeoutSeconds = 300L;

    /**
     * 跳过处理的注解列表
     */
    private List<String> skipAnnotations = new ArrayList<>();

    /**
     * 线程池配置
     */
    private ThreadPoolConfig threadPool = new ThreadPoolConfig();

    /**
     * 线程池配置内部类
     */
    @Data
    public static class ThreadPoolConfig {

        /**
         * 核心线程数
         */
        private Integer coreSize = Runtime.getRuntime().availableProcessors();

        /**
         * 最大线程数
         */
        private Integer maxSize = coreSize * 2;

        /**
         * 队列容量
         */
        private Integer queueCapacity = 200;
    }
}