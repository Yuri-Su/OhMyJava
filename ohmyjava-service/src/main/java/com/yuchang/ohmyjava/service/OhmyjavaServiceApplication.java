package com.yuchang.ohmyjava.service;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 业务服务启动类
 *
 * @author yuchang
 */
@SpringBootApplication(scanBasePackages = "com.yuchang.ohmyjava")
@MapperScan("com.yuchang.ohmyjava.service.mapper")
public class OhmyjavaServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(OhmyjavaServiceApplication.class, args);
    }
}
