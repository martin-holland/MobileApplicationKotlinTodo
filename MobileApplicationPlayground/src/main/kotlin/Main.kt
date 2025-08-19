package org.example

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

/**
 * Main entry point of the application
 * This function creates a desktop window and runs our Todo app
 */
fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Todo App - Kotlin Compose"
    ) {
        TodoApp()
    }
}