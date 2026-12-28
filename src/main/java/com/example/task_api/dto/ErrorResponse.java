package com.example.task_api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;   // JSONに含める条件を決める

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)   // nullの項目はJSONに出さない
public record ErrorResponse(
        String message,                      // 全体のメッセージ
        List<ErrorDetail> errors             // エラー1件分を並べたもの
) {
}