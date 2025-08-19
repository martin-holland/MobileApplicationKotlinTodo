package org.example

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.*

/** Data class representing a segment in our pie chart */
data class ChartSegment(val label: String, val value: Int, val color: Color)

/** Animated Pie Chart component for visualizing todo completion statistics */
@Composable
fun TodoPieChart(completedTodos: Int, pendingTodos: Int, modifier: Modifier = Modifier) {
    val total = completedTodos + pendingTodos

    // Don't show chart if no data
    if (total == 0) {
        Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(text = "No data to display", color = Color.Gray, fontSize = 14.sp)
        }
        return
    }

    val segments =
            listOf(
                    ChartSegment("Completed", completedTodos, Color(0xFF4CAF50)), // Green
                    ChartSegment("Pending", pendingTodos, Color(0xFF2196F3)) // Blue
            )

    // Animation for the pie chart
    val animationProgress by
            animateFloatAsState(
                    targetValue = 1f,
                    animationSpec = tween(durationMillis = 1000, easing = EaseOutCubic),
                    label = "pie_chart_animation"
            )

    Card(
            modifier = modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            shape = RoundedCornerShape(12.dp)
    ) {
        Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                    text = "Todo Completion Overview",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
            ) {
                // Pie Chart
                Canvas(modifier = Modifier.size(120.dp)) {
                    drawPieChart(segments, total, animationProgress)
                }

                // Legend
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    segments.forEach { segment ->
                        if (segment.value > 0) {
                            LegendItem(
                                    color = segment.color,
                                    label = segment.label,
                                    value = segment.value,
                                    percentage = (segment.value.toFloat() / total * 100).toInt()
                            )
                        }
                    }
                }
            }
        }
    }
}

/** Bar Chart component for showing todo statistics */
@Composable
fun TodoBarChart(completedTodos: Int, pendingTodos: Int, modifier: Modifier = Modifier) {
    val total = completedTodos + pendingTodos
    val maxValue = maxOf(completedTodos, pendingTodos, 1) // Avoid division by zero

    // Animation for bar heights
    val completedProgress by
            animateFloatAsState(
                    targetValue = if (total > 0) completedTodos.toFloat() / maxValue else 0f,
                    animationSpec = tween(durationMillis = 800, easing = EaseOutCubic),
                    label = "completed_bar_animation"
            )

    val pendingProgress by
            animateFloatAsState(
                    targetValue = if (total > 0) pendingTodos.toFloat() / maxValue else 0f,
                    animationSpec =
                            tween(durationMillis = 800, delayMillis = 200, easing = EaseOutCubic),
                    label = "pending_bar_animation"
            )

    Card(
            modifier = modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                    text = "Todo Statistics",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Bar Chart
            Row(
                    modifier = Modifier.fillMaxWidth().height(150.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.Bottom
            ) {
                // Completed Bar
                BarItem(
                        label = "Completed",
                        value = completedTodos,
                        progress = completedProgress,
                        color = Color(0xFF4CAF50),
                        maxHeight = 120.dp
                )

                // Pending Bar
                BarItem(
                        label = "Pending",
                        value = pendingTodos,
                        progress = pendingProgress,
                        color = Color(0xFF2196F3),
                        maxHeight = 120.dp
                )
            }
        }
    }
}

/** Individual bar item for the bar chart */
@Composable
private fun BarItem(
        label: String,
        value: Int,
        progress: Float,
        color: Color,
        maxHeight: androidx.compose.ui.unit.Dp
) {
    Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Bottom
    ) {
        // Value label on top of bar
        Text(text = value.toString(), fontSize = 14.sp, fontWeight = FontWeight.Bold, color = color)

        Spacer(modifier = Modifier.height(4.dp))

        // Bar
        Box(
                modifier =
                        Modifier.width(60.dp)
                                .height(maxHeight * progress)
                                .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                                .background(color)
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Label
        Text(text = label, fontSize = 12.sp, color = Color.Gray)
    }
}

/** Legend item for the pie chart */
@Composable
private fun LegendItem(color: Color, label: String, value: Int, percentage: Int) {
    Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Color indicator
        Box(modifier = Modifier.size(12.dp).background(color, RoundedCornerShape(2.dp)))

        // Label and value
        Column {
            Text(text = label, fontSize = 12.sp, fontWeight = FontWeight.Medium)
            Text(text = "$value ($percentage%)", fontSize = 10.sp, color = Color.Gray)
        }
    }
}

