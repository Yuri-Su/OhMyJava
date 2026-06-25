# OhMyJava — 企业级 Spring Cloud Alibaba 微服务脚手架

## 一、技术栈

| 组件                   | 版本         | 说明              |
|----------------------|------------|-----------------|
| JDK                  | 25         | 长期支持版本          |
| Spring Boot          | 4.0.6      | 应用框架            |
| Spring Cloud         | 2025.0.0   | 微服务框架           |
| Spring Cloud Alibaba | 2025.0.0.0 | 阿里巴巴微服务组件       |
| Nacos                | 2.x        | 服务注册/发现 + 配置中心  |
| Spring Cloud Gateway | -          | API 网关（WebFlux） |
| OpenFeign            | -          | 声明式远程调用         |
| Sentinel             | -          | 流量控制 / 熔断降级     |
| MyBatis-Plus         | 3.5.9      | ORM 框架          |
| PostgreSQL           | 14.x+      | 关系型数据库          |
| Redis                | 6.x+       | 缓存 / 分布式锁       |
| Hutool               | 5.8.32     | Java 工具包        |
| Knife4j              | 4.5.0      | API 文档（Swagger） |
| Lombok               | -          | 代码简化            |

---

## 二、项目结构

```
ohmyjava-cloud/                          # 父工程（pom，统一版本管理）
├── ohmyjava-common/                     # 公共模块
│   └── com.yuchang.ohmyjava.common
│       ├── core.domain.R                # 统一返回结果
│       ├── core.exception.BusinessException  # 自定义业务异常
│       ├── core.exception.GlobalExceptionHandler  # 全局异常处理器
│       ├── core.config.CorsConfig       # 全局跨域配置
│       └── constant.CommonConstants    # 通用常量
│
├── ohmyjava-model/                      # 模型模块
│   └── com.yuchang.ohmyjava.model
│       ├── entity.BaseEntity            # 基础实体（id/createTime/updateTime/deleted）
│       ├── entity.SysUser               # 系统用户实体
│       ├── dto.SysUserDTO               # 用户请求参数
│       ├── vo.SysUserVO                 # 用户响应视图
│       └── enums.ResultCode             # 结果码枚举
│
├── ohmyjava-api/                        # API 模块
│   └── com.yuchang.ohmyjava.api
│       ├── remote.UserFeignClient       # OpenFeign 远程调用接口
│       └── remote.fallback.UserFeignFallbackFactory  # Feign 降级工厂
│
├── ohmyjava-service/                    # 业务服务模块
│   └── com.yuchang.ohmyjava.service
│       ├── OhmyjavaServiceApplication   # 启动类
│       ├── controller.UserController    # 用户控制器
│       ├── service.UserService          # 用户服务接口
│       ├── service.impl.UserServiceImpl # 用户服务实现
│       └── mapper.UserMapper            # MyBatis-Plus Mapper
│   └── resources/
│       ├── bootstrap.yml                # Nacos 配置
│       └── application.yml              # 应用配置
│
├── ohmyjava-gateway/                    # 网关模块
│   └── com.yuchang.ohmyjava.gateway
│       ├── OhmyjavaGatewayApplication   # 网关启动类
│       └── filter.AuthGlobalFilter      # 全局认证过滤器
│   └── resources/
│       ├── bootstrap.yml                # Nacos 配置
│       └── application.yml              # 网关路由配置
│
└── sql/
    └── ohmyjava.sql                     # 数据库初始化脚本
```

---

## 三、模块依赖关系

```
ohmyjava-common  ←──────────────────────────────────┐
       ↑                                             │
ohmyjava-model   ←──────────────────────┐            │
       ↑                                │            │
ohmyjava-api  (depends on common + model)            │
       ↑                                │            │
ohmyjava-service (depends on api + common + model)   │
                                                     │
ohmyjava-gateway (独立，不依赖 common/model/api)      │
```

> **设计原则**：Gateway 基于 WebFlux，Common 基于 spring-web（WebMVC），两者不混合依赖，避免冲突。

---

## 四、启动步骤

### 4.1 环境准备

| 组件         | 默认端口 | 下载地址                                 |
|------------|------|--------------------------------------|
| JDK 25     | -    | https://adoptium.net/                |
| PostgreSQL | 5432 | https://www.postgresql.org/download/ |
| Redis 6.x+ | 6379 | https://redis.io/download/           |
| Nacos 2.x  | 8848 | https://nacos.io/download/           |

### 4.4 切换 Java 版本并编译项目

```bash
# 切换到项目要求的 Java 25
sdk use java 25.0.2-zulu

# 验证 Java 版本
java -version

# 在项目根目录执行编译
mvn clean install -DskipTests
```

### 4.5 启动微服务（按顺序）

```
① Nacos（已启动）
② Gateway  →  端口 9000
③ Service  →  端口 8080
```

```bash
# 启动网关
java -jar ohmyjava-gateway/target/ohmyjava-gateway-1.0.0-SNAPSHOT.jar

# 启动业务服务
java -jar ohmyjava-service/target/ohmyjava-service-1.0.0-SNAPSHOT.jar
```

