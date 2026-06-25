package com.yuchang.ohmyjava.api.remote;

import com.yuchang.ohmyjava.api.remote.fallback.UserFeignFallbackFactory;
import com.yuchang.ohmyjava.common.core.domain.R;
import com.yuchang.ohmyjava.model.vo.SysUserVO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * 用户服务 Feign 接口
 * <p>
 * 其他微服务注入此接口即可远程调用用户服务，无需关心 HTTP 细节。
 * 调用失败时由 {@link UserFeignFallbackFactory} 执行降级逻辑。
 * </p>
 *
 * @author yuchang
 */
@FeignClient(
        name = "ohmyjava-service",
        contextId = "userFeignClient",
        fallbackFactory = UserFeignFallbackFactory.class
)
public interface UserFeignClient {

    /**
     * 根据 ID 查询用户
     *
     * @param id 用户ID
     * @return 统一返回结果（用户信息）
     */
    @GetMapping("/user/{id}")
    R<SysUserVO> getUserById(@PathVariable("id") Long id);

    /**
     * 健康检查
     *
     * @return 服务状态
     */
    @GetMapping("/user/health")
    R<String> health();
}
