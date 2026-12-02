package com.litekreu.lifetool.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.plus
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.litekreu.lifetool.data.dto.tasks.TaskCreateDto
import com.litekreu.lifetool.domain.viewmodel.TaskViewModel
import com.litekreu.lifetool.navigation.Routes
import com.litekreu.lifetool.ui.common.LoadingWrapper
import com.litekreu.lifetool.ui.components.common.AppTopBar
import com.litekreu.lifetool.ui.components.days.CurrentDayInfo
import com.litekreu.lifetool.ui.components.days.TaskCreationSheet
import com.litekreu.lifetool.ui.components.tasks.TaskItem

@Composable
fun DayTasksScreen(
    modifier: Modifier = Modifier,
    navController: NavController,
    taskViewModel: TaskViewModel = hiltViewModel<TaskViewModel>(),
) {
    val state by taskViewModel.state.collectAsStateWithLifecycle()
    var showSheet by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            AppTopBar(
                title = "Day tasks",
                onBack = { navController.popBackStack() }
            )
        },
        floatingActionButton = {
            if (!state.isLoading) {
                FloatingActionButton(onClick = {
                    showSheet = true
                }) {
                    Icon(imageVector = Icons.Default.Add, contentDescription = "Add")
                }
            }
        },
        modifier = modifier.padding(horizontal = 18.dp)
    ) { padding ->
        if (showSheet) {
            TaskCreationSheet(
                onCreate = { title ->
                    taskViewModel.addTask(
                        TaskCreateDto(
                            title = title,
                            createdAt = state.day
                        )
                    )
                },
                onDismiss = { showSheet = false }
            )
        }

        Surface(
            color = MaterialTheme.colorScheme.surfaceContainer,
            modifier = Modifier.fillMaxSize(),
        ) {
            LoadingWrapper(
                isLoading = state.isLoading,
                error = state.error
            ) {
                // TODO: fix the proper centering with heights
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.padding(
                        padding.plus(other = PaddingValues(top = 12.dp))
                    )
                ) {
                    item {
                        CurrentDayInfo(date = state.day)
                    }
                    if (state.tasks.isEmpty()) {
                        item {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.fillMaxSize()
                            ) {
                                Text(
                                    text = "No available tasks",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    } else items(state.tasks) { task ->
                        TaskItem(
                            task = task,
                            onClick = { navController.navigate(Routes.DayDetailed(task.id)) },
                            onToggle = { taskViewModel.toggleCompletedState(task.id) }
                        )
                    }
                }
            }
        }
    }
}