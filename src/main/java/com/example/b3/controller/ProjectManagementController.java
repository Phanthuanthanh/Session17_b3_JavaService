package com.example.b3.controller;

import com.example.b3.jwt.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ProjectManagementController {

    private final JwtTokenProvider tokenProvider;

    @PostMapping("/auth/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> loginRequest) {
        String username = loginRequest.get("username");
        String password = loginRequest.get("password");

        if (("po_user".equals(username) || "sm_user".equals(username) || "dev_user".equals(username)) && "123".equals(password)) {
            String token = tokenProvider.generateToken(username);
            return ResponseEntity.ok(Map.of("accessToken", token));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Sai thông tin!");
    }

    @PostMapping("/projects")
    @PreAuthorize("hasRole('PO')")
    public String createProject() {
        return "Dự án mới đã được tạo bởi Product Owner.";
    }

    @PutMapping("/sprints/{id}")
    @PreAuthorize("hasRole('SM')")
    public String manageSprint(@PathVariable UUID id) {
        return "Sprint " + id + " đã được quản lý bởi Scrum Master.";
    }

    @PutMapping("/tasks/{taskId}/status")
    @PreAuthorize("hasAnyRole('DEV', 'QA') and @taskService.isTaskOwner(#taskId, authentication.name)")
    public String updateTaskStatus(@PathVariable UUID taskId) {
        return "Trạng thái tác vụ " + taskId + " đã được cập nhật.";
    }

    @DeleteMapping("/tasks/{taskId}")
    @PreAuthorize("hasRole('PO') or @taskService.getTaskCreator(#taskId) == authentication.name")
    public String deleteTask(@PathVariable UUID taskId) {
        return "Tác vụ " + taskId + " đã được xóa.";
    }
}