> **💡 提示**：项目提供了自动化钩子脚本，会在执行命令前自动切换到 Java 25。详见 [`.hooks/README.md`](.hooks/README.md)。
>
> ```bash
> # 使用钩子脚本编译项目
> ./.hooks/mvn-wrapper.sh clean install -DskipTests
>
> # 使用钩子脚本启动服务
> ./.hooks/java-wrapper.sh -jar ohmyjava-service/target/ohmyjava-service-1.0.0-SNAPSHOT.jar
> ```

---

## 五、测试接口

### 5.1 直接访问 Service（端口 8080）

```bash
# 健康检查
curl http://localhost:8080/user/health

# 查询用户（ID=1）
curl http://localhost:8080/user/1

# 创建用户
curl -X POST http://localhost:8080/user \
  -H "Content-Type: application/json" \
  -d '{"username":"wangwu","password":"123456","nickname":"王五","email":"wangwu@test.com"}'

# 更新用户
curl -X PUT http://localhost:8080/user \
  -H "Content-Type: application/json" \
  -d '{"id":4,"nickname":"王五（已更新）"}'

# 删除用户
curl -X DELETE http://localhost:8080/user/4
```

### 5.2 通过 Gateway 访问（端口 9000）

```bash
# 通过网关路由到 Service（路径 /api/service/** → StripPrefix=1 → /service/**）
# 注意：需要携带 Token（网关 AuthGlobalFilter 会校验）

# 健康检查（白名单，无需 Token）
curl http://localhost:9000/api/service/user/health

# 查询用户（需要 Token）
curl http://localhost:9000/api/service/user/1 \
  -H "Authorization: Bearer test-token"
```

### 5.3 API 文档

启动 Service 后访问 Knife4j 文档：

```
http://localhost:8080/doc.html
```

---

## 六、微服务调用测试

### 6.1 OpenFeign 远程调用

如果新增一个 `order-service`，需要调用用户服务查询用户信息：

```java
// 1. 在 order-service 中引入 ohmyjava-api 依赖
// 2. 注入 UserFeignClient
@RestController
@RequiredArgsConstructor
public class OrderController {

    private final UserFeignClient userFeignClient;

    @GetMapping("/order/{orderId}")
    public R<String> getOrder(@PathVariable Long orderId) {
        // 远程调用用户服务
        R<SysUserVO> userResult = userFeignClient.getUserById(1L);
        SysUserVO user = userResult.getData();
        return R.ok("订单属于: " + user.getNickname());
    }
}
```

### 6.2 Sentinel 流控测试

1. 访问 Sentinel 控制台：`http://localhost:8858`
2. 在控制台对 `ohmyjava-service` 的接口设置流控规则
3. 快速刷新接口，观察限流效果

---

## 七、配置说明

### 7.1 Nacos 配置中心

`bootstrap.yml` 中配置了 Nacos 地址和命名空间。可在 Nacos 控制台创建配置文件：

- Data ID: `ohmyjava-service.yaml`
- Group: `DEFAULT_GROUP`
- 格式: YAML

配置内容会自动注入到 Spring 环境中，实现**配置热更新**。

### 7.2 MyBatis-Plus 配置

| 配置项                          | 值       | 说明     |
|------------------------------|---------|--------|
| id-type                      | auto    | 主键自增   |
| logic-delete-field           | deleted | 逻辑删除字段 |
| map-underscore-to-camel-case | true    | 下划线转驼峰 |

### 7.3 Redis 配置

默认连接 `localhost:6379`，数据库 0。如需修改，在 `application.yml` 中调整。

---

## 八、常见问题

### Q1: 启动报错 `No Spring Cloud Gateway routes configured`

确保 `application.yml` 中 `spring.cloud.gateway.routes` 配置正确，且 Nacos 已启动。

### Q2: OpenFeign 调用失败

检查：

1. 目标服务是否已在 Nacos 注册
2. `@EnableFeignClients` 的 `basePackages` 是否正确
3. 是否引入了 `spring-cloud-starter-loadbalancer`（替代已废弃的 Ribbon）

### Q3: MyBatis-Plus 找不到 Mapper

确保启动类上的 `@MapperScan` 路径正确，且 Mapper 接口加了 `@Mapper` 注解。

---

## 九、扩展建议

| 方向    | 推荐方案                                    |
|-------|-----------------------------------------|
| 链路追踪  | SkyWalking / Micrometer Tracing         |
| 分布式事务 | Seata                                   |
| 消息队列  | RabbitMQ / RocketMQ                     |
| 容器化部署 | Docker + Kubernetes                     |
| CI/CD | Jenkins / GitHub Actions                |
| 日志中心  | ELK (Elasticsearch + Logstash + Kibana) |

---

> **作者**: yuchang  
> **版本**: 1.0.0-SNAPSHOT  
> **日期**: 2026-06-10
