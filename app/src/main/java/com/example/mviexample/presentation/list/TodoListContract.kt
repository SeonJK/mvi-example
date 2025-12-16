package com.example.mviexample.presentation.list

import com.example.mviexample.data.TodoItem

sealed interface TodoListIntent {
    data object LoadTodos : TodoListIntent
    data object Refresh : TodoListIntent
    data class ClickTodo(val id: Long) : TodoListIntent
}

data class TodoListState(
    val isLoading: Boolean = false,
    val items: List<TodoItem> = emptyList(),
    val errorMessage: String? = null
)

sealed interface TodoListEffect {
    data class NavigateToDetail(val id: Long) : TodoListEffect
}


