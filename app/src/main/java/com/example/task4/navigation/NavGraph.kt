package com.example.task4.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.task4.domain.model.Todo
import com.example.task4.presentation.ui.screen.AddEditTodoScreen
import com.example.task4.presentation.ui.screen.TodoListScreen
import com.example.task4.presentation.viewmodel.TodoViewModel

private const val ROUTE_LIST = "todo_list"
private const val ROUTE_ADD = "todo_add"
private const val ROUTE_EDIT = "todo_edit"

@Composable
fun NavGraph(viewModel: TodoViewModel) {
    val navController = rememberNavController()

    // Передача объекта Todo на экран редактирования через remember
    var todoToEdit by remember { mutableStateOf<Todo?>(null) }

    NavHost(navController = navController, startDestination = ROUTE_LIST) {

        composable(ROUTE_LIST) {
            TodoListScreen(
                viewModel = viewModel,
                onNavigateToAdd = { navController.navigate(ROUTE_ADD) },
                onNavigateToEdit = { todo ->
                    todoToEdit = todo
                    navController.navigate(ROUTE_EDIT)
                }
            )
        }

        composable(ROUTE_ADD) {
            AddEditTodoScreen(
                viewModel = viewModel,
                existingTodo = null,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(ROUTE_EDIT) {
            AddEditTodoScreen(
                viewModel = viewModel,
                existingTodo = todoToEdit,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}