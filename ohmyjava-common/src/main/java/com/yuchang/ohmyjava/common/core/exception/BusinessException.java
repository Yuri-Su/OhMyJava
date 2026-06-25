package com.yuchang.ohmyjava.common.core.exception;

import lombok.Getter;

/**
 * 自定义业务异常
 * <p>
 * 在业务逻辑中主动抛出，由全局异常处理器统一捕获并返回给前端
 * </p>
 *
 * @author yuchang
 */
@Getter
public class BusinessException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /** 错误码 */
    private final int code;

    public BusinessException(String message) {
        super(message);
        this.code = 500;
    }

    public BusinessException(int code, String message) {
        super(message);
        this.code = code;
    }
}
