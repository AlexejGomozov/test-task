package com.example.testtask;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CorrectionTaskRepository extends JpaRepository<CorrectionTask, UUID> {
    List<CorrectionTask> findTop10ByStatusOrderByCreatedAt(TaskStatus status);
}