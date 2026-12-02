package com.litekreu.lifetool.domain.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.litekreu.lifetool.data.repo.TaskRepository
import com.litekreu.lifetool.domain.state.WeekState
import com.litekreu.lifetool.helpers.date.getCurrentWeekDays
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class WeekViewModel @Inject constructor(
    taskRepo: TaskRepository
): ViewModel() {
    private val _days = getCurrentWeekDays()
    private val _weekDays = taskRepo.getDailyTaskStats(
        _days.map { it.toString() }
    )
        .onStart {
            _state.update {
                it.copy(
                    isLoading = true,
                    error = null,

                )
            }
        }
        .catch { ex ->
            _state.update {
                it.copy(
                    isLoading = false,
                    error = ex.message ?: "Failed to load daily stats"
                )
            }

            emit(emptyList())
        }
        .onEach {
            _state.update {
                it.copy(isLoading = false, error = null)
            }
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5_000),
            emptyList()
        )
    private val _state = MutableStateFlow(WeekState())

    val state = combine(_state, _weekDays) { state, weekDays ->
        state.copy(
            days = weekDays
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(), WeekState())
}