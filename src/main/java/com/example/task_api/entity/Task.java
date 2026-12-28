package com.example.task_api.entity;

import org.springframework.data.annotation.Id;                   // @Idを使う
import org.springframework.data.relational.core.mapping.Table;   // @Tableを使う

import java.time.LocalDateTime;                                  // 日時の型を使う

@Table("tasks")                  // tasksテーブルと結びつける
public record Task(
        @Id
        Long id,                 // タスクID（主キー）
        String content,          // タスクの内容
        TaskStatus status,       // タスクの状態（3種類だけ）
        LocalDateTime createdAt, // 作成日時
        LocalDateTime updatedAt  // 更新日時
) {
    public static Task create(String content, TaskStatus status) {
        LocalDateTime now = LocalDateTime.now();              // 今の日時を取る
        return new Task(null, content, status, now, now);     // idは空、日時は両方とも今
    }
}