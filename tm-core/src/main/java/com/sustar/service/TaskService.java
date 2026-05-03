package com.sustar.service;

import com.sustar.dto.TaskDTO;

import java.util.List;
import java.util.Optional;


/**
 * Task Service Interface
 * Defines core operations for task management, acts as bridge between Controller and Data Access layers.
 */
public interface TaskService {

    /**
     * Get all tasks
     * @return task list
     */
    List<TaskDTO> getAllTasks();

    /**
     * Find task by ID
     * @param id task ID
     * @return Optional containing task, empty if not found
     */
    Optional<TaskDTO> getTaskById(Long id);

    /**
     * Create a new task
     * @param taskDTO task object to create (without ID)
     * @return created task object with new ID
     */
    TaskDTO createTask(TaskDTO taskDTO);

    /**
     * Update an existing task
     * @param id task ID to update
     * @param taskDTODetails task object containing update info
     * @return Optional containing updated task, empty if not found
     */
    Optional<TaskDTO> updateTask(Long id, TaskDTO taskDTODetails);

    /**
     * Delete task by ID
     * @param id task ID
     * @return true if deleted successfully, false otherwise
     */
    boolean deleteTask(Long id);

    /**
     * Search tasks by keyword
     * @param keyword search keyword
     * @return matching task list
     */
    List<TaskDTO> searchTasks(String keyword);
}
