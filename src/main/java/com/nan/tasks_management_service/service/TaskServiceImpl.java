package com.nan.tasks_management_service.service;


import com.nan.tasks_management_service.model.Tasks;
import com.nan.tasks_management_service.repository.TasksRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskServiceImpl implements  TaskService{

    @Autowired
    private TasksRepository tasksRepository;


    @Override
    public List<Tasks> findAll() {

        return tasksRepository.findAll();
    }

    @Override
    public Tasks findById(long theId) {

        Optional<Tasks> result = tasksRepository.findById(theId);

        Tasks theTask = null;

        if (result.isPresent()) {
            theTask = result.get();
        }
        else {
            // we didn't find the task
            throw new RuntimeException("Did not find task id - " + theId);
        }

        return theTask;
    }

    @Override
    public void save(Tasks theTask) {

        tasksRepository.save(theTask);

    }

    @Override
    public void deleteBy(long theId) {
        tasksRepository.deleteById(theId);

    }
}
