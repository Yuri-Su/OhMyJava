package com.yuchang.ohmyjava.common.constant;

/**
 * 通用常量
 *
 * @author yuchang
 */
public final class CommonConstants {

    private CommonConstants() {
        // 防止实例化
    }

    // ==================== 状态码 ====================

    /** 成功 */
    public static final int SUCCESS_CODE = 200;

    /** 失败 */
    public static final int FAIL_CODE = 500;

    /** 未认证 */
    public static final int UNAUTHORIZED_CODE = 401;

    /** 禁止访问 */
    public static final int FORBIDDEN_CODE = 403;

    // ==================== 请求头 ====================

    /** Authorization 请求头 */
    public static final String HEADER_AUTHORIZATION = "Authorization";

    /** 网关透传 — 用户ID */
    public static final String HEADER_USER_ID = "X-User-Id";

    /** 网关透传 — 用户名 */
    public static final String HEADER_USERNAME = "X-Username";

    /** Token 前缀 */
    public static final String TOKEN_PREFIX = "Bearer ";
}
