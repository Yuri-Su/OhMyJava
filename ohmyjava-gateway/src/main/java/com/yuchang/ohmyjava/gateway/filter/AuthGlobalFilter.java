package com.yuchang.ohmyjava.gateway.filter;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;

/**
 * 网关全局认证过滤器
 * <p>
 * 职责：
 * 1. 白名单路径放行
 * 2. 校验请求是否携带 Token
 * 3. 解析用户信息并透传到下游服务
 * </p>
 *
 * @author yuchang
 */
@Slf4j
@Component
public class AuthGlobalFilter implements GlobalFilter, Ordered {

    /**
     * 白名单路径（无需认证即可访问）
     */
    private static final String[] WHITE_LIST = {
            "/auth/login",
            "/auth/register",
            "/user/health",
            "/doc.html",
            "/v3/api-docs",
            "/webjars/"
    };

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        String path = request.getURI().getPath();

        // 1. 白名单放行
        for (String whitePath : WHITE_LIST) {
            if (path.contains(whitePath)) {
                return chain.filter(exchange);
            }
        }

        // 2. 获取 Token
        String token = request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
        if (!StringUtils.hasText(token)) {
            log.warn("请求未携带 Token，已拦截: {}", path);
            return unauthorizedResponse(exchange, "未携带 Token，访问被拒绝");
        }

        // 3. TODO: Token 校验逻辑（集成 JWT / Redis）
        //    这里只是示例，实际应解析 JWT 并校验签名和有效期

        // 4. 解析用户信息并透传到下游服务
        ServerHttpRequest mutatedRequest = request.mutate()
                .header("X-User-Id", "1")
                .header("X-Username", "admin")
                .build();

        return chain.filter(exchange.mutate().request(mutatedRequest).build());
    }

    /**
     * 返回 401 未认证响应
     */
    private Mono<Void> unauthorizedResponse(ServerWebExchange exchange, String message) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(HttpStatus.UNAUTHORIZED);
        response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
        String body = "{\"code\":401,\"msg\":\"" + message + "\",\"data\":null}";
        DataBuffer buffer = response.bufferFactory().wrap(body.getBytes(StandardCharsets.UTF_8));
        return response.writeWith(Mono.just(buffer));
    }

    @Override
    public int getOrder() {
        // 优先级最高
        return -100;
    }
}
