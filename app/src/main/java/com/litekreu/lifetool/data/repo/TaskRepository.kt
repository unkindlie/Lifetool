package com.litekreu.lifetool.data.repo

import com.litekreu.lifetool.data.dto.tasks.TaskCreateDto
import com.litekreu.lifetool.data.dto.tasks.TaskDailyStatsDto
import com.litekreu.lifetool.data.entities.TaskEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDate

interface TaskRepository {
    fun getAllTasks(): Flow<List<TaskEntity>>

    fun getTasksByDate(date: LocalDate): Flow<List<TaskEntity>>

    fun getTaskById(id: Int): Flow<TaskEntity?>

    fun getDailyTaskStats(dates: List<String>): Flow<List<TaskDailyStatsDto>>

    fun insertTask(task: TaskCreateDto)

    fun toggleCompletedState(id: Int)
}