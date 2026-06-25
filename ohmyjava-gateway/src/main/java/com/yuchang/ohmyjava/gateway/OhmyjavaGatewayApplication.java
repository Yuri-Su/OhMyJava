package com.yuchang.ohmyjava.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * 网关启动类
 * <p>
 * 网关基于 Spring Cloud Gateway（WebFlux），不要引入 spring-boot-starter-web。
 * 启动顺序：Nacos → Gateway → Service
 * </p>
 *
 * @author yuchang
 */
@SpringBootApplication
@EnableDiscoveryClient
public class OhmyjavaGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(OhmyjavaGatewayApplication.class, args);
    }
}
