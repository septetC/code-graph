package com.qrx.admin;

import org.mybatis.spring.annotation.MapperScan;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.qrx.admin", "com.qrx.common"})
@MapperScan("com.qrx.admin.mapper")
public class CodeGraphAdminApplication {
    private static final Logger logger = LogManager.getLogger(CodeGraphAdminApplication.class);

    public static void main(String[] args) {
        logger.info("CodeGraphAdminApplication starting...");
        SpringApplication.run(CodeGraphAdminApplication.class, args);
        logger.info("CodeGraphAdminApplication started successfully");
    }

}
