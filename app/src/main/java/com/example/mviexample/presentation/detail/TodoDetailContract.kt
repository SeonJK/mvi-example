package com.example.mviexample.presentation.detail

import com.example.mviexample.data.TodoItem

sealed interface TodoDetailIntent {
    data class Load(val id: Long) : TodoDetailIntent
}

data class TodoDetailState(
    val isLoading: Boolean = false,
    val item: TodoItem? = null,
    val errorMessage: String? = null
)


