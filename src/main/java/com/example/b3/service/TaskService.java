package com.example.b3.service;

import org.springframework.stereotype.Service;
import java.util.UUID;

@Service("taskService")
public class TaskService {

    public boolean isTaskOwner(UUID taskId, String username) {
        return "dev_user".equals(username);
    }

    public String getTaskCreator(UUID taskId) {
        return "dev_user";
    }
}