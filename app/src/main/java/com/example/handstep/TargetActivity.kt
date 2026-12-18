package com.example.handstep

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.PointerId
import androidx.compose.ui.input.pointer.changedToDownIgnoreConsumed
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.abs
import kotlin.random.Random

@Composable
internal fun TargetActivity(
    multiple: Boolean,
    onBack: () -> Unit,
    reverse: Boolean = false
) {
    var completed by remember(multiple, reverse) { mutableStateOf(false) }
    var singleDotCompleted by remember(multiple, reverse) { mutableStateOf(false) }
    var completedReaches by remember(multiple, reverse) { mutableStateOf(0) }
    var multiDotRound by remember(multiple, reverse) { mutableStateOf(0) }

    val title = when {
        reverse -> "Move outward"
        multiple -> "Move together"
        else -> "Drag & Drop"
    }
    val instruction = when {
        reverse -> "Drag the dots out of the central safe area and across the screen edge of the area."
        multiple -> "Try moving the dots together, or place them one at a time. The level is complete when every dot touches the square."
        else -> "Drag the dot into the center square."
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ActivityHeader(title = title, onBack = onBack)
        Spacer(Modifier.height(12.dp))
        Text(
            instruction,
            modifier = Modifier.fillMaxWidth(),
            fontSize = 17.sp,
            lineHeight = 24.sp,
            color = HandStepColors.ink,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(12.dp))
        Text(
            text = when {
                completed || singleDotCompleted -> "Great work! Target reached."
                !multiple && !reverse && completedReaches > 0 -> "Reach $completedReaches complete. The dot has moved."
                else -> "Move at your own pace."
            },
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = if (completed || singleDotCompleted || completedReaches > 0) HandStepColors.success else HandStepColors.ink
        )
        Spacer(Modifier.height(8.dp))
        TargetBoard(
            multiple = multiple,
            reverse = reverse,
            completed = completed || singleDotCompleted,
            round = if (multiple || reverse) multiDotRound else completedReaches,
            onComplete = {
                if (multiple || reverse) completed = true else singleDotCompleted = true
            },
            modifier = Modifier.fillMaxWidth().weight(1f)
        )
    }

    if (completed || (!multiple && !reverse && singleDotCompleted)) {
        AlertDialog(
            onDismissRequest = {},
            title = { Text("Level complete!") },
            text = {
                Text(
                    if (reverse) "You moved every dot completely outside the central safe area. What would you like to do next?"
                    else if (multiple) "You moved every dot to the square. What would you like to do next?"
                    else "You moved the dot into the square. What would you like to do next?"
                )
            },
            confirmButton = {
                Button(onClick = {
                    if (multiple || reverse) {
                        multiDotRound += 1
                        completed = false
                    } else {
                        completedReaches += 1
                        singleDotCompleted = false
                    }
                }) {
                    Text("Play again")
                }
            },
            dismissButton = {
                OutlinedButton(onClick = onBack) {
                    Text("Main menu")
                }
            }
        )
    }
}

