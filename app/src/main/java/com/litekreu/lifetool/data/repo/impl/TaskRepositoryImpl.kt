package com.litekreu.lifetool.data.repo.impl

import com.litekreu.lifetool.data.dao.TaskDao
import com.litekreu.lifetool.data.dto.tasks.TaskCreateDto
import com.litekreu.lifetool.data.dto.tasks.TaskDailyStatsDto
import com.litekreu.lifetool.data.entities.TaskEntity
import com.litekreu.lifetool.data.repo.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.datetime.LocalDate

class TaskRepositoryImpl(private val taskDao: TaskDao): TaskRepository {
    override fun getAllTasks(): Flow<List<TaskEntity>> = taskDao.getAllTasks()

    override fun getTasksByDate(date: LocalDate): Flow<List<TaskEntity>> =
        taskDao.getTasksByDate(date)

    override fun getTaskById(id: Int): Flow<TaskEntity?> = taskDao.getTaskById(id)

    override fun getDailyTaskStats(dates: List<String>): Flow<List<TaskDailyStatsDto>> =
        taskDao.getDailyTaskStats(dates)

    override fun insertTask(task: TaskCreateDto) {
        taskDao.insertTask(
            title = task.title,
            createdAt = task.createdAt
        )
    }

    override fun toggleCompletedState(id: Int) {
        taskDao.toggleCompletedState(id)
    }
}