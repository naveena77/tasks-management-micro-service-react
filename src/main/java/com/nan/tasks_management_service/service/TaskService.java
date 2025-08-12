package com.nan.tasks_management_service.service;

import com.nan.tasks_management_service.model.Tasks;

import java.util.List;

public interface TaskService {
    List<Tasks> findAll();

    Tasks findById(long theId);

    void save(Tasks theTask);

    void deleteBy(long theId);
}
