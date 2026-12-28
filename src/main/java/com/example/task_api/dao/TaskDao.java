package com.example.task_api.dao;

import com.example.task_api.entity.Task;                    // Taskを使う
import org.springframework.data.repository.CrudRepository;  // DB操作の基本機能を使う

import java.util.List;                                      // Listを使う

public interface TaskDao extends CrudRepository<Task, Long> {
    List<Task> findAllByOrderByIdAsc();   // idの小さい順（登録した順）に全件取り出す
}
