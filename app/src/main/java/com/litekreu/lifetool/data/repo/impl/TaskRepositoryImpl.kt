package com.litekreu.lifetool.data.repo.impl

import com.litekreu.lifetool.data.dao.TaskDao
import com.litekreu.lifetool.data.entities.TaskEntity
import com.litekreu.lifetool.data.repo.TaskRepository
import kotlinx.coroutines.flow.Flow

class TaskRepositoryImpl(private val taskDao: TaskDao): TaskRepository {
    override fun getAllTasks(): Flow<List<TaskEntity>> = taskDao.getAllTasks()
    override fun getTaskById(id: Int): Flow<TaskEntity?> = taskDao.getTaskById(id)
    override fun insertTask(title: String) {
        taskDao.insertTask(title)
    }
    override fun toggleCompletedState(id: Int) {
        taskDao.toggleCompletedState(id)
    }
}