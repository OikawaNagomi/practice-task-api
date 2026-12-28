package com.example.task_api.service;

import com.example.task_api.dto.TaskDto;
import com.example.task_api.repository.TaskRepository;
import lombok.RequiredArgsConstructor;                            // コンストラクタを自動で作る
import org.springframework.stereotype.Service;                    // @Serviceを使う
import org.springframework.transaction.annotation.Transactional;  // @Transactionalを使う

import java.util.List;

@Service                          // 機能を実現するクラスだとSpringに伝える
@RequiredArgsConstructor          // finalの項目を受け取るコンストラクタを自動で作る
public class TaskService {
    private final TaskRepository taskRepository;   // TaskRepositoryを使えるようにする

    @Transactional(readOnly = true)                // 読み取りだけの処理
    public List<TaskDto> getTasks() {
        return taskRepository.findAll().stream()   // 全件取り出し、1件ずつ流す
                .map(TaskDto::from)                // TaskをTaskDtoに詰め替える
                .toList();                         // Listに戻す
    }
}
