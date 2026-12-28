package com.example.task_api.dto;

import jakarta.validation.constraints.NotBlank;  // 空文字や空白だけを禁止する
import jakarta.validation.constraints.NotNull;   // nullを禁止する
import jakarta.validation.constraints.Pattern;   // 決まった形の文字だけを許す
import jakarta.validation.constraints.Size;      // 文字数を制限する

public record TaskUpdateRequest(
        @NotBlank(message = "内容を入力してください。")                  // 必須（文字用）
        @Size(max = 50, message = "内容は50文字以内で入力してください。")  // 50文字まで
        String content,

        @NotNull(message = "ステータスを入力してください。")              // 必須（文字以外用）
        @Pattern(regexp = "TODO|IN_PROGRESS|DONE",                      // 3つのどれか
                message = "ステータスはTODO、IN_PROGRESS、DONEのいずれかを入力してください。")
        String status
) {
}