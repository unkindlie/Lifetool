package com.litekreu.lifetool.data.dto.tasks

import androidx.room.ColumnInfo
import kotlinx.datetime.LocalDate

data class TaskDailyStatsDto(
    val day: LocalDate,

    @ColumnInfo(name = "all_count")
    val allCount: Int = 0,

    @ColumnInfo(name = "completed_count")
    val completedCount: Int = 0
)
