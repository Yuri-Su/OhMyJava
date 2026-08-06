package com.yuchang.ohmyjava.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 网关启动类
 * <p>
 * 网关基于 Spring Cloud Gateway（WebFlux），不要引入 spring-boot-starter-web。
 * </p>
 *
 * @author yuchang
 */
@SpringBootApplication
public class OhmyjavaGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(OhmyjavaGatewayApplication.class, args);
    }
}
