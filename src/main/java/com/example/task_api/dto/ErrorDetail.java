package com.example.task_api.dto;

public record ErrorDetail(
        String field,     // どの項目のエラーか
        String message    // その項目のメッセージ
) {
}