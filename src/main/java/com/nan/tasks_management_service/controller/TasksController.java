package com.nan.tasks_management_service.controller;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.nan.tasks_management_service.model.Tasks;
import com.nan.tasks_management_service.service.TaskService;
import com.nan.tasks_management_service.servicecommunication.LogServiceClient;
import com.nan.tasks_management_service.servicecommunication.UsersServiceClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("api/tasks/management/service")
public class TasksController {

    @Autowired
    private TaskService taskService;

    @Autowired
    private LogServiceClient logServiceClient;

    @Autowired
    private UsersServiceClient usersServiceClient;

    @Autowired
    private DiscoveryClient discoveryClient;

    @Autowired
    private Environment env;

    @Value("${spring.application.name}")
    private String serviceId;

    @GetMapping("/port")
    public String getPort(){
        return  "Service port number:" + env.getProperty("local.server.port");
    }

    @GetMapping("/instances")
    public ResponseEntity<?> getInstances(){
        return new ResponseEntity<>(discoveryClient.getInstances(serviceId), HttpStatus.OK);
    }

    @GetMapping("/services")
    public ResponseEntity<?> getServices(){
        return new ResponseEntity<>(discoveryClient.getServices(), HttpStatus.OK);
    }

    @GetMapping("/popular/tasks")
    public ResponseEntity<?> popularTasks(){
        List<Long> popularIdList = logServiceClient.getPopularTask();
        return new ResponseEntity<>(popularIdList,HttpStatus.OK);
    }

    @PostMapping("/users")
    public ResponseEntity<?> getUsers(){
        List<Long> list = Arrays.asList(1l,2l,3l);
        List<String>  users = usersServiceClient.getUsers(list);
        return new ResponseEntity<>(users,HttpStatus.OK);
    }

    @GetMapping("/task")
    public List<Tasks> findAll(){
        return taskService.findAll();
    }

    @GetMapping("/task/{taskId}")
    public ResponseEntity<?> getTask(@PathVariable int taskId){
        Tasks theTask = taskService.findById(taskId);
        if(theTask == null) {
            throw new RuntimeException("Task id not found-" + taskId);
        }
        return new ResponseEntity<>(theTask, HttpStatus.OK);
    }

    @PostMapping(value = "/addTask")
    public ResponseEntity<?> addTask(@RequestBody Tasks taskObj){
        taskService.save(taskObj);
        return new ResponseEntity<>(taskObj, HttpStatus.CREATED);
    }

    @PutMapping(value = "/updateTask")
    public ResponseEntity<?> updateTasks(@RequestBody Tasks task){
        taskService.save(task);
        return new ResponseEntity<>(task, HttpStatus.OK);
    }

    @DeleteMapping("/task/{taskId}")
    public ResponseEntity<?> deleteTask(@PathVariable int taskId){
        Tasks theTask = taskService.findById(taskId);
        if(theTask == null) {
            throw new RuntimeException("Task id not found-" + taskId);
        }
        taskService.deleteBy(taskId);
        return new ResponseEntity<>(theTask, HttpStatus.OK);
    }
}
