# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## 构建与运行

```bash
# 使用钩子脚本（推荐，自动切换 Java 版本）
./.hooks/mvn-wrapper.sh clean install -DskipTests
./.hooks/java-wrapper.sh -jar ohmyjava-gateway/target/ohmyjava-gateway-1.0.0-SNAPSHOT.jar
./.hooks/java-wrapper.sh -jar ohmyjava-service/target/ohmyjava-service-1.0.0-SNAPSHOT.jar

# 或手动执行
sdk use java 25.0.2-zulu
mvn clean install -DskipTests
java -jar ohmyjava-gateway/target/ohmyjava-gateway-1.0.0-SNAPSHOT.jar
java -jar ohmyjava-service/target/ohmyjava-service-1.0.0-SNAPSHOT.jar
```

环境要求：Java 25、Maven（系统安装，无 wrapper）、PostgreSQL（`localhost:5432`）、Redis（`localhost:6379`）、Nacos 2.x（
`localhost:8848`）。数据库初始化脚本：`sql/ohmyjava.sql`。

## SDKMAN 版本管理

项目使用 SDKMAN 管理 Java 版本。

## 模块架构

```
ohmyjava-cloud（父 POM）
├── ohmyjava-common   — R<T> 统一响应、GlobalExceptionHandler、CorsConfig、BusinessException
├── ohmyjava-model    — BaseEntity、实体、DTO、VO、ResultCode 枚举（无 Spring 依赖）
├── ohmyjava-api      — Feign Client 接口 + FallbackFactory 降级工厂
├── ohmyjava-service  — Spring Boot 应用：Controller → Service → Mapper（MyBatis-Plus）
└── ohmyjava-gateway  — Spring Cloud Gateway（WebFlux），与其他模块完全独立
```

依赖链：`common ← model ← api ← service`。Gateway 不依赖上述任何模块。

**关键约束**：Gateway 基于 WebFlux，common 基于 WebMVC（`spring-boot-starter-web`）。两者不得混入同一模块，否则 Spring
上下文启动失败。

## 核心模式

- **统一响应**：所有 Controller 方法返回 `R<T>`（code/msg/data）。使用 `ResultCode` 枚举定义状态码；业务异常通过
  `BusinessException` 抛出。
- **DTO/VO 分离**：输入用 DTO（带 Jakarta `@Valid` 校验注解），输出用 VO（隐藏 password 等敏感字段）。转换使用
  `BeanUtils.copyProperties()`。
- **MyBatis-Plus 约定**：Mapper 接口加 `@Mapper` 并继承 `BaseMapper<T>`；Service 接口继承 `IService<T>`，实现类继承
  `ServiceImpl`。逻辑删除用 `@TableLogic`，时间自动填充用 `@TableField(fill=...)`。
- **网关鉴权**：`AuthGlobalFilter`（order=-100）校验 `Authorization` 请求头，通过 `X-User-Id`/`X-Username` 转发用户身份。白名单路径（如
  `/user/health`）跳过鉴权。
- **Feign 服务间调用**：在 `ohmyjava-api` 中定义 `@FeignClient(name="...", fallbackFactory=...)`，FallbackFactory 通过
  Sentinel 提供熔断降级。

## 配置说明

Nacos 配置在 `bootstrap.yml`（namespace: `dev`，group: `DEFAULT_GROUP`），模块级配置在 `application.yml`。Gateway 路由规则：
`Path=/api/service/**` → `StripPrefix=1` → `lb://ohmyjava-service`。

Knife4j 接口文档：`http://localhost:8080/doc.html`（直连 Service 时）。

## 代码搜索

**优先使用 CodeGraph** 进行代码搜索、符号查询、调用链分析和影响分析。

仅在 CodeGraph 无法满足需求时（如搜索注释、非代码文件），才回退到 ripgrep/grep/find。
