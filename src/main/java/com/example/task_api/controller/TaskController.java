package com.example.task_api.controller;

import com.example.task_api.dto.TaskCreateRequest;
import com.example.task_api.dto.TaskDto;
import com.example.task_api.dto.TaskUpdateRequest;
import com.example.task_api.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping                                     // POST /api/tasks で動く
    @ResponseStatus(HttpStatus.CREATED)              // 成功したら201を返す
    public TaskDto create(@RequestBody @Valid TaskCreateRequest request) {   // 送られてきたJSONを受け取る
        return taskService.create(request);          // Serviceに頼み、結果を返す
    }

    @PutMapping("/{id}")                             // PUT /api/tasks/3 などで動く
    public TaskDto update(
            @PathVariable Long id,                   // URLの中のidを受け取る
            @RequestBody @Valid TaskUpdateRequest request) {   // 送られてきたJSONを受け取る
        return taskService.update(id, request);      // Serviceに頼み、結果を返す
    }

    @DeleteMapping("/{id}")                          // DELETE /api/tasks/3 などで動く
    @ResponseStatus(HttpStatus.NO_CONTENT)           // 成功したら204を返す
    public void delete(@PathVariable Long id) {      // 返すものがないのでvoid
        taskService.delete(id);                      // Serviceに頼む
    }
}
