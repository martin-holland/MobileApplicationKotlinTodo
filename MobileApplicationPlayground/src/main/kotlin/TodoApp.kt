package org.example

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Main Todo Application Composable
 * This is the root component that brings together all the UI components
 * and connects them to the ViewModel
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoApp() {
    // Create and remember our ViewModel instance
    val viewModel = remember { TodoViewModel() }
    
    // Get the current state from the ViewModel
    val state = viewModel.state
    
    // Material 3 theme
    MaterialTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = "My Todo App",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                )
            }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                // Add todo form at the top
                AddTodoForm(
                    newTodoText = state.newTodoText,
                    onTextChange = viewModel::updateNewTodoText,
                    onAddTodo = { 
                        viewModel.addTodo(state.newTodoText)
                    }
                )
                
                // Statistics section
                if (state.todos.isNotEmpty()) {
                    TodoStats(
                        todos = state.todos,
                        onClearCompleted = viewModel::clearCompleted
                    )
                }
                
                // Todo list takes up the remaining space
                TodoList(
                    todos = state.todos,
                    onToggleComplete = viewModel::toggleTodo,
                    onDelete = viewModel::removeTodo,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}