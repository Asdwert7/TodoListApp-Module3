package com.example.todolist.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.todolist.presentation.ui.screen.TodoDetailScreen
import com.example.todolist.presentation.ui.screen.TodoListScreen
import com.example.todolist.presentation.viewmodel.TodoViewModel

object TodoRoutes {
    const val LIST = "todo_list"
    const val DETAIL = "todo_detail/{todoId}"
    fun detailRoute(todoId: Int) = "todo_detail/$todoId"
}

@Composable
fun TodoNavGraph(
    viewModel: TodoViewModel,
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    val todos by viewModel.todos.collectAsState()

    NavHost(
        navController = navController,
        startDestination = TodoRoutes.LIST,
        modifier = modifier
    ) {
        composable(route = TodoRoutes.LIST) {
            TodoListScreen(
                viewModel = viewModel,
                onTodoClick = { todoId ->
                    navController.navigate(TodoRoutes.detailRoute(todoId))
                }
            )
        }
        composable(
            route = TodoRoutes.DETAIL,
            arguments = listOf(navArgument("todoId") { type = NavType.IntType })
        ) { backStackEntry ->
            val todoId = backStackEntry.arguments?.getInt("todoId") ?: -1
            val todo = todos.find { it.id == todoId }
            TodoDetailScreen(
                todo = todo,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
