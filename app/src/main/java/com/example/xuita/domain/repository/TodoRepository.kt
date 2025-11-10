package com.example.xuita.domain.repository

import com.example.xuita.domain.models.Todo
import kotlinx.coroutines.flow.Flow

interface TodoRepository {
    fun getTodos(): Flow<List<Todo>>
    suspend fun getTodoById(id: Int): Todo?
    suspend fun createTodo(todo: Todo): Todo
    suspend fun updateTodo(todo: Todo): Todo
    suspend fun deleteTodo(id: Int): Boolean
    suspend fun syncWithServer()
}
