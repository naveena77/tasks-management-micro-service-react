package com.nan.tasks_management_service.servicecommunication;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.util.List;

@FeignClient(name="tasks-users-service")
public interface UsersServiceClient {

    @RequestMapping(method = RequestMethod.POST,value = "/tasks/user/service/names",consumes = "application/json")
    List<String>  getUsers(@RequestBody List<Long> userIdList);
}
