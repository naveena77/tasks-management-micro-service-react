package com.nan.tasks_management_service.repository;

import com.nan.tasks_management_service.model.Tasks;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TasksRepository extends JpaRepository<Tasks,Long> {
}
