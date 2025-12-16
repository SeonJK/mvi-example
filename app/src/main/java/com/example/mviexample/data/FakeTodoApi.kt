package com.example.mviexample.data

import kotlinx.coroutines.delay

interface FakeTodoApi {
    suspend fun getTodos(): List<TodoItem>
    suspend fun getTodoDetail(id: Long): TodoItem
}

class FakeTodoApiImpl : FakeTodoApi {

    private val items = (1L..20L).map { id ->
        TodoItem(
            id = id,
            title = "Todo #$id",
            description = "This is the detail for todo item #$id."
        )
    }

    override suspend fun getTodos(): List<TodoItem> {
        delay(800L)
        return items
    }

    override suspend fun getTodoDetail(id: Long): TodoItem {
        delay(500L)
        return items.first { it.id == id }
    }
}


