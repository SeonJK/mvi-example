package com.example.mviexample.presentation.list

import androidx.lifecycle.ViewModel
import com.example.mviexample.data.TodoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.syntax.simple.intent
import org.orbitmvi.orbit.syntax.simple.postSideEffect
import org.orbitmvi.orbit.syntax.simple.reduce
import org.orbitmvi.orbit.viewmodel.container

@HiltViewModel
class TodoListViewModel @Inject constructor(
    private val repository: TodoRepository
) : ContainerHost<TodoListState, TodoListEffect>, ViewModel() {

    override val container = container<TodoListState, TodoListEffect>(
        initialState = TodoListState()
    )

    init {
        // 최초 로딩
        loadTodos()
    }

    fun handleIntent(intent: TodoListIntent) {
        when (intent) {
            TodoListIntent.LoadTodos,
            TodoListIntent.Refresh -> loadTodos()

            is TodoListIntent.ClickTodo -> onClickTodo(intent.id)
        }
    }

    private fun loadTodos() = intent {
        reduce { state.copy(isLoading = true, errorMessage = null) }

        try {
            val todos = withContext(Dispatchers.IO) {
                repository.getTodos()
            }
            reduce {
                state.copy(
                    isLoading = false,
                    items = todos,
                    errorMessage = null
                )
            }
        } catch (t: Throwable) {
            reduce {
                state.copy(
                    isLoading = false,
                    errorMessage = t.message ?: "Unknown error"
                )
            }
        }
    }

    private fun onClickTodo(id: Long) = intent {
        postSideEffect(TodoListEffect.NavigateToDetail(id))
    }
}
