package com.yuchang.ohmyjava.service;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * 服务模块启动测试
 * <p>
 * 需要本地 Nacos 和 MySQL 可用才能通过。
 * 如需跳过，可使用 @SpringBootTest(properties = "spring.cloud.nacos.discovery.enabled=false")
 * </p>
 */
@SpringBootTest
class OhmyjavaServiceApplicationTests {

    @Test
    void contextLoads() {
        // 验证 Spring 容器能正常启动
    }
}
