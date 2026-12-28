package com.example.task_api.service;

import com.example.task_api.dto.TaskCreateRequest;
import com.example.task_api.dto.TaskDto;
import com.example.task_api.dto.TaskUpdateRequest;
import com.example.task_api.entity.Task;
import com.example.task_api.entity.TaskStatus;
import com.example.task_api.exception.ResourceNotFoundException;  // 404用の例外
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

    @Transactional(readOnly = true)
    public TaskDto findById(Long id) {
        return taskRepository.findById(id)         // 1件入りの箱か、空の箱を受け取る
                .map(TaskDto::from)                // 中身があれば、TaskDtoに詰め替える
                .orElseThrow(() -> new ResourceNotFoundException("指定されたタスクが見つかりません"));  // 空なら例外を投げる
    }

    @Transactional                                   // 書き込みもする処理
    public TaskDto create(TaskCreateRequest request) {
        Task task = Task.create(request.content(), TaskStatus.valueOf(request.status()));   // 文字をTaskStatusに変えて渡す
        Task savedTask = taskRepository.save(task);                     // 保存し、idが付いたTaskを受け取る
        return TaskDto.from(savedTask);                                 // 返す形に詰め替える
    }

    @Transactional
    public TaskDto update(Long id, TaskUpdateRequest request) {
        Task existingTask = taskRepository.findById(id)     // idで今のタスクを探す
                .orElseThrow(() -> new ResourceNotFoundException("指定されたタスクが見つかりません"));  // なければ404
        Task updatedTask = existingTask.update(request.content(), TaskStatus.valueOf(request.status()));  // 文字をTaskStatusに変えて渡す
        Task savedTask = taskRepository.save(updatedTask);   // 保存する
        return TaskDto.from(savedTask);                  // 返す形に詰め替える
    }

    @Transactional
    public void delete(Long id) {
        taskRepository.findById(id)                  // まず、idでタスクを探す
                .orElseThrow(() -> new ResourceNotFoundException("指定されたタスクが見つかりません"));  // なければ404
        taskRepository.deleteById(id);               // あれば削除する
    }
}
