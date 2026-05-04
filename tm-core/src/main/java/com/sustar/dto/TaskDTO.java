package com.sustar.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 任务数据传输对象
 * 用于在客户端和服务端之间传递任务数据
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TaskDTO {
    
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
     * 完成状态：true-已完成，false-未完成
     */
    private Boolean completed;
}
