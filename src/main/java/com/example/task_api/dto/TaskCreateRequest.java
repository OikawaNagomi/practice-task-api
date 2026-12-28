package com.example.task_api.dto;

import com.example.task_api.entity.TaskStatus;   // 状態の型

public record TaskCreateRequest(
        String content,
        TaskStatus status
) {
}