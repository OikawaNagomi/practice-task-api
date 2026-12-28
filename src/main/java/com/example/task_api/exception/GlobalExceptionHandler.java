package com.example.task_api.exception;

import com.example.task_api.dto.ErrorDetail;     // エラー1件分
import com.example.task_api.dto.ErrorResponse;   // エラー全体
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;       // @Valid違反の例外
import org.springframework.web.bind.annotation.ExceptionHandler;           // 担当する例外を決める
import org.springframework.web.bind.annotation.ResponseStatus;             // ステータスコードを決める
import org.springframework.web.bind.annotation.RestControllerAdvice;       // 例外の受付係にする

import java.util.List;

@RestControllerAdvice                            // どのControllerの例外も、ここで受け取る
public class GlobalExceptionHandler {

    // 入力チェックに違反したとき
    @ExceptionHandler(MethodArgumentNotValidException.class)   // この例外が起きたら動く
    @ResponseStatus(HttpStatus.BAD_REQUEST)                          // 400を返す
    public ErrorResponse handleValidation(MethodArgumentNotValidException ex) {
        List<ErrorDetail> errors = ex.getBindingResult().getFieldErrors().stream()   // 違反を1件ずつ流す
                .map(error -> new ErrorDetail(error.getField(), error.getDefaultMessage()))   // 項目名と文を詰める
                .toList();                                     // Listに戻す
        return new ErrorResponse("入力内容が不正です", errors);
    }

    // タスクが見つからないとき
    @ExceptionHandler(ResourceNotFoundException.class)         // この例外が起きたら動く
    @ResponseStatus(HttpStatus.NOT_FOUND)                          // 404を返す
    public ErrorResponse handleNotFound(ResourceNotFoundException ex) {
        return new ErrorResponse(ex.getMessage(), null);      // 文だけ返し、errorsは入れない
    }
}