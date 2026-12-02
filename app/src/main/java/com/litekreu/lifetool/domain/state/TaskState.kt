package com.litekreu.lifetool.domain.state

import com.litekreu.lifetool.data.entities.TaskEntity
import kotlinx.datetime.LocalDate

data class TaskState(
    val tasks: List<TaskEntity> = listOf(),
    val day: LocalDate,
    val isLoading: Boolean = true,
    val error: String? = null
)
