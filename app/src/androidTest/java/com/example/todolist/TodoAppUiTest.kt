package com.example.todolist

import androidx.activity.ComponentActivity
import androidx.compose.runtime.remember
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.data.repository.TodoRepositoryImpl
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import com.example.todolist.navigation.TodoNavGraph
import com.example.todolist.presentation.viewmodel.TodoViewModel
import org.junit.Rule
import org.junit.Test

class TodoAppUiTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    private fun setupTodoApp() {
        val context = composeTestRule.activity.applicationContext
        composeTestRule.setContent {
            val viewModel = remember {
                val repository = TodoRepositoryImpl(TodoJsonDataSource(context))
                TodoViewModel(
                    getTodosUseCase = GetTodosUseCase(repository),
                    toggleTodoUseCase = ToggleTodoUseCase(repository)
                )
            }
            TodoNavGraph(viewModel = viewModel)
        }
    }

    // 3) UI-тест: отображаются все 3 задачи из JSON
    @Test
    fun todoList_displaysAllThreeTasksFromJson() {
        setupTodoApp()

        composeTestRule.onNodeWithText("Купить молоко").assertIsDisplayed()
        composeTestRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
        composeTestRule.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
    }

    // 4) UI-тест: чекбокс переключает статус
    @Test
    fun todoCheckbox_togglesCompletionStatus() {
        setupTodoApp()

        val firstCheckbox = composeTestRule.onNodeWithTag("todo_checkbox_1")
        firstCheckbox.assertIsOff()

        firstCheckbox.performClick()
        firstCheckbox.assertIsOn()

        firstCheckbox.performClick()
        firstCheckbox.assertIsOff()
    }

    // 5) UI-тест: навигация List -> Detail -> List
    @Test
    fun navigation_listToDetailAndBackToList() {
        setupTodoApp()

        composeTestRule.onNodeWithText("Купить молоко").performClick()

        composeTestRule.onNodeWithText("Купить молоко").assertIsDisplayed()
        composeTestRule.onNodeWithText("2 литра, обезжиренное").assertIsDisplayed()
        composeTestRule.onNodeWithText("Не выполнено").assertIsDisplayed()

        composeTestRule.onNodeWithContentDescription("Назад").performClick()

        composeTestRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
        composeTestRule.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
    }
}
