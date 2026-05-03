package com.sustar.repository;

import com.sustar.entity.TaskPO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<TaskPO, Long> {
    List<TaskPO> findByTitleContaining(String keyword);
}
