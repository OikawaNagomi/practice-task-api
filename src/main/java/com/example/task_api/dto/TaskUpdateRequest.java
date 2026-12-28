package com.example.task_api.dto;

import com.example.task_api.entity.TaskStatus;   // 状態の型
import jakarta.validation.constraints.NotBlank;  // 空文字や空白だけを禁止する
import jakarta.validation.constraints.NotNull;   // nullを禁止する
import jakarta.validation.constraints.Size;      // 文字数を制限する

public record TaskUpdateRequest(
        @NotBlank(message = "内容を入力してください。")                  // 必須（文字用）
        @Size(max = 50, message = "内容は50文字以内で入力してください。")  // 50文字まで
        String content,

        @NotNull(message = "ステータスを入力してください。")              // 必須（文字以外用）
        TaskStatus status
) {
}