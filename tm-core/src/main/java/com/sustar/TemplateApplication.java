package com.sustar;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Task Manager 核心服务启动类
 * 微服务应用的入口点
 */
@SpringBootApplication
public class TemplateApplication {

    /**
     * 主方法
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        SpringApplication.run(TemplateApplication.class, args);
    }
}
