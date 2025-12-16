package com.example.mviexample.presentation.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.mviexample.data.TodoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.syntax.simple.intent
import org.orbitmvi.orbit.syntax.simple.reduce
import org.orbitmvi.orbit.viewmodel.container

@HiltViewModel
class TodoDetailViewModel @Inject constructor(
    private val repository: TodoRepository,
    savedStateHandle: SavedStateHandle
) : ContainerHost<TodoDetailState, Nothing>, ViewModel() {

    override val container = container<TodoDetailState, Nothing>(
        initialState = TodoDetailState()
    )

    private val todoId: Long = savedStateHandle["id"] ?: -1L

    init {
        if (todoId != -1L) {
            load(todoId)
        }
    }

    fun handleIntent(intent: TodoDetailIntent) {
        when (intent) {
            is TodoDetailIntent.Load -> load(intent.id)
        }
    }

    private fun load(id: Long) = intent {
        reduce { state.copy(isLoading = true, errorMessage = null) }

        try {
            val item = withContext(Dispatchers.IO) {
                repository.getTodoDetail(id)
            }
            reduce {
                state.copy(
                    isLoading = false,
                    item = item,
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
}
