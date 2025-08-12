package com.nan.tasks_management_service.servicecommunication;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.util.List;

@FeignClient(name="tasks-log-service")
public interface LogServiceClient {

    @RequestMapping(method = RequestMethod.GET, value = "tasks/log/service/popular", consumes = "application/json")
    List<Long> getPopularTask();
}
