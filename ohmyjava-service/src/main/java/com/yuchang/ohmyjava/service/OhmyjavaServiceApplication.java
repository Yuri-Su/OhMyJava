package com.yuchang.ohmyjava.service;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * 业务服务启动类
 * <p>
 * 启动顺序：先启动 Nacos → 再启动 Gateway → 最后启动 Service
 * </p>
 *
 * @author yuchang
 */
@SpringBootApplication(scanBasePackages = "com.yuchang.ohmyjava")
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.yuchang.ohmyjava.api.remote")
@MapperScan("com.yuchang.ohmyjava.service.mapper")
public class OhmyjavaServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(OhmyjavaServiceApplication.class, args);
    }
}
