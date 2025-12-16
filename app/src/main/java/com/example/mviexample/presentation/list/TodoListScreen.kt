package com.example.mviexample.presentation.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.mviexample.data.TodoItem

@Composable
fun TodoListRoute(
    onNavigateToDetail: (Long) -> Unit,
    viewModel: TodoListViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.effects.collect { effect ->
            when (effect) {
                is TodoListEffect.NavigateToDetail -> onNavigateToDetail(effect.id)
            }
        }
    }

    TodoListScreen(
        state = state,
        onRefresh = { viewModel.sendIntent(TodoListIntent.Refresh) },
        onClickItem = { id ->
            viewModel.sendIntent(TodoListIntent.ClickTodo(id))
        }
    )
}

@Composable
fun TodoListScreen(
    state: TodoListState,
    onRefresh: () -> Unit,
    onClickItem: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        when {
            state.isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            state.errorMessage != null -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = state.errorMessage)
                    Button(onClick = onRefresh) {
                        Text(text = "다시 시도")
                    }
                }
            }

            else -> {
                if (state.items.isEmpty()) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = "표시할 Todo가 없습니다.")
                        Button(
                            modifier = Modifier.padding(top = 16.dp),
                            onClick = onRefresh
                        ) {
                            Text(text = "불러오기")
                        }
                    }
                } else {
                    TodoList(
                        items = state.items,
                        onClickItem = onClickItem
                    )
                }
            }
        }
    }
}

@Composable
private fun TodoList(
    items: List<TodoItem>,
    onClickItem: (Long) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(items) { item ->
            TodoListItem(
                item = item,
                onClick = { onClickItem(item.id) }
            )
        }
    }
}

@Composable
private fun TodoListItem(
    item: TodoItem,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp)
    ) {
        Text(
            text = item.title,
            style = MaterialTheme.typography.titleMedium
        )
        Text(
            text = item.description,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}


