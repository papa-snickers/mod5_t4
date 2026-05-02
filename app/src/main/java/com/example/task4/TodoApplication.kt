package com.example.task4

import android.app.Application
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import com.example.task4.data.local.TodoDatabase
import com.example.task4.data.preferences.UserPreferencesRepository
import com.example.task4.data.repository.TodoRepositoryImpl
import com.example.task4.domain.repository.TodoRepository

private const val PREFERENCES_NAME = "app_preferences"

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(
    name = PREFERENCES_NAME
)

class TodoApplication : Application() {

    lateinit var userPreferencesRepository: UserPreferencesRepository
    lateinit var todoRepository: TodoRepository

    override fun onCreate() {
        super.onCreate()
        userPreferencesRepository = UserPreferencesRepository(dataStore)
        todoRepository = TodoRepositoryImpl(
            TodoDatabase.getDatabase(this).todoDao()
        )
    }
}