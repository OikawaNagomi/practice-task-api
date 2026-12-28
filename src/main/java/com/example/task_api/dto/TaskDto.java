package com.example.task_api.dto;

import com.example.task_api.entity.Task;         // 詰め替える元
import com.example.task_api.entity.TaskStatus;   // 状態の型

import java.time.LocalDateTime;                  // 日時の型

public record TaskDto(
        Long id,                   // タスクID
        String content,            // 内容
        TaskStatus status,         // 状態
        LocalDateTime createdAt,   // 作成日時
        LocalDateTime updatedAt    // 更新日時
) {
    public static TaskDto from(Task task) {      // TaskをTaskDtoに詰め替える
        return new TaskDto(
                task.id(),         // Taskのidを入れる
                task.content(),    // Taskの内容を入れる
                task.status(),     // Taskの状態を入れる
                task.createdAt(),  // Taskの作成日時を入れる
                task.updatedAt()   // Taskの更新日時を入れる
        );
    }
}
