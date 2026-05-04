package com.sustar.vo;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 任务视图对象
 * 用于向前端展示任务数据
 */
@Data
public class TaskVO {
    
    /**
     * 任务ID
     */
    private Long id;
    
    /**
     * 任务标题
     */
    private String title;
    
    /**
     * 任务描述
     */
    private String description;
    
    /**
     * 完成状态描述："已完成" 或 "未完成"
     */
    private String completedDesc;
    
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
