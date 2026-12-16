package com.example.handstep

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.PointerId
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.changedToDownIgnoreConsumed
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.abs
import kotlin.math.min
import kotlin.random.Random

private val Ink = Color(0xFF17313A)
private val Teal = Color(0xFF087E78)
private val CanvasColor = Color(0xFFF7F5EF)
private val TargetColor = Color(0xFFB8DAD2)
private val DotColor = Color(0xFFE28B43)
private val SuccessColor = Color(0xFF216B45)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { HandStepApp() }
    }
}

private enum class Screen { Menu, SingleDot, MultiDot, Matching }

@Composable
private fun HandStepApp() {
    var screen by remember { mutableStateOf(Screen.Menu) }

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Teal,
            onPrimary = Color.White,
            background = CanvasColor,
            surface = Color.White,
            onSurface = Ink,
            secondary = DotColor
        )
    ) {
        Surface(modifier = Modifier.fillMaxSize(), color = CanvasColor) {
            when (screen) {
                Screen.Menu -> MenuScreen(onChoose = { screen = it })
                Screen.SingleDot -> TargetActivity(
                    title = "Reach the target",
                    instruction = "Drag the dot into the center square.",
                    multiple = false,
                    onBack = { screen = Screen.Menu }
                )
                Screen.MultiDot -> TargetActivity(
                    title = "Two-hand challenge",
                    instruction = "Try moving the dots together, or place them one at a time. The level is complete when every dot touches the square.",
                    multiple = true,
                    onBack = { screen = Screen.Menu }
                )
                Screen.Matching -> MatchingActivity(onBack = { screen = Screen.Menu })
            }
        }
    }
}

@Composable
private fun MenuScreen(onChoose: (Screen) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp, vertical = 28.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("HandStep", fontSize = 36.sp, fontWeight = FontWeight.Bold, color = Ink)
        Spacer(Modifier.height(8.dp))
        Text(
            "Short, gentle practice for hand movement and recognition.",
            fontSize = 18.sp,
            lineHeight = 26.sp,
            color = Ink.copy(alpha = 0.82f),
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(28.dp))
        MenuChoice("1", "Reach and place", "Drag one dot into the target", onClick = { onChoose(Screen.SingleDot) })
        Spacer(Modifier.height(14.dp))
        MenuChoice("2", "Move together", "Coordinate several fingers at once", onClick = { onChoose(Screen.MultiDot) })
        Spacer(Modifier.height(14.dp))
        MenuChoice("3", "Name the object", "Match a household object to its name", onClick = { onChoose(Screen.Matching) })
        Spacer(Modifier.height(20.dp))
        Text("Practice at a comfortable pace. Stop if you feel pain or fatigue.", fontSize = 14.sp, color = Ink.copy(alpha = 0.75f), textAlign = TextAlign.Center)
    }
}

@Composable
private fun MenuChoice(number: String, title: String, subtitle: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().height(86.dp).clickable(role = Role.Button, onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(48.dp).background(Teal, CircleShape),
                contentAlignment = Alignment.Center
            ) { Text(number, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White) }
            Spacer(Modifier.width(16.dp))
            Column {
                Text(title, fontSize = 19.sp, fontWeight = FontWeight.SemiBold, color = Ink)
                Text(subtitle, fontSize = 14.sp, color = Ink.copy(alpha = 0.76f))
            }
        }
    }
}

