package com.sustar.service.impl;

import com.sustar.dao.TaskDao;
import com.sustar.dto.TaskDTO;
import com.sustar.entity.TaskPO;
import com.sustar.service.TaskService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 任务服务实现类
 * 实现任务管理的具体业务逻辑
 */
@Service
public class TaskServiceImpl implements TaskService {

    private final TaskDao taskDao;

    public TaskServiceImpl(TaskDao taskDao) {
        this.taskDao = taskDao;
    }

    @Override
    public List<TaskDTO> getAllTasks() {
        return taskDao.selectList(null).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<TaskDTO> getTaskById(Long id) {
        TaskPO taskPO = taskDao.selectById(id);
        return taskPO != null ? Optional.of(convertToDTO(taskPO)) : Optional.empty();
    }

    @Override
    public List<TaskDTO> searchTasks(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllTasks();
        }
        return taskDao.searchByTitle(keyword).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public TaskDTO createTask(TaskDTO newTaskDto) {
        TaskPO taskPO = convertToPO(newTaskDto);
        taskPO.setCreateTime(LocalDateTime.now());
        taskPO.setUpdateTime(LocalDateTime.now());
        taskDao.insert(taskPO);
        return convertToDTO(taskPO);
    }

    @Override
    public Optional<TaskDTO> updateTask(TaskDTO updatedTaskDto) {
        Long id = updatedTaskDto.getId();
        TaskPO existingTask = taskDao.selectById(id);
        if (existingTask != null) {
            existingTask.setTitle(updatedTaskDto.getTitle());
            existingTask.setDescription(updatedTaskDto.getDescription());
            existingTask.setCompleted(updatedTaskDto.getCompleted() ? 1 : 0);
            existingTask.setUpdateTime(LocalDateTime.now());
            taskDao.updateById(existingTask);
            return Optional.of(convertToDTO(existingTask));
        }
        return Optional.empty();
    }

    @Override
    public boolean deleteTask(Long id) {
        return taskDao.deleteById(id) > 0;
    }

    /**
     * 将实体对象转换为数据传输对象
     * @param taskPO 实体对象
     * @return 数据传输对象
     */
    private TaskDTO convertToDTO(TaskPO taskPO) {
        return TaskDTO.builder()
                .id(taskPO.getId())
                .title(taskPO.getTitle())
                .description(taskPO.getDescription())
                .completed(taskPO.getCompleted() != null && taskPO.getCompleted() == 1)
                .build();
    }

    /**
     * 将数据传输对象转换为实体对象
     * @param taskDTO 数据传输对象
     * @return 实体对象
     */
    private TaskPO convertToPO(TaskDTO taskDTO) {
        TaskPO taskPO = new TaskPO();
        taskPO.setTitle(taskDTO.getTitle());
        taskPO.setDescription(taskDTO.getDescription());
        taskPO.setCompleted(taskDTO.getCompleted() != null && taskDTO.getCompleted() ? 1 : 0);
        return taskPO;
    }
}
