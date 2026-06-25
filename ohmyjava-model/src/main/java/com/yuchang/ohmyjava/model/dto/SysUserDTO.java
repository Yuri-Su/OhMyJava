package com.yuchang.ohmyjava.model.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.io.Serializable;

/**
 * 用户 DTO（Data Transfer Object — 接收前端请求参数）
 *
 * @author yuchang
 */
@Data
public class SysUserDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 用户ID（更新时必填） */
    private Long id;

    /** 用户名 */
    @NotBlank(message = "用户名不能为空")
    @Size(min = 4, max = 64, message = "用户名长度为 4-64 个字符")
    private String username;

    /** 密码 */
    @NotBlank(message = "密码不能为空")
    @Size(min = 6, max = 128, message = "密码长度为 6-128 个字符")
    private String password;

    /** 昵称 */
    @Size(max = 64, message = "昵称长度不能超过 64 个字符")
    private String nickname;

    /** 邮箱 */
    @Email(message = "邮箱格式不正确")
    private String email;

    /** 手机号 */
    @Size(max = 32, message = "手机号长度不能超过 32 个字符")
    private String phone;

    /** 状态（0：禁用，1：正常） */
    private Integer status;
}
