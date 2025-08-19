package org.example

/**
 * Data class representing a single Todo item
 * 
 * @param id Unique identifier for the todo
 * @param text The todo description/content
 * @param isCompleted Whether the todo is marked as completed
 */
data class Todo(
    val id: Int,
    val text: String,
    val isCompleted: Boolean = false
)

/**
 * Data class representing the state of our Todo application
 * 
 * @param todos List of all todos
 * @param newTodoText Current text in the input field for adding new todos
 */
data class TodoState(
    val todos: List<Todo> = emptyList(),
    val newTodoText: String = ""
)