package com.litekreu.lifetool.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.plus
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.litekreu.lifetool.R
import com.litekreu.lifetool.data.dto.tasks.TaskDailyStatsDto
import com.litekreu.lifetool.domain.viewmodel.WeekViewModel
import com.litekreu.lifetool.helpers.date.getCurrentWeekDays
import com.litekreu.lifetool.navigation.Routes
import com.litekreu.lifetool.ui.components.common.AppTopBar
import com.litekreu.lifetool.ui.components.days.DayItem

@Composable
fun WeekDaysScreen(
    modifier: Modifier = Modifier,
    navController: NavController,
    weekViewModel: WeekViewModel = hiltViewModel()
) {
    val weekDays = remember { getCurrentWeekDays() }
    val state by weekViewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            AppTopBar(title = stringResource(R.string.days_title))
        },
        modifier = modifier.padding(horizontal = 18.dp)
    ) { padding ->
        Surface(
            color = MaterialTheme.colorScheme.surfaceContainer,
            modifier = Modifier.fillMaxSize(),
        ) {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.padding(
                    padding.plus(other = PaddingValues(top = 12.dp))
                )
            ) {
                items(weekDays) { weekDay ->
                    val dayStats = state.days.find { it.day == weekDay } ?: TaskDailyStatsDto(
                        day = weekDay
                    )

                    Column {
                        DayItem(
                            dayStats = dayStats,
                            onClick = { navController.navigate(Routes.DayTasks(weekDay.toString())) },
                            isLoading = state.isLoading
                        )
                    }
                }
            }
        }
    }
}