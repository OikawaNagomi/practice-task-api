package com.example.task_api.exception;

import org.springframework.http.HttpStatus;                       // ステータスコードの一覧
import org.springframework.web.bind.annotation.ResponseStatus;    // @ResponseStatusを使う

@ResponseStatus(HttpStatus.NOT_FOUND)      // この例外が投げられたら404を返す
public class ResourceNotFoundException extends RuntimeException {   // 非チェック例外にする
    public ResourceNotFoundException(String message) {    // エラー文を受け取る
        super(message);                    // 親クラスに渡して保存する
    }
}
