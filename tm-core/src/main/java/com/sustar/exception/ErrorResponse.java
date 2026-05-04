package com.sustar.exception;

import lombok.Getter;

/**
 * 错误响应对象
 * 用于返回统一格式的错误信息给客户端
 */
@Getter
public class ErrorResponse {
    
    /**
     * HTTP状态码
     */
    private int status;
    
    /**
     * 用户友好的错误信息
     */
    private String message;
    
    /**
     * 更详细的错误描述或异常类型
     */
    private String details;
    
    /**
     * 时间戳
     */
    private long timestamp;

    /**
     * 构造函数
     * @param status HTTP状态码
     * @param message 用户友好的错误信息
     * @param details 详细的错误描述
     */
    public ErrorResponse(int status, String message, String details) {
        this.status = status;
        this.message = message;
        this.details = details;
        this.timestamp = System.currentTimeMillis();
    }
}
