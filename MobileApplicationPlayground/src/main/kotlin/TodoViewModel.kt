package org.example

import androidx.compose.runtime.*

/**
 * ViewModel class that manages the state and business logic for our Todo application.
 * This follows the MVVM (Model-View-ViewModel) pattern commonly used in mobile development.
 */
class TodoViewModel {
    // Private mutable state that only this ViewModel can modify
    private var _state by mutableStateOf(TodoState())
    
    // Public read-only state that the UI can observe
    val state: TodoState get() = _state
    
    // Counter to generate unique IDs for new todos
    private var nextId = 1

    /**
     * Adds a new todo to the list
     * @param text The text content of the new todo
     */
    fun addTodo(text: String) {
        if (text.isNotBlank()) {
            val newTodo = Todo(
                id = nextId++,
                text = text.trim(),
                isCompleted = false
            )
            _state = _state.copy(
                todos = _state.todos + newTodo,
                newTodoText = "" // Clear the input field
            )
        }
    }

    /**
     * Toggles the completion status of a todo
     * @param todoId The ID of the todo to toggle
     */
    fun toggleTodo(todoId: Int) {
        _state = _state.copy(
            todos = _state.todos.map { todo ->
                if (todo.id == todoId) {
                    todo.copy(isCompleted = !todo.isCompleted)
                } else {
                    todo
                }
            }
        )
    }

    /**
     * Removes a todo from the list
     * @param todoId The ID of the todo to remove
     */
    fun removeTodo(todoId: Int) {
        _state = _state.copy(
            todos = _state.todos.filter { it.id != todoId }
        )
    }

    /**
     * Updates the text in the new todo input field
     * @param text The new text value
     */
    fun updateNewTodoText(text: String) {
        _state = _state.copy(newTodoText = text)
    }

    /**
     * Clears all completed todos from the list
     */
    fun clearCompleted() {
        _state = _state.copy(
            todos = _state.todos.filter { !it.isCompleted }
        )
    }
}