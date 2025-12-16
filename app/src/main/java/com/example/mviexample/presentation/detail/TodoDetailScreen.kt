package com.example.mviexample.presentation.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun TodoDetailRoute(
    onBack: () -> Unit,
    viewModel: TodoDetailViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    TodoDetailScreen(
        state = state,
        onBack = onBack
    )
}

@Composable
fun TodoDetailScreen(
    state: TodoDetailState,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        when {
            state.isLoading -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator()
                }
            }

            state.errorMessage != null -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = state.errorMessage)
                    Button(
                        modifier = Modifier.padding(top = 16.dp),
                        onClick = onBack
                    ) {
                        Text(text = "뒤로가기")
                    }
                }
            }

            else -> {
                val item = state.item
                if (item == null) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = "상세 정보를 찾을 수 없습니다.")
                        Button(
                            modifier = Modifier.padding(top = 16.dp),
                            onClick = onBack
                        ) {
                            Text(text = "뒤로가기")
                        }
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.headlineMedium
                        )
                        Text(
                            text = "ID: ${item.id}",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text(
                            text = item.description,
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Button(
                            modifier = Modifier.padding(top = 16.dp),
                            onClick = onBack
                        ) {
                            Text(text = "뒤로가기")
                        }
                    }
                }
            }
        }
    }
}


