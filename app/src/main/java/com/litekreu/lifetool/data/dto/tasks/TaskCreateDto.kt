package com.litekreu.lifetool.data.dto.tasks

import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.todayIn
import kotlin.time.Clock

data class TaskCreateDto(
    val title: String,
    val createdAt: LocalDate = Clock.System.todayIn(TimeZone.currentSystemDefault())
)
