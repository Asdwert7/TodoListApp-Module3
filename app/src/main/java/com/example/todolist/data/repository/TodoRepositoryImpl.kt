package com.example.todolist.data.repository

import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository

class TodoRepositoryImpl(
    private val dataSource: TodoJsonDataSource
) : TodoRepository {

    private var cachedTodos: MutableList<TodoItem>? = null

    override suspend fun getTodos(): List<TodoItem> {
        if (cachedTodos == null) {
            cachedTodos = dataSource.getTodos()
                .map { dto ->
                    TodoItem(
                        id = dto.id,
                        title = dto.title,
                        description = dto.description,
                        isCompleted = dto.isCompleted
                    )
                }
                .toMutableList()
        }
        return cachedTodos!!.toList()
    }

    override suspend fun toggleTodo(id: Int) {
        val list = cachedTodos ?: getTodos().toMutableList().also { cachedTodos = it }
        val index = list.indexOfFirst { it.id == id }
        if (index != -1) {
            val current = list[index]
            list[index] = current.copy(isCompleted = !current.isCompleted)
        }
    }
}
