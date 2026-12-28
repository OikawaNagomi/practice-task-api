package com.example.task_api.repository;

import com.example.task_api.dao.TaskDao;            // TaskDaoを使う
import com.example.task_api.entity.Task;            // Taskを使う
import lombok.RequiredArgsConstructor;              // コンストラクタを自動で作る
import org.springframework.stereotype.Repository;   // @Repositoryを使う

import java.util.List;
import java.util.Optional;                          // Optionalを使う

@Repository                      // DBのデータを扱うクラスだとSpringに伝える
@RequiredArgsConstructor         // finalの項目を受け取るコンストラクタを自動で作る
public class TaskRepository {
    private final TaskDao taskDao;            // TaskDaoを使えるようにする

    public List<Task> findAll() {             // タスクを全件返す
        return taskDao.findAllByOrderByIdAsc();   // idの小さい順に取り出してもらう
    }

    public Optional<Task> findById(Long id) {   // 見つからないかもしれない1件を返す
        return taskDao.findById(id);            // idで1件取り出してもらう
    }

    public Task save(Task task) {        // タスクを保存する
        return taskDao.save(task);       // Daoに頼み、idが付いたTaskを受け取る
    }

    public void deleteById(Long id) {    // idで1件削除する。返すものはない
        taskDao.deleteById(id);          // Daoに頼む
    }
}
