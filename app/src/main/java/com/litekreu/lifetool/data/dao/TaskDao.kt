package com.litekreu.lifetool.data.dao

import androidx.room.Dao
import androidx.room.Query
import com.litekreu.lifetool.data.entities.TaskEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDate

@Dao
interface TaskDao {
    @Query("SELECT * FROM tasks")
    fun getAllTasks(): Flow<List<TaskEntity>>

    @Query("SELECT * from tasks WHERE created_at = :createdAt")
    fun getTasksByDate(createdAt: LocalDate): Flow<List<TaskEntity>>

    @Query("SELECT * FROM tasks WHERE id = :id")
    fun getTaskById(id: Int): Flow<TaskEntity?>

    @Query("INSERT INTO tasks(title, created_at) VALUES (:title, :createdAt)")
    fun insertTask(title: String, createdAt: LocalDate)

    @Query("UPDATE tasks " +
            "SET is_completed = CASE WHEN is_completed = 1 THEN 0 ELSE 1 END " +
            "WHERE id = :id")
    fun toggleCompletedState(id: Int)
}