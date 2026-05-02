package com.example.task4.data.repository

import com.example.task4.data.local.TodoDao
import com.example.task4.data.model.TodoEntity
import com.example.task4.domain.model.Todo
import com.example.task4.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TodoRepositoryImpl(
    private val todoDao: TodoDao
) : TodoRepository {

    override fun getAllTodos(): Flow<List<Todo>> =
        todoDao.getAllTodos().map { entities ->
            entities.map { it.toDomain() }
        }

    override suspend fun insertTodo(todo: Todo) =
        todoDao.insertTodo(todo.toEntity())

    override suspend fun insertAll(todos: List<Todo>) =
        todoDao.insertAll(todos.map { it.toEntity() })

    override suspend fun updateTodo(todo: Todo) =
        todoDao.updateTodo(todo.toEntity())

    override suspend fun deleteTodo(todo: Todo) =
        todoDao.deleteTodo(todo.toEntity())

    override suspend fun getCount(): Int =
        todoDao.getCount()

    override suspend fun getTodoById(id: Int): Todo =
        todoDao.getTodoById(id).toDomain()
}

// Маппинг Entity → Domain
private fun TodoEntity.toDomain() = Todo(
    id = id,
    title = title,
    description = description,
    isCompleted = isCompleted
)

// Маппинг Domain → Entity
private fun Todo.toEntity() = TodoEntity(
    id = id,
    title = title,
    description = description,
    isCompleted = isCompleted
)