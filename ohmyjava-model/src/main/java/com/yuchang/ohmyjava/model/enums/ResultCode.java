package com.yuchang.ohmyjava.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 结果码枚举
 * <p>
 * 统一管理状态码，避免硬编码。
 * 通用码 2xx / 4xx / 5xx 遵循 HTTP 语义；业务码 1xxx 为自定义。
 * </p>
 *
 * @author yuchang
 */
@Getter
@AllArgsConstructor
public enum ResultCode {

    // ==================== 通用 ====================
    SUCCESS(200, "操作成功"),
    FAIL(500, "操作失败"),
    BAD_REQUEST(400, "请求参数错误"),
    UNAUTHORIZED(401, "未认证"),
    FORBIDDEN(403, "禁止访问"),
    NOT_FOUND(404, "资源不存在"),
    METHOD_NOT_ALLOWED(405, "请求方法不支持"),

    // ==================== 业务错误码（1xxx） ====================
    USER_NOT_FOUND(1001, "用户不存在"),
    USER_ALREADY_EXISTS(1002, "用户已存在"),
    USERNAME_OR_PASSWORD_ERROR(1003, "用户名或密码错误"),
    ;

    /** 状态码 */
    private final int code;

    /** 消息 */
    private final String msg;
}
