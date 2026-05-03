package com.sustar.vo;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class TaskVO {
    private Long id;
    private String title;
    private String description;
    private String completedDesc; // Completed/Not Completed
    private LocalDateTime createTime;
}
