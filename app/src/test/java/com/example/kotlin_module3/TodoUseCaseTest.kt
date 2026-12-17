package com.example.kotlin_module3

import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test

class FakeTodoRepository : TodoRepository {
    private val items = mutableListOf(
        TodoItem(1, "Купить молоко", "2 литра, обезжиренное", false),
        TodoItem(2, "Позвонить маме", "Спросить про выходные", true),
        TodoItem(3, "Сделать ДЗ по Android", "Clean Architecture + Compose", false)
    )

    override suspend fun getTodos(): List<TodoItem> = items.toList()

    override suspend fun toggleTodo(id: Int) {
        val index = items.indexOfFirst { it.id == id }
        if (index >= 0) {
            val item = items[index]
            items[index] = item.copy(isCompleted = !item.isCompleted)
        }
    }
}

class TodoUseCaseTest {

    @Test
    fun getTodosReturnsThreeTasks() = runBlocking {
        val repo = FakeTodoRepository()
        val result = GetTodosUseCase(repo)()
        assertEquals(3, result.size)
    }

    @Test
    fun toggleTodoChangesStatus() = runBlocking {
        val repo = FakeTodoRepository()
        val useCase = ToggleTodoUseCase(repo)
        val before = GetTodosUseCase(repo)().first { it.id == 1 }.isCompleted
        useCase(1)
        val after = GetTodosUseCase(repo)().first { it.id == 1 }.isCompleted
        assertNotEquals(before, after)
    }
}