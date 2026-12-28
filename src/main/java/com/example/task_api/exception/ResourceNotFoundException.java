package com.example.task_api.exception;

public class ResourceNotFoundException extends RuntimeException {   // 非チェック例外にする
    public ResourceNotFoundException(String message) {    // エラー文を受け取る
        super(message);                    // 親クラスに渡して保存する
    }
}
