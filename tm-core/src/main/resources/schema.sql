-- 注意：数据库 task_management 需要提前手动创建
-- 执行命令：CREATE DATABASE task_management DEFAULT CHARACTER SET utf8mb4;

-- 使用数据库
USE task_management;

-- 创建 tasks 表
CREATE TABLE IF NOT EXISTS tasks (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    title VARCHAR(255) NOT NULL COMMENT '任务标题',
    description TEXT COMMENT '任务描述',
    completed TINYINT(1) DEFAULT 0 COMMENT '完成状态：0-未完成，1-已完成',
    create_time DATETIME NOT NULL COMMENT '创建时间',
    update_time DATETIME NOT NULL COMMENT '更新时间',
    INDEX idx_title (title),
    INDEX idx_completed (completed)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='任务表';


