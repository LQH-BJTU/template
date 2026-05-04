package com.sustar.service;

import com.sustar.dto.TaskDTO;

import java.util.List;
import java.util.Optional;

/**
 * 任务服务接口
 * 定义任务管理的业务操作
 */
public interface TaskService {

    /**
     * 获取所有任务
     * @return 任务列表
     */
    List<TaskDTO> getAllTasks();

    /**
     * 根据 ID 获取任务
     * @param id 任务ID
     * @return 任务信息（可选）
     */
    Optional<TaskDTO> getTaskById(Long id);

    /**
     * 根据关键词搜索任务
     * @param keyword 搜索关键词
     * @return 匹配的任务列表
     */
    List<TaskDTO> searchTasks(String keyword);

    /**
     * 创建新任务
     * @param newTaskDto 新任务信息
     * @return 创建后的任务信息
     */
    TaskDTO createTask(TaskDTO newTaskDto);

    /**
     * 更新任务
     * @param updatedTaskDto 更新后的任务信息（包含任务ID）
     * @return 更新后的任务信息（可选）
     */
    Optional<TaskDTO> updateTask(TaskDTO updatedTaskDto);

    /**
     * 删除任务
     * @param id 任务ID
     * @return 是否删除成功
     */
    boolean deleteTask(Long id);
}
