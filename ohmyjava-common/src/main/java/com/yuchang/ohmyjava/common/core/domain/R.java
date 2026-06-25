package com.yuchang.ohmyjava.common.core.domain;

import lombok.Data;

import java.io.Serializable;

/**
 * 统一返回结果封装
 * <p>
 * 所有接口统一使用此对象返回，前端根据 code 判断是否成功
 * </p>
 *
 * @param <T> 数据类型
 * @author yuchang
 */
@Data
public class R<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 状态码 */
    private int code;

    /** 提示消息 */
    private String msg;

    /** 返回数据 */
    private T data;

    // ==================== 成功 ====================

    public static <T> R<T> ok() {
        return restResult(null, 200, "操作成功");
    }

    public static <T> R<T> ok(T data) {
        return restResult(data, 200, "操作成功");
    }

    public static <T> R<T> ok(T data, String msg) {
        return restResult(data, 200, msg);
    }

    // ==================== 失败 ====================

    public static <T> R<T> fail() {
        return restResult(null, 500, "操作失败");
    }

    public static <T> R<T> fail(String msg) {
        return restResult(null, 500, msg);
    }

    public static <T> R<T> fail(int code, String msg) {
        return restResult(null, code, msg);
    }

    // ==================== 内部方法 ====================

    private static <T> R<T> restResult(T data, int code, String msg) {
        R<T> r = new R<>();
        r.setCode(code);
        r.setMsg(msg);
        r.setData(data);
        return r;
    }
}
