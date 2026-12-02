package com.litekreu.lifetool.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface Routes {
    @Serializable
    data object Days

    // TODO: creating NavType for LocalDate
    @Serializable
    data class DayTasks(
        val day: String
    ): Routes

    @Serializable
    data class DayDetailed(
        val taskId: Int
    ): Routes

    @Serializable
    data object Saved
}