@Composable
private fun TargetActivity(title: String, instruction: String, multiple: Boolean, onBack: () -> Unit) {
    var completed by remember(multiple) { mutableStateOf(false) }
    var singleDotCompleted by remember(multiple) { mutableStateOf(false) }
    var completedReaches by remember(multiple) { mutableStateOf(0) }
    var multiDotRound by remember(multiple) { mutableStateOf(0) }
    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TopBar(title = title, onBack = onBack)
        Spacer(Modifier.height(12.dp))
        Text(instruction, modifier = Modifier.fillMaxWidth(), fontSize = 17.sp, lineHeight = 24.sp, color = Ink, textAlign = TextAlign.Center)
        Spacer(Modifier.height(12.dp))
        Text(
            text = when {
                completed || singleDotCompleted -> "Great work! Target reached."
                !multiple && completedReaches > 0 -> "Reach ${completedReaches} complete. The dot has moved."
                else -> "Move at your own pace."
            },
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = if (completed || singleDotCompleted || completedReaches > 0) SuccessColor else Ink
        )
        Spacer(Modifier.height(8.dp))
        TargetBoard(
            multiple = multiple,
            completed = completed || singleDotCompleted,
            round = if (multiple) multiDotRound else completedReaches,
            onComplete = {
                if (multiple) completed = true else singleDotCompleted = true
            },
            modifier = Modifier.fillMaxWidth().weight(1f)
        )
    }

    if (completed || (!multiple && singleDotCompleted)) {
        AlertDialog(
            onDismissRequest = {},
            title = { Text("Level complete!") },
            text = {
                Text(
                    if (multiple) "You moved every dot to the square. What would you like to do next?"
                    else "You moved the dot into the square. What would you like to do next?"
                )
            },
            confirmButton = {
                Button(onClick = {
                    if (multiple) {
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
private fun TargetBoard(multiple: Boolean, completed: Boolean, round: Int, onComplete: () -> Unit, modifier: Modifier = Modifier) {
    val initialDots = remember(multiple, round) {
        if (multiple) {
            val dotCount = Random.nextInt(from = 2, until = 4)
            listOf(
                Offset(0.16f, 0.18f),
                Offset(0.84f, 0.18f),
                Offset(0.16f, 0.82f),
                Offset(0.84f, 0.82f),
                Offset(0.5f, 0.12f),
                Offset(0.5f, 0.88f)
            ).shuffled().take(dotCount)
        }
        else {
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
    var dots by remember(multiple, round) { mutableStateOf(initialDots) }

    Canvas(
        modifier = modifier
            .background(Color.White, RoundedCornerShape(24.dp))
            .semantics {
                contentDescription = if (multiple) {
                    "Touch exercise board. ${dots.size} orange dots surround a green center square. Try dragging them together, or move them one at a time. The level completes when all dots touch the square."
                } else {
                    "Touch exercise board. Drag the orange dot into the green center square."
                }
            }
            .pointerInput(multiple, completed, round) {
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
                                    .minByOrNull { index ->
                                        val position = Offset(dots[index].x * size.width, dots[index].y * size.height)
                                        (position - change.position).getDistance()
                                    }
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
                        val allDotsTouching = dots.all { dot ->
                            val point = Offset(dot.x * size.width, dot.y * size.height)
                            val dx = point.x - center.x
                            val dy = point.y - center.y
                            abs(dx) <= squareHalf + dotRadius && abs(dy) <= squareHalf + dotRadius &&
                                (abs(abs(dx) - squareHalf) <= dotRadius || abs(abs(dy) - squareHalf) <= dotRadius)
                        }
                        if (multiple && allDotsTouching) onComplete()
                        if (!multiple && dots.single().let { dot ->
                                val point = Offset(dot.x * size.width, dot.y * size.height)
                                abs(point.x - center.x) <= squareHalf && abs(point.y - center.y) <= squareHalf
                            }
                        ) onComplete()
                    } while (event.changes.any { it.pressed } || pointerToDot.isNotEmpty())
                }
            }
    ) {
        val dotRadius = 28.dp.toPx()
        val squareHalf = 42.dp.toPx()
        val center = Offset(size.width / 2f, size.height / 2f)
        drawRect(
            color = TargetColor,
            topLeft = Offset(center.x - squareHalf, center.y - squareHalf),
            size = Size(squareHalf * 2f, squareHalf * 2f)
        )
        drawRect(
            color = Teal,
            topLeft = Offset(center.x - squareHalf, center.y - squareHalf),
            size = Size(squareHalf * 2f, squareHalf * 2f),
            style = Stroke(width = 3.dp.toPx())
        )
        if (!completed) dots.forEach { dot ->
            drawCircle(DotColor, dotRadius, Offset(dot.x * size.width, dot.y * size.height))
            drawCircle(Color.White, dotRadius, Offset(dot.x * size.width, dot.y * size.height), style = Stroke(width = 2.dp.toPx()))
        }
    }
}

private data class ObjectQuestion(
    val name: String,
    val emoji: String,
    val choices: List<String>
)

private val questions = listOf(
    ObjectQuestion("Kettle", "🫖", listOf("Kettle", "Ketlle", "Teapot")),
    ObjectQuestion("Sock", "🧦", listOf("Sock", "Sokc", "Glove")),
    ObjectQuestion("Key", "🔑", listOf("Key", "Kye", "Lock")),
    ObjectQuestion("Cup", "☕", listOf("Cup", "Cupp", "Bowl")),
    ObjectQuestion("Broom", "🧹", listOf("Broom", "Brom", "Mop")),
    ObjectQuestion("Chair", "🪑", listOf("Chair", "Chiar", "Stool")),
    ObjectQuestion("Lamp", "💡", listOf("Lamp", "Lmap", "Candle")),
    ObjectQuestion("Book", "📘", listOf("Book", "Bokk", "Notebook")),
    ObjectQuestion("Spoon", "🥄", listOf("Spoon", "Spon", "Fork")),
    ObjectQuestion("Fork", "🍴", listOf("Fork", "Frok", "Spoon")),
    ObjectQuestion("Plate", "🍽️", listOf("Plate", "Pltae", "Tray")),
    ObjectQuestion("Bowl", "🥣", listOf("Bowl", "Bwol", "Plate")),
    ObjectQuestion("Bottle", "🍼", listOf("Bottle", "Bottel", "Jar")),
    ObjectQuestion("Toothbrush", "🪥", listOf("Toothbrush", "Toothbrsh", "Hairbrush")),
    ObjectQuestion("Comb", "💇", listOf("Comb", "Cmob", "Brush")),
    ObjectQuestion("Scissors", "✂️", listOf("Scissors", "Scisors", "Pliers")),
    ObjectQuestion("Clock", "🕒", listOf("Clock", "Clokc", "Watch")),
    ObjectQuestion("Phone", "📱", listOf("Phone", "Phnoe", "Remote")),
    ObjectQuestion("Glasses", "👓", listOf("Glasses", "Glases", "Sunglasses")),
    ObjectQuestion("Umbrella", "☂️", listOf("Umbrella", "Umbrela", "Walking stick")),
    ObjectQuestion("Hat", "👒", listOf("Hat", "Hta", "Helmet")),
    ObjectQuestion("Shoe", "👞", listOf("Shoe", "Shoee", "Slipper")),
    ObjectQuestion("Glove", "🧤", listOf("Glove", "Glvoe", "Sock")),
    ObjectQuestion("Pillow", "🛏️", listOf("Pillow", "Pilow", "Cushion")),
    ObjectQuestion("Blanket", "🛌", listOf("Blanket", "Blankettt", "Towel")),
    ObjectQuestion("Towel", "🧖", listOf("Towel", "Towle", "Blanket")),
    ObjectQuestion("Mirror", "🪞", listOf("Mirror", "Miror", "Window")),
    ObjectQuestion("Candle", "🕯️", listOf("Candle", "Cnadle", "Lamp")),
    ObjectQuestion("Clock", "⏰", listOf("Clock", "Clcok", "Timer")),
    ObjectQuestion("Basket", "🧺", listOf("Basket", "Baskte", "Bucket")),
    ObjectQuestion("Bucket", "🪣", listOf("Bucket", "Buckte", "Basket")),
    ObjectQuestion("Mop", "🧹", listOf("Mop", "Mpo", "Broom")),
    ObjectQuestion("Vacuum", "🧹", listOf("Vacuum", "Vaccum", "Carpet cleaner")),
    ObjectQuestion("Refrigerator", "🧊", listOf("Refrigerator", "Refridgerator", "Freezer")),
    ObjectQuestion("Microwave", "📡", listOf("Microwave", "Micowave", "Oven")),
    ObjectQuestion("Toaster", "🍞", listOf("Toaster", "Toasetr", "Kettle")),
    ObjectQuestion("Pan", "🍳", listOf("Pan", "Pna", "Pot")),
    ObjectQuestion("Pot", "🍲", listOf("Pot", "Pott", "Pan")),
    ObjectQuestion("Spatula", "🥄", listOf("Spatula", "Spatulla", "Ladle")),
    ObjectQuestion("Ladle", "🥄", listOf("Ladle", "Ladlle", "Spatula")),
    ObjectQuestion("Whisk", "🥣", listOf("Whisk", "Whsik", "Spoon")),
    ObjectQuestion("Rolling pin", "🪵", listOf("Rolling pin", "Rooling pin", "Rolling board")),
    ObjectQuestion("Peeler", "🥕", listOf("Peeler", "Peelar", "Grater")),
    ObjectQuestion("Grater", "🧀", listOf("Grater", "Gratr", "Peeler")),
    ObjectQuestion("Can opener", "🥫", listOf("Can opener", "Can opner", "Bottle opener")),
    ObjectQuestion("Mug", "☕", listOf("Mug", "Mugg", "Cup")),
    ObjectQuestion("Teapot", "🫖", listOf("Teapot", "Teapottt", "Kettle")),
    ObjectQuestion("Jar", "🫙", listOf("Jar", "Jarr", "Bottle")),
    ObjectQuestion("Cutting board", "🪵", listOf("Cutting board", "Cuting board", "Tray")),
    ObjectQuestion("Remote control", "🎛️", listOf("Remote control", "Remtoe control", "Telephone")),
    ObjectQuestion("Calendar", "🗓️", listOf("Calendar", "Calender", "Clock")),
    ObjectQuestion("Envelope", "✉️", listOf("Envelope", "Envelop", "Paper")),
    ObjectQuestion("Pen", "🖊️", listOf("Pen", "Pne", "Pencil")),
    ObjectQuestion("Pencil", "✏️", listOf("Pencil", "Pencel", "Pen")),
    ObjectQuestion("Ruler", "📏", listOf("Ruler", "Rulre", "Tape measure")),
    ObjectQuestion("Tape measure", "📐", listOf("Tape measure", "Tape measur", "Ruler")),
    ObjectQuestion("Notebook", "📓", listOf("Notebook", "Notebok", "Book")),
    ObjectQuestion("Purse", "👛", listOf("Purse", "Pusre", "Wallet")),
    ObjectQuestion("Wallet", "👝", listOf("Wallet", "Walet", "Purse")),
    ObjectQuestion("Suitcase", "🧳", listOf("Suitcase", "Suitcas", "Backpack")),
    ObjectQuestion("Backpack", "🎒", listOf("Backpack", "Backpak", "Suitcase")),
    ObjectQuestion("Door", "🚪", listOf("Door", "Dorr", "Gate")),
    ObjectQuestion("Window", "🪟", listOf("Window", "Windwo", "Mirror")),
    ObjectQuestion("Fan", "🪭", listOf("Fan", "Fna", "Heater")),
    ObjectQuestion("Iron", "♨️", listOf("Iron", "Iorn", "Kettle")),
    ObjectQuestion("Hanger", "🪝", listOf("Hanger", "Hangar", "Hook")),
    ObjectQuestion("Soap", "🧼", listOf("Soap", "Sope", "Sponge")),
    ObjectQuestion("Sponge", "🧽", listOf("Sponge", "Spong", "Soap")),
    ObjectQuestion("Tissue", "🧻", listOf("Tissue", "Tisue", "Towel")),
    ObjectQuestion("Trash can", "🗑️", listOf("Trash can", "Trash cna", "Laundry basket")),
    ObjectQuestion("Laundry basket", "🧺", listOf("Laundry basket", "Laundry baskt", "Trash can")),
    ObjectQuestion("Plant pot", "🪴", listOf("Plant pot", "Plant pott", "Watering can")),
    ObjectQuestion("Watering can", "🪴", listOf("Watering can", "Watering cna", "Plant pot")),
    ObjectQuestion("Picture frame", "🖼️", listOf("Picture frame", "Picture fram", "Mirror")),
    ObjectQuestion("Doorbell", "🔔", listOf("Doorbell", "Doorbel", "Alarm clock")),
    ObjectQuestion("Light switch", "🔘", listOf("Light switch", "Light swich", "Doorbell")),
    ObjectQuestion("Pasta spoon", "🍝", listOf("Pasta spoon", "Pasta spooon", "Ladle")),
    ObjectQuestion("Salt shaker", "🧂", listOf("Salt shaker", "Salt shacker", "Pepper mill")),
    ObjectQuestion("Pepper mill", "🧂", listOf("Pepper mill", "Pepper mil", "Salt shaker")),
    ObjectQuestion("Coat", "🧥", listOf("Coat", "Coattt", "Jacket")),
    ObjectQuestion("Jacket", "🧥", listOf("Jacket", "Jackett", "Coat")),
    ObjectQuestion("Slippers", "🥿", listOf("Slippers", "Sliper", "Shoes"))
)

@Composable
private fun MatchingActivity(onBack: () -> Unit) {
    var questionIndex by remember { mutableStateOf(0) }
    var selectedCorrectly by remember { mutableStateOf(false) }
    var response by remember { mutableStateOf("") }
    val question = questions[questionIndex]
    val shuffledChoices = remember(questionIndex) { question.choices.shuffled() }

    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TopBar("Name the object", onBack)
        Spacer(Modifier.height(8.dp))
        Text("Object ${questionIndex + 1} of ${questions.size}", fontSize = 16.sp, color = Ink.copy(alpha = 0.8f))
        Spacer(Modifier.height(12.dp))
        Card(
            modifier = Modifier.fillMaxWidth().weight(1f),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(24.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize().padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(question.emoji, fontSize = 112.sp, modifier = Modifier.semantics { contentDescription = "Picture of a household object" })
                Spacer(Modifier.height(16.dp))
                Text("What is this?", fontSize = 24.sp, fontWeight = FontWeight.SemiBold, color = Ink)
            }
        }
        Spacer(Modifier.height(12.dp))
        shuffledChoices.forEach { choice ->
            OutlinedButton(
                onClick = {
                    if (choice == question.name) {
                        selectedCorrectly = true
                        response = "That’s right. Well done!"
                    } else {
                        response = "Not quite. Try another choice."
                    }
                },
                enabled = !selectedCorrectly,
                modifier = Modifier.fillMaxWidth().height(58.dp).padding(vertical = 2.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Ink)
            ) { Text(choice, fontSize = 19.sp, fontWeight = FontWeight.Medium) }
        }
        Spacer(Modifier.height(6.dp))
        Text(response.ifEmpty { "Choose the matching word." }, fontSize = 16.sp, color = if (selectedCorrectly) SuccessColor else Ink, textAlign = TextAlign.Center)
        Spacer(Modifier.height(6.dp))
        if (selectedCorrectly) {
            Button(
                onClick = {
                    if (questionIndex < questions.lastIndex) questionIndex += 1 else questionIndex = 0
                    selectedCorrectly = false
                    response = ""
                },
                modifier = Modifier.fillMaxWidth().height(58.dp)
            ) { Text(if (questionIndex < questions.lastIndex) "Next object" else "Practice again", fontSize = 18.sp) }
        }
    }
}

@Composable
private fun TopBar(title: String, onBack: () -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        OutlinedButton(onClick = onBack, modifier = Modifier.height(52.dp), shape = RoundedCornerShape(14.dp)) {
            Text("Back", fontSize = 16.sp)
        }
        Text(title, modifier = Modifier.weight(1f).padding(horizontal = 8.dp), fontSize = 21.sp, fontWeight = FontWeight.Bold, color = Ink, textAlign = TextAlign.Center)
        Spacer(Modifier.width(56.dp))
    }
}
