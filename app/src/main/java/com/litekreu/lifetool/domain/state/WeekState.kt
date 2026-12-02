package com.litekreu.lifetool.domain.state

import com.litekreu.lifetool.data.dto.tasks.TaskDailyStatsDto

data class WeekState(
    val days: List<TaskDailyStatsDto> = listOf(),
    val isLoading: Boolean = true,
    val error: String? = null
)
