package com.sustar.exception;

/**
 * 资源未找到异常
 * 当请求的资源不存在时抛出此异常
 */
public class ResourceNotFoundException extends RuntimeException {
    
    /**
     * 构造函数
     * @param message 异常信息
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
