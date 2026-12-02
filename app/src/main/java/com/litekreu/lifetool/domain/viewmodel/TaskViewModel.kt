package com.litekreu.lifetool.domain.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.litekreu.lifetool.data.dto.tasks.TaskCreateDto
import com.litekreu.lifetool.data.repo.TaskRepository
import com.litekreu.lifetool.domain.state.TaskState
import com.litekreu.lifetool.navigation.Routes
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate
import javax.inject.Inject

@HiltViewModel
class TaskViewModel @Inject constructor(
    private val taskRepo: TaskRepository,
    savedStateHandle: SavedStateHandle
): ViewModel() {
    private val _route = savedStateHandle.toRoute<Routes.DayTasks>()
    private val _tasks = taskRepo.getTasksByDate(
        LocalDate.parse(_route.day)
    )
        .onStart {
            _state.update {
                it.copy(
                    isLoading = true,
                    error = null,
                    day = LocalDate.parse(_route.day)
                )
            }
        }
        .catch { ex ->
            _state.update {
                it.copy(
                    isLoading = false,
                    error = ex.message ?: "Failed to load tasks"
                )
            }

            emit(emptyList())
        }
        .onEach {
            _state.update {
                it.copy(isLoading = false, error = null)
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(), listOf())
    private val _state = MutableStateFlow(TaskState(
        day = LocalDate.parse(_route.day)
    ))

    val state = combine(_tasks, _state) { tasks, state ->
        state.copy(
            tasks = tasks
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(10000), TaskState(
        day = LocalDate.parse(_route.day)
    ))

    fun addTask(task: TaskCreateDto) {
        CoroutineScope(Dispatchers.IO).launch {
            taskRepo.insertTask(task)
        }
    }
    fun toggleCompletedState(id: Int) {
        CoroutineScope(Dispatchers.IO).launch {
            taskRepo.toggleCompletedState(id)
        }
    }
}