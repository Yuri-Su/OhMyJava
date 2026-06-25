package com.yuchang.ohmyjava.api.remote.fallback;

import com.yuchang.ohmyjava.api.remote.UserFeignClient;
import com.yuchang.ohmyjava.common.core.domain.R;
import com.yuchang.ohmyjava.model.vo.SysUserVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

/**
 * 用户服务 Feign 降级工厂
 * <p>
 * 当远程调用失败（超时、异常、服务不可用）时，执行此处的降级逻辑，
 * 防止故障在微服务间级联传播。
 * </p>
 *
 * @author yuchang
 */
@Slf4j
@Component
public class UserFeignFallbackFactory implements FallbackFactory<UserFeignClient> {

    @Override
    public UserFeignClient create(Throwable cause) {
        log.error("用户服务调用失败，执行降级逻辑", cause);
        return new UserFeignClient() {
            @Override
            public R<SysUserVO> getUserById(Long id) {
                return R.fail("用户服务暂时不可用，请稍后重试");
            }

            @Override
            public R<String> health() {
                return R.fail("用户服务暂时不可用");
            }
        };
    }
}
