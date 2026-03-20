package com.example.notify.controller;

import com.example.notify.dto.NotifyRequest;
import com.example.notify.entity.Task;
import com.example.notify.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class NotifyController {
    @Autowired
    private TaskService taskService;

    @PostMapping("/notify")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public Map<String, Long> notify(@Valid @RequestBody NotifyRequest request) {
        Task task = taskService.createTask(request.getTarget(), request.getPayload());
        Map<String, Long> response = new HashMap<>();
        response.put("taskId", task.getId());
        return response;
    }
}
