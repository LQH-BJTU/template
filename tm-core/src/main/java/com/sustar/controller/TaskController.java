package com.sustar.controller;

import com.sustar.dto.TaskDTO;
import com.sustar.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 任务控制器
 * 提供任务管理的 REST API 接口
 */
@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    /**
     * 任务服务接口依赖
     */
    private final TaskService taskService;

    /**
     * 构造器注入任务服务
     * @param taskService 任务服务实例
     */
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    /**
     * 获取所有任务列表
     * @return 任务列表
     */
    @GetMapping
    public List<TaskDTO> getAllTasks() {
        return taskService.getAllTasks();
    }

    /**
     * 根据ID获取任务
     * @param id 任务ID
     * @return 任务信息（404如果不存在）
     */
    @GetMapping("/{id}")
    public ResponseEntity<TaskDTO> getTaskById(@PathVariable Long id) {
        return taskService.getTaskById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * 根据关键词搜索任务
     * @param keyword 搜索关键词（可选，默认为空）
     * @return 匹配的任务列表
     */
    @GetMapping("/search")
    public List<TaskDTO> searchTasks(@RequestParam(name = "keyword", required = false, defaultValue = "") String keyword) {
        return taskService.searchTasks(keyword);
    }

    /**
     * 创建新任务
     * @param newTaskDto 新任务信息
     * @return 创建后的任务信息（201状态码）
     */
    @PostMapping
    public ResponseEntity<TaskDTO> createTask(@RequestBody TaskDTO newTaskDto) {
        TaskDTO createdTask = taskService.createTask(newTaskDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTask);
    }

    /**
     * 更新任务（RESTful 风格）
     * @param updatedTaskDto 更新后的任务信息（必须包含任务ID）
     * @return 更新后的任务信息（404如果不存在）
     */
    @PutMapping
    public ResponseEntity<TaskDTO> updateTask(@RequestBody TaskDTO updatedTaskDto) {
        // 验证ID是否存在
        if (updatedTaskDto.getId() == null) {
            return ResponseEntity.badRequest().build();
        }
        return taskService.updateTask(updatedTaskDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * 删除任务（RESTful 风格）
     * @param body 包含任务ID的请求体
     * @return 204（成功）或404（不存在）
     */
    @DeleteMapping
    public ResponseEntity<Void> deleteTask(@RequestBody Map<String, Long> body) {
        Long id = body.get("id");
        if (id == null) {
            return ResponseEntity.badRequest().build();
        }
        if (taskService.deleteTask(id)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
