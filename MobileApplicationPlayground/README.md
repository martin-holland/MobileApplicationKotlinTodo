# Simple Todo Application - Kotlin Compose

A basic mobile-style todo application built with Kotlin and Compose for Desktop. This project demonstrates fundamental mobile development concepts using modern Kotlin practices.

## How to Run

```bash
./gradlew run
```

## Project Structure

The application is organized into several key files that demonstrate different aspects of mobile app development:

### 1. `TodoModel.kt` - Data Layer

```kotlin
data class Todo(val id: Int, val text: String, val isCompleted: Boolean = false)
data class TodoState(val todos: List<Todo> = emptyList(), val newTodoText: String = "")
```

- **Data Classes**: Immutable data structures that represent our app's state
- **Default Parameters**: Kotlin feature that provides sensible defaults
- **Immutability**: Following functional programming principles for predictable state management

### 2. `TodoViewModel.kt` - Business Logic Layer

```kotlin
class TodoViewModel {
    private var _state by mutableStateOf(TodoState())
    val state: TodoState get() = _state
    // ... business logic methods
}
```

- **MVVM Pattern**: Separates business logic from UI components
- **State Management**: Uses Compose's `mutableStateOf` for reactive state updates
- **Encapsulation**: Private mutable state with public read-only access
- **Single Source of Truth**: All state changes go through the ViewModel

### 3. `TodoUI.kt` - UI Components

```kotlin
@Composable
fun TodoItem(todo: Todo, onToggleComplete: (Int) -> Unit, onDelete: (Int) -> Unit)
@Composable
fun AddTodoForm(newTodoText: String, onTextChange: (String) -> Unit, onAddTodo: () -> Unit)
```

- **Composable Functions**: Building blocks of the UI that can be reused
- **Higher-Order Functions**: Functions that take other functions as parameters
- **Separation of Concerns**: Each component has a single responsibility
- **Declarative UI**: Describes what the UI should look like based on current state

### 4. `TodoApp.kt` - Main App Component

```kotlin
@Composable
fun TodoApp() {
    val viewModel = remember { TodoViewModel() }
    val state = viewModel.state
    // ... UI composition
}
```

- **Composition**: Combines smaller components into the complete app
- **State Hoisting**: Passes state and callbacks down to child components
- **Material Design**: Uses Material 3 components for consistent, modern UI

### 5. `Main.kt` - Application Entry Point

```kotlin
fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "Todo App") {
        TodoApp()
    }
}
```

- **Desktop Window**: Creates a native desktop application window
- **Function References**: Uses `::exitApplication` to reference a function

## Key Learning Concepts

### 1. **State Management**

- State flows from top to bottom (data down)
- Events flow from bottom to top (events up)
- Single source of truth for all app state

### 2. **Functional Programming**

- Immutable data structures
- Pure functions for state transformations
- Higher-order functions for event handling

### 3. **Reactive Programming**

- UI automatically updates when state changes
- No manual DOM/UI manipulation needed
- Declarative approach to UI development

### 4. **Component Architecture**

- Small, reusable components
- Clear separation of concerns
- Testable business logic

### 5. **Modern Kotlin Features**

- Data classes for modeling
- Extension functions
- Lambda expressions
- Property delegation

## Features Demonstrated

- ✅ Add new todos
- ✅ Mark todos as complete/incomplete
- ✅ Delete todos
- ✅ View statistics (total, pending, completed)
- ✅ Clear all completed todos
- ✅ Empty state handling
- ✅ Material Design 3 styling
- ✅ **Interactive Charts** (Pie Chart & Bar Chart)
- ✅ **Visual Analytics** with animated transitions
- ✅ **Productivity Insights** with completion rates
- ✅ **Chart Refresh** functionality
- ✅ **Responsive Design** with scrollable content

## Architecture Benefits

1. **Maintainable**: Clear separation between UI and business logic
2. **Testable**: ViewModel can be unit tested independently
3. **Scalable**: Easy to add new features by extending the ViewModel and adding UI components
4. **Reusable**: Components can be easily reused in other parts of the app
5. **Type-Safe**: Kotlin's type system prevents many runtime errors

This structure follows modern Android development best practices and can be easily adapted for actual mobile development with Compose for Android or iOS.
