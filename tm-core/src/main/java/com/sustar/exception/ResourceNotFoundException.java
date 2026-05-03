package com.sustar.exception;

// 自定义错误响应对象
//  任务未找到
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}