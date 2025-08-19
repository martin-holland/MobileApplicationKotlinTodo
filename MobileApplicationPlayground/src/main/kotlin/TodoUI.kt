package org.example

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Individual Todo item component
 * This is a reusable composable that displays a single todo item
 */
@Composable
fun TodoItem(
    todo: Todo,
    onToggleComplete: (Int) -> Unit,
    onDelete: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Checkbox to toggle completion
            Checkbox(
                checked = todo.isCompleted,
                onCheckedChange = { onToggleComplete(todo.id) }
            )
            
            Spacer(modifier = Modifier.width(12.dp))
            
            // Todo text
            Text(
                text = todo.text,
                modifier = Modifier.weight(1f),
                textDecoration = if (todo.isCompleted) TextDecoration.LineThrough else TextDecoration.None,
                color = if (todo.isCompleted) Color.Gray else Color.Unspecified,
                fontSize = 16.sp
            )
            
            Spacer(modifier = Modifier.width(8.dp))
            
            // Delete button
            IconButton(
                onClick = { onDelete(todo.id) }
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete todo",
                    tint = Color.Red
                )
            }
        }
    }
}

/**
 * Form component for adding new todos
 * This composable handles the input field and add button
 */
@Composable
fun AddTodoForm(
    newTodoText: String,
    onTextChange: (String) -> Unit,
    onAddTodo: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Text input field
            OutlinedTextField(
                value = newTodoText,
                onValueChange = onTextChange,
                label = { Text("New todo") },
                placeholder = { Text("Enter a new todo...") },
                modifier = Modifier.weight(1f),
                singleLine = true
            )
            
            Spacer(modifier = Modifier.width(12.dp))
            
            // Add button
            FloatingActionButton(
                onClick = onAddTodo,
                modifier = Modifier.size(56.dp),
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add todo"
                )
            }
        }
    }
}

/**
 * Statistics component showing todo counts
 * This shows how many todos are total, completed, and pending
 */
@Composable
fun TodoStats(
    todos: List<Todo>,
    onClearCompleted: () -> Unit,
    modifier: Modifier = Modifier
) {
    val totalTodos = todos.size
    val completedTodos = todos.count { it.isCompleted }
    val pendingTodos = totalTodos - completedTodos
    
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(8.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Statistics",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text("Total: $totalTodos", fontSize = 14.sp)
                    Text("Pending: $pendingTodos", fontSize = 14.sp)
                    Text("Completed: $completedTodos", fontSize = 14.sp)
                }
                
                if (completedTodos > 0) {
                    Button(
                        onClick = onClearCompleted,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.error
                        )
                    ) {
                        Text("Clear Completed")
                    }
                }
            }
        }
    }
}

/**
 * Main Todo list component
 * This displays all the todos in a scrollable list
 */
@Composable
fun TodoList(
    todos: List<Todo>,
    onToggleComplete: (Int) -> Unit,
    onDelete: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    if (todos.isEmpty()) {
        // Empty state
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "No todos yet!",
                    fontSize = 18.sp,
                    color = Color.Gray
                )
                Text(
                    text = "Add your first todo above",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }
        }
    } else {
        // List of todos
        LazyColumn(
            modifier = modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            items(todos) { todo ->
                TodoItem(
                    todo = todo,
                    onToggleComplete = onToggleComplete,
                    onDelete = onDelete
                )
            }
        }
    }
}