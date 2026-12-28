package com.example.task_api.repository;

import com.example.task_api.dao.TaskDao;            // TaskDaoを使う
import com.example.task_api.entity.Task;            // Taskを使う
import lombok.RequiredArgsConstructor;              // コンストラクタを自動で作る
import org.springframework.stereotype.Repository;   // @Repositoryを使う

import java.util.List;

@Repository                      // DBのデータを扱うクラスだとSpringに伝える
@RequiredArgsConstructor         // finalの項目を受け取るコンストラクタを自動で作る
public class TaskRepository {
    private final TaskDao taskDao;            // TaskDaoを使えるようにする

    public List<Task> findAll() {             // タスクを全件返す
        return taskDao.findAllByOrderByIdAsc();   // idの小さい順に取り出してもらう
    }
}
