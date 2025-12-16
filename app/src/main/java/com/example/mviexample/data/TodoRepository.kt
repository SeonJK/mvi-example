package com.example.mviexample.data

import javax.inject.Inject

interface TodoRepository {
    suspend fun getTodos(): List<TodoItem>
    suspend fun getTodoDetail(id: Long): TodoItem
}

class TodoRepositoryImpl @Inject constructor(
    private val api: FakeTodoApi
) : TodoRepository {

    override suspend fun getTodos(): List<TodoItem> = api.getTodos()

    override suspend fun getTodoDetail(id: Long): TodoItem = api.getTodoDetail(id)
}