@Composable
private fun TargetBoard(
    multiple: Boolean,
    reverse: Boolean,
    completed: Boolean,
    round: Int,
    onComplete: () -> Unit,
    modifier: Modifier = Modifier
) {
    val initialDots = remember(multiple, reverse, round) {
        when {
            reverse -> {
                val dotCount = Random.nextInt(from = 2, until = 4)
                if (dotCount == 2) {
                    listOf(Offset(0.46f, 0.50f), Offset(0.54f, 0.50f))
                } else {
                    listOf(Offset(0.50f, 0.46f), Offset(0.46f, 0.54f), Offset(0.54f, 0.54f))
                }
            }
            multiple -> {
                val dotCount = Random.nextInt(from = 2, until = 4)
                listOf(
                    Offset(0.16f, 0.18f), Offset(0.84f, 0.18f),
                    Offset(0.16f, 0.82f), Offset(0.84f, 0.82f),
                    Offset(0.5f, 0.12f), Offset(0.5f, 0.88f)
                ).shuffled().take(dotCount)
            }
            else -> {
                var position: Offset
                do {
                    position = Offset(
                        x = Random.nextFloat() * 0.76f + 0.12f,
                        y = Random.nextFloat() * 0.76f + 0.12f
                    )
                } while (abs(position.x - 0.5f) < 0.22f && abs(position.y - 0.5f) < 0.22f)
                listOf(position)
            }
        }
    }
    var dots by remember(multiple, reverse, round) { mutableStateOf(initialDots) }

    Canvas(
        modifier = modifier
            .background(Color.White, RoundedCornerShape(24.dp))
            .semantics {
                contentDescription = if (reverse) {
                    "Touch exercise board. ${dots.size} dots begin inside the central safe area, which covers half the screen width and height. Drag every dot completely outside the safe area."
                } else if (multiple) {
                    "Touch exercise board. ${dots.size} orange dots surround a green center square. Try dragging them together, or move them one at a time. The level completes when all dots touch the square."
                } else {
                    "Touch exercise board. Drag the orange dot into the green center square."
                }
            }
            .pointerInput(multiple, reverse, completed, round) {
                if (completed) return@pointerInput
                val dotRadius = 28.dp.toPx()
                val squareHalf = 42.dp.toPx()
                awaitEachGesture {
                    val pointerToDot = mutableMapOf<PointerId, Int>()
                    do {
                        val event = awaitPointerEvent()
                        event.changes.forEach { change ->
                            if (change.changedToDownIgnoreConsumed()) {
                                val freeIndex = dots.indices.filterNot { it in pointerToDot.values }
                                    .map { index ->
                                        val position = Offset(dots[index].x * size.width, dots[index].y * size.height)
                                        index to (position - change.position).getDistance()
                                    }
                                    .filter { (_, distance) -> distance <= dotRadius }
                                    .minByOrNull { (_, distance) -> distance }
                                    ?.first
                                if (freeIndex != null) pointerToDot[change.id] = freeIndex
                            }
                            val dotIndex = pointerToDot[change.id]
                            if (change.pressed && dotIndex != null) {
                                val normalized = Offset(
                                    (change.position.x / size.width).coerceIn(0f, 1f),
                                    (change.position.y / size.height).coerceIn(0f, 1f)
                                )
                                dots = dots.toMutableList().also { it[dotIndex] = normalized }
                                change.consume()
                            }
                            if (!change.pressed) pointerToDot.remove(change.id)
                        }

                        val center = Offset(size.width / 2f, size.height / 2f)
                        if (reverse) {
                            val safeHalfWidth = size.width / 4f
                            val safeHalfHeight = size.height / 4f
                            val safeLeft = center.x - safeHalfWidth
                            val safeRight = center.x + safeHalfWidth
                            val safeTop = center.y - safeHalfHeight
                            val safeBottom = center.y + safeHalfHeight
                            val allDotsOutside = dots.all { dot ->
                                val point = Offset(dot.x * size.width, dot.y * size.height)
                                val nearestSafePoint = Offset(
                                    x = point.x.coerceIn(safeLeft, safeRight),
                                    y = point.y.coerceIn(safeTop, safeBottom)
                                )
                                (point - nearestSafePoint).getDistance() >= dotRadius
                            }
                            if (allDotsOutside) onComplete()
                        }
                        if (!reverse) {
                            val allDotsTouching = dots.all { dot ->
                                val point = Offset(dot.x * size.width, dot.y * size.height)
                                val nearestSquarePoint = Offset(
                                    x = point.x.coerceIn(center.x - squareHalf, center.x + squareHalf),
                                    y = point.y.coerceIn(center.y - squareHalf, center.y + squareHalf)
                                )
                                (point - nearestSquarePoint).getDistance() <= dotRadius
                            }
                            if (multiple && allDotsTouching) onComplete()
                            if (!multiple && dots.single().let { dot ->
                                    val point = Offset(dot.x * size.width, dot.y * size.height)
                                    abs(point.x - center.x) <= squareHalf && abs(point.y - center.y) <= squareHalf
                                }
                            ) onComplete()
                        }
                    } while (event.changes.any { it.pressed } || pointerToDot.isNotEmpty())
                }
            }
    ) {
        val dotRadius = 28.dp.toPx()
        val squareHalf = 42.dp.toPx()
        val center = Offset(size.width / 2f, size.height / 2f)
        if (reverse) {
            val safeWidth = size.width * 0.5f
            val safeHeight = size.height * 0.5f
            val safeTopLeft = Offset(center.x - safeWidth / 2f, center.y - safeHeight / 2f)
            val safeSize = Size(safeWidth, safeHeight)
            val safeCorner = CornerRadius(16.dp.toPx())
            drawRoundRect(
                color = HandStepColors.target.copy(alpha = 0.72f),
                topLeft = safeTopLeft,
                size = safeSize,
                cornerRadius = safeCorner
            )
            drawRoundRect(
                color = HandStepColors.teal,
                topLeft = safeTopLeft,
                size = safeSize,
                cornerRadius = safeCorner,
                style = Stroke(width = 4.dp.toPx())
            )
        } else {
            drawRect(
                color = HandStepColors.target,
                topLeft = Offset(center.x - squareHalf, center.y - squareHalf),
                size = Size(squareHalf * 2f, squareHalf * 2f)
            )
            drawRect(
                color = HandStepColors.teal,
                topLeft = Offset(center.x - squareHalf, center.y - squareHalf),
                size = Size(squareHalf * 2f, squareHalf * 2f),
                style = Stroke(width = 3.dp.toPx())
            )
        }
        if (!completed) dots.forEach { dot ->
            drawCircle(HandStepColors.dot, dotRadius, Offset(dot.x * size.width, dot.y * size.height))
            drawCircle(Color.White, dotRadius, Offset(dot.x * size.width, dot.y * size.height), style = Stroke(width = 2.dp.toPx()))
        }
    }
}
