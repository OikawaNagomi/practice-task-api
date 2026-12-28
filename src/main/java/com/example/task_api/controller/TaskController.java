package com.example.task_api.controller;

import com.example.task_api.dto.TaskDto;
import com.example.task_api.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController                   // リクエストを受け取り、結果をJSONで返すクラス
@RequestMapping("/api/tasks")     // このクラスが担当するURL
@RequiredArgsConstructor          // finalの項目を受け取るコンストラクタを自動で作る
public class TaskController {
    private final TaskService taskService;   // TaskServiceを使えるようにする

    @GetMapping                              // GETで呼ばれたら動く
    public List<TaskDto> getTasks() {
        return taskService.getTasks();       // Serviceに頼み、結果を返す
    }

    @GetMapping("/{id}")                     // GET /api/tasks/1 などで動く
    public TaskDto findById(@PathVariable Long id) {   // URLの中のidを受け取る
        return taskService.findById(id);     // Serviceに頼み、結果を返す
    }
}
