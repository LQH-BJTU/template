package com.sustar.controller;

import com.sustar.dto.TaskDTO;
import com.sustar.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    // 1. 声明对Service接口的依赖，使用final确保不变性
    private final TaskService taskService;

    // 2. 使用构造器注入（推荐方式）
    // Spring会自动寻找一个TaskService类型的Bean（即TaskServiceImpl实例）并传入
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // 3. 修改所有方法，将具体实现委托给taskService
    @GetMapping
    public List<TaskDTO> getAllTasks() {
        return taskService.getAllTasks();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskDTO> getTaskById(@PathVariable Long id) {
        // service返回Optional，controller负责转换为ResponseEntity
        return taskService.getTaskById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public List<TaskDTO> searchTasks(@RequestParam(name = "keyword", required = false, defaultValue = "") String keyword) {
        return taskService.searchTasks(keyword);
    }

    @PostMapping
    public ResponseEntity<TaskDTO> createTask(@RequestBody TaskDTO newTaskDto) {
        // 调用service创建任务
        TaskDTO createdTask = taskService.createTask(newTaskDto);
        // 返回201 Created状态码和创建的对象
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTask);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskDTO> updateTask(@PathVariable Long id, @RequestBody TaskDTO updatedTaskDto) {
        // service返回Optional，controller负责转换为ResponseEntity
        return taskService.updateTask(id, updatedTaskDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        // service返回boolean，controller根据结果返回不同状态码
        if (taskService.deleteTask(id)) {
            return ResponseEntity.noContent().build(); // 204 No Content
        } else {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
    }
}