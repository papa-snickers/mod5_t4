package com.example.task4.domain.repository

import com.example.task4.domain.model.Todo
import kotlinx.coroutines.flow.Flow

interface TodoRepository {
    fun getAllTodos(): Flow<List<Todo>>
    suspend fun insertTodo(todo: Todo)
    suspend fun insertAll(todos: List<Todo>)
    suspend fun updateTodo(todo: Todo)
    suspend fun deleteTodo(todo: Todo)
    suspend fun getCount(): Int
    suspend fun getTodoById(id: Int): Todo
}