/** Extension function to draw the pie chart */
private fun DrawScope.drawPieChart(
        segments: List<ChartSegment>,
        total: Int,
        animationProgress: Float
) {
    val center = Offset(size.width / 2, size.height / 2)
    val radius = minOf(size.width, size.height) / 2 * 0.8f

    var startAngle = -90f // Start from top

    segments.forEach { segment ->
        if (segment.value > 0) {
            val sweepAngle = (segment.value.toFloat() / total) * 360f * animationProgress

            // Draw filled arc
            drawArc(
                    color = segment.color,
                    startAngle = startAngle,
                    sweepAngle = sweepAngle,
                    useCenter = true,
                    topLeft = Offset(center.x - radius, center.y - radius),
                    size = Size(radius * 2, radius * 2)
            )

            // Draw border
            drawArc(
                    color = Color.White,
                    startAngle = startAngle,
                    sweepAngle = sweepAngle,
                    useCenter = true,
                    topLeft = Offset(center.x - radius, center.y - radius),
                    size = Size(radius * 2, radius * 2),
                    style = Stroke(width = 2.dp.toPx())
            )

            startAngle += sweepAngle
        }
    }
}

/** Combined charts view that shows both pie and bar charts with interactive features */
@Composable
fun TodoChartsView(todos: List<Todo>, modifier: Modifier = Modifier) {
    val completedTodos = todos.count { it.isCompleted }
    val pendingTodos = todos.count { !it.isCompleted }

    // State for animation refresh
    var refreshKey by remember { mutableStateOf(0) }

    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        // Charts header with refresh button
        Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                shape = RoundedCornerShape(8.dp)
        ) {
            Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                            text = "📊 Visual Analytics",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                            text = "Interactive charts showing your progress",
                            fontSize = 12.sp,
                            color = Color.Gray
                    )
                }

                // Refresh animation button
                IconButton(
                        onClick = { refreshKey++ },
                        modifier =
                                Modifier.clip(RoundedCornerShape(8.dp))
                                        .background(MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Refresh Charts",
                            tint = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }

        // Pie Chart with refresh key for animation
        key(refreshKey) {
            TodoPieChart(completedTodos = completedTodos, pendingTodos = pendingTodos)
        }

        // Bar Chart with refresh key for animation
        key(refreshKey) {
            TodoBarChart(completedTodos = completedTodos, pendingTodos = pendingTodos)
        }

        // Additional insights card
        if (todos.isNotEmpty()) {
            TodoInsightsCard(todos = todos)
        }
    }
}

/** Additional insights card showing productivity metrics */
@Composable
private fun TodoInsightsCard(todos: List<Todo>, modifier: Modifier = Modifier) {
    val completedTodos = todos.count { it.isCompleted }
    val totalTodos = todos.size
    val completionRate =
            if (totalTodos > 0) (completedTodos.toFloat() / totalTodos * 100).toInt() else 0

    // Determine productivity level
    val (productivityLevel, productivityColor, productivityEmoji) =
            when {
                completionRate >= 80 -> Triple("Excellent", Color(0xFF4CAF50), "🚀")
                completionRate >= 60 -> Triple("Good", Color(0xFF2196F3), "👍")
                completionRate >= 40 -> Triple("Fair", Color(0xFFFF9800), "⚡")
                completionRate >= 20 -> Triple("Needs Work", Color(0xFFFF5722), "💪")
                else -> Triple("Getting Started", Color(0xFF9E9E9E), "🌱")
            }

    Card(
            modifier = modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = productivityColor.copy(alpha = 0.1f))
    ) {
        Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                    text = "$productivityEmoji Productivity Insights",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                InsightMetric(
                        label = "Completion Rate",
                        value = "$completionRate%",
                        color = productivityColor
                )

                InsightMetric(
                        label = "Productivity",
                        value = productivityLevel,
                        color = productivityColor
                )

                InsightMetric(
                        label = "Total Tasks",
                        value = totalTodos.toString(),
                        color = MaterialTheme.colorScheme.primary
                )
            }

            if (completionRate < 100 && completedTodos > 0) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                        text = "Keep going! You're making great progress! 💪",
                        fontSize = 12.sp,
                        color = Color.Gray,
                        fontWeight = FontWeight.Medium
                )
            } else if (completionRate == 100) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                        text = "Amazing! All tasks completed! 🎉",
                        fontSize = 12.sp,
                        color = productivityColor,
                        fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

/** Individual insight metric component */
@Composable
private fun InsightMetric(
        label: String,
        value: String,
        color: Color,
        modifier: Modifier = Modifier
) {
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = value, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = color)
        Text(text = label, fontSize = 11.sp, color = Color.Gray)
    }
}
