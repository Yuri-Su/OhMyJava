package com.yuchang.ohmyjava.service;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * 服务模块启动测试
 * <p>
 * 测试环境禁用 Nacos 和 MySQL，使用 H2 内存数据库加载 Spring 容器。
 * </p>
 */
@SpringBootTest(properties = {
        "spring.cloud.nacos.discovery.enabled=false",
        "spring.cloud.nacos.config.enabled=false",
        "spring.datasource.url=jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1;MODE=MySQL",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "mybatis-plus.global-config.db-config.db-type=h2"
})
class OhmyjavaServiceApplicationTests {

    @Test
    void contextLoads() {
        // 验证 Spring 容器能正常启动
    }
}
