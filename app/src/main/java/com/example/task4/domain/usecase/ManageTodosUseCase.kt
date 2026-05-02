package com.example.task4.domain.usecase

import com.example.task4.domain.model.Todo
import com.example.task4.domain.repository.TodoRepository

class ManageTodosUseCase(
    private val repository: TodoRepository
) {
    suspend fun addTodo(todo: Todo) = repository.insertTodo(todo)
    suspend fun editTodo(todo: Todo) = repository.updateTodo(todo)
    suspend fun deleteTodo(todo: Todo) = repository.deleteTodo(todo)
    suspend fun importFromJson(todos: List<Todo>) = repository.insertAll(todos)
    suspend fun getCount(): Int = repository.getCount()
}