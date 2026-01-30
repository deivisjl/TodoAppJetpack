package com.deivisjl.todoapp.addtasks.ui

import com.deivisjl.todoapp.addtasks.ui.model.TaskModel

sealed interface TaskUiState {
    object Loading: TaskUiState
    data class Error(val throwable: Throwable)
    data class Success(val tasks:List<TaskModel>) : TaskUiState
}