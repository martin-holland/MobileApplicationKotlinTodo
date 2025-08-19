package org.example

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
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
    
    // State for showing/hiding charts
    var showCharts by remember { mutableStateOf(false) }
    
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
                    actions = {
                        // Toggle charts button
                        IconButton(
                            onClick = { showCharts = !showCharts }
                        ) {
                                                    Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = if (showCharts) "Hide Charts" else "Show Charts"
                        )
                        }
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
                    .verticalScroll(rememberScrollState())
            ) {
                // Add todo form at the top
                AddTodoForm(
                    newTodoText = state.newTodoText,
                    onTextChange = viewModel::updateNewTodoText,
                    onAddTodo = { 
                        viewModel.addTodo(state.newTodoText)
                    }
                )
                
                // Charts section (when toggled on and there are todos)
                if (showCharts && state.todos.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    TodoChartsView(
                        todos = state.todos,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
                
                // Statistics section
                if (state.todos.isNotEmpty()) {
                    TodoStats(
                        todos = state.todos,
                        onClearCompleted = viewModel::clearCompleted
                    )
                }
                
                // Todo list
                if (state.todos.isNotEmpty()) {
                    TodoList(
                        todos = state.todos,
                        onToggleComplete = viewModel::toggleTodo,
                        onDelete = viewModel::removeTodo,
                        modifier = Modifier.heightIn(min = 200.dp, max = 400.dp)
                    )
                } else {
                    // Empty state when no charts are shown
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentAlignment = androidx.compose.ui.Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "No todos yet!",
                                fontSize = 18.sp,
                                color = androidx.compose.ui.graphics.Color.Gray
                            )
                            Text(
                                text = "Add your first todo above",
                                fontSize = 14.sp,
                                color = androidx.compose.ui.graphics.Color.Gray
                            )
                        }
                    }
                }
            }
        }
    }
}