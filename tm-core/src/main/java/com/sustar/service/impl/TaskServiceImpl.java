package com.sustar.service.impl;

import com.sustar.dto.TaskDTO;
import com.sustar.entity.TaskPO;
import com.sustar.repository.TaskRepository;
import com.sustar.service.TaskService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public List<TaskDTO> getAllTasks() {
        return taskRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<TaskDTO> getTaskById(Long id) {
        return taskRepository.findById(id)
                .map(this::convertToDTO);
    }

    @Override
    public List<TaskDTO> searchTasks(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllTasks();
        }
        return taskRepository.findByTitleContaining(keyword).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public TaskDTO createTask(TaskDTO newTaskDto) {
        TaskPO taskPO = convertToPO(newTaskDto);
        TaskPO saved = taskRepository.save(taskPO);
        return convertToDTO(saved);
    }

    @Override
    public Optional<TaskDTO> updateTask(Long id, TaskDTO updatedTaskDto) {
        return taskRepository.findById(id)
                .map(existingTask -> {
                    existingTask.setTitle(updatedTaskDto.getTitle());
                    existingTask.setDescription(updatedTaskDto.getDescription());
                    existingTask.setCompleted(updatedTaskDto.getCompleted() ? 1 : 0);
                    TaskPO updated = taskRepository.save(existingTask);
                    return convertToDTO(updated);
                });
    }

    @Override
    public boolean deleteTask(Long id) {
        if (taskRepository.existsById(id)) {
            taskRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private TaskDTO convertToDTO(TaskPO taskPO) {
        return TaskDTO.builder()
                .id(taskPO.getId())
                .title(taskPO.getTitle())
                .description(taskPO.getDescription())
                .completed(taskPO.getCompleted() != null && taskPO.getCompleted() == 1)
                .build();
    }

    private TaskPO convertToPO(TaskDTO taskDTO) {
        TaskPO taskPO = new TaskPO();
        taskPO.setTitle(taskDTO.getTitle());
        taskPO.setDescription(taskDTO.getDescription());
        taskPO.setCompleted(taskDTO.getCompleted() != null && taskDTO.getCompleted() ? 1 : 0);
        return taskPO;
    }
}
