package com.example.todolist

import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

private class FakeTodoRepository : TodoRepository {
    private val items = mutableListOf(
        TodoItem(1, "Купить молоко", "2 литра, обезжиренное", false),
        TodoItem(2, "Позвонить маме", "Спросить про выходные", true),
        TodoItem(3, "Сделать ДЗ по Android", "Clean Architecture + Compose", false)
    )

    override suspend fun getTodos(): List<TodoItem> = items.toList()

    override suspend fun toggleTodo(id: Int) {
        val index = items.indexOfFirst { it.id == id }
        if (index != -1) {
            val item = items[index]
            items[index] = item.copy(isCompleted = !item.isCompleted)
        }
    }
}

class TodoUseCasesTest {

    // 1) Unit-тест: GetTodosUseCase возвращает 3 задачи
    @Test
    fun getTodosUseCase_returnsThreeTasks() = runTest {
        val repository = FakeTodoRepository()
        val getTodosUseCase = GetTodosUseCase(repository)

        val result = getTodosUseCase()

        assertEquals(3, result.size)
        assertEquals("Купить молоко", result[0].title)
        assertEquals("Позвонить маме", result[1].title)
        assertEquals("Сделать ДЗ по Android", result[2].title)
    }

    // 2) Unit-тест: toggleTodo меняет isCompleted
    @Test
    fun toggleTodoUseCase_changesIsCompletedStatus() = runTest {
        val repository = FakeTodoRepository()
        val getTodosUseCase = GetTodosUseCase(repository)
        val toggleTodoUseCase = ToggleTodoUseCase(repository)

        assertFalse(getTodosUseCase().first { it.id == 1 }.isCompleted)

        toggleTodoUseCase(1)
        assertTrue(getTodosUseCase().first { it.id == 1 }.isCompleted)

        toggleTodoUseCase(1)
        assertFalse(getTodosUseCase().first { it.id == 1 }.isCompleted)
    }
}
