package com.example.task4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.task4.navigation.NavGraph
import com.example.task4.presentation.viewmodel.TodoViewModel
import com.example.task4.ui.theme.Zad5_4Theme

class MainActivity : ComponentActivity() {

    private lateinit var viewModel: TodoViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        viewModel = ViewModelProvider(this, TodoViewModel.Factory)[TodoViewModel::class.java]

        // Импорт JSON в БД один раз при первом запуске
        viewModel.importJsonIfEmpty(this)

        setContent {
            Zad5_4Theme {
                NavGraph(viewModel = viewModel)
            }
        }
    }
}