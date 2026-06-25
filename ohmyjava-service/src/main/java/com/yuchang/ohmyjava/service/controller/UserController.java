package com.yuchang.ohmyjava.service.controller;

import com.yuchang.ohmyjava.common.core.domain.R;
import com.yuchang.ohmyjava.model.dto.SysUserDTO;
import com.yuchang.ohmyjava.model.entity.SysUser;
import com.yuchang.ohmyjava.model.vo.SysUserVO;
import com.yuchang.ohmyjava.service.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户控制器
 * <p>
 * 标准三层架构：Controller → Service → Mapper
 * </p>
 *
 * @author yuchang
 */
@Tag(name = "用户管理", description = "用户 CRUD 接口")
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /**
     * 根据 ID 查询用户
     */
    @Operation(summary = "根据ID查询用户")
    @GetMapping("/{id}")
    public R<SysUserVO> getUserById(@PathVariable Long id) {
        SysUserVO userVO = userService.getUserDetailById(id);
        return R.ok(userVO);
    }

    /**
     * 创建用户
     */
    @Operation(summary = "创建用户")
    @PostMapping
    public R<Long> createUser(@Valid @RequestBody SysUserDTO dto) {
        SysUser user = new SysUser();
        BeanUtils.copyProperties(dto, user);
        userService.save(user);
        return R.ok(user.getId(), "创建成功");
    }

    /**
     * 更新用户
     */
    @Operation(summary = "更新用户")
    @PutMapping
    public R<Void> updateUser(@Valid @RequestBody SysUserDTO dto) {
        SysUser user = new SysUser();
        BeanUtils.copyProperties(dto, user);
        userService.updateById(user);
        return R.ok();
    }

    /**
     * 删除用户
     */
    @Operation(summary = "删除用户")
    @DeleteMapping("/{id}")
    public R<Void> deleteUser(@PathVariable Long id) {
        userService.removeById(id);
        return R.ok();
    }

    /**
     * 健康检查
     */
    @Operation(summary = "健康检查")
    @GetMapping("/health")
    public R<String> health() {
        return R.ok("ohmyjava-service is running");
    }
}
