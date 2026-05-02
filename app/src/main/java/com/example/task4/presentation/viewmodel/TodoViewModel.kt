package com.example.task4.presentation.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.task4.TodoApplication
import com.example.task4.domain.model.Todo
import com.example.task4.domain.usecase.GetTodosUseCase
import com.example.task4.domain.usecase.ManageTodosUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TodoViewModel(
    private val getTodosUseCase: GetTodosUseCase,
    private val manageTodosUseCase: ManageTodosUseCase,
    private val application: TodoApplication
) : ViewModel() {

    // Список задач из БД
    val todos: StateFlow<List<Todo>> = getTodosUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    // Цвет завершённых задач из DataStore
    val useGreenColor: StateFlow<Boolean> =
        application.userPreferencesRepository.useGreenColor
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = false
            )

    // Импорт JSON (только если БД пуста)
    fun importJsonIfEmpty(context: Context) {
        viewModelScope.launch {
            if (manageTodosUseCase.getCount() == 0) {
                val jsonString = context.assets.open("todos.json")
                    .bufferedReader().use { it.readText() }
                val gson = com.google.gson.Gson()
                val type = object : com.google.gson.reflect.TypeToken<List<TodoJsonDto>>() {}.type
                val dtos: List<TodoJsonDto> = gson.fromJson(jsonString, type)
                val todos = dtos.map {
                    Todo(title = it.title, description = it.description, isCompleted = it.isCompleted)
                }
                manageTodosUseCase.importFromJson(todos)
            }
        }
    }

    fun addTodo(title: String, description: String) {
        viewModelScope.launch {
            manageTodosUseCase.addTodo(
                Todo(title = title, description = description, isCompleted = false)
            )
        }
    }

    fun updateTodo(todo: Todo) {
        viewModelScope.launch {
            manageTodosUseCase.editTodo(todo)
        }
    }

    fun deleteTodo(todo: Todo) {
        viewModelScope.launch {
            manageTodosUseCase.deleteTodo(todo)
        }
    }

    fun toggleCompleted(todo: Todo) {
        viewModelScope.launch {
            manageTodosUseCase.editTodo(todo.copy(isCompleted = !todo.isCompleted))
        }
    }

    fun setColorPreference(useGreen: Boolean) {
        viewModelScope.launch {
            application.userPreferencesRepository.saveColorPreference(useGreen)
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as TodoApplication
                val repository = application.todoRepository
                TodoViewModel(
                    getTodosUseCase = GetTodosUseCase(repository),
                    manageTodosUseCase = ManageTodosUseCase(repository),
                    application = application
                )
            }
        }
    }
}

// DTO для десериализации JSON
private data class TodoJsonDto(
    val title: String,
    val description: String,
    val isCompleted: Boolean
)