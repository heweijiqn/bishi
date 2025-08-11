package com.example.demo.controller;

import com.example.demo.model.Task;
import com.example.demo.service.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private Service service;

    @GetMapping("/list")
    public ResponseEntity<List<Task>> listTasks() {

        return ResponseEntity.ok(service.listTasks());
    }


    @PostMapping
    public ResponseEntity<?> addTask(@RequestBody Task task) {
        try {
            if (task.getTitle() == null || task.getTitle().trim().isEmpty()) {
                Map<String, String> error = new HashMap<>();
                error.put("error", "任务标题不能为空");
                return ResponseEntity.badRequest().body(error);
            }

            Task savedTask = service.addTask(task);
            return new ResponseEntity<>(savedTask, HttpStatus.CREATED);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "创建任务失败: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }
}
