package com.example.mviexample.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mviexample.data.TodoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@HiltViewModel
class TodoListViewModel @Inject constructor(
    private val repository: TodoRepository
) : ViewModel() {

    private val _state = MutableStateFlow(TodoListState())
    val state: StateFlow<TodoListState> = _state.asStateFlow()

    private val intents = MutableSharedFlow<TodoListIntent>()

    private val _effects = MutableSharedFlow<TodoListEffect>()
    val effects = _effects.asSharedFlow()

    init {
        processIntents()
        // 최초 로딩
        sendIntent(TodoListIntent.LoadTodos)
    }

    fun sendIntent(intent: TodoListIntent) {
        viewModelScope.launch {
            intents.emit(intent)
        }
    }

    private fun processIntents() {
        viewModelScope.launch {
            intents.collect { intent ->
                when (intent) {
                    TodoListIntent.LoadTodos,
                    TodoListIntent.Refresh -> loadTodos()

                    is TodoListIntent.ClickTodo -> {
                        _effects.emit(TodoListEffect.NavigateToDetail(intent.id))
                    }
                }
            }
        }
    }

    private suspend fun loadTodos() {
        _state.update { it.copy(isLoading = true, errorMessage = null) }

        try {
            val todos = withContext(Dispatchers.IO) {
                repository.getTodos()
            }
            _state.update {
                it.copy(
                    isLoading = false,
                    items = todos,
                    errorMessage = null
                )
            }
        } catch (t: Throwable) {
            _state.update {
                it.copy(
                    isLoading = false,
                    errorMessage = t.message ?: "Unknown error"
                )
            }
        }
    }
}


