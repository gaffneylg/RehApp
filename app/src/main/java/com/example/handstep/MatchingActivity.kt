package com.example.handstep

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
internal fun MatchingActivity(onBack: () -> Unit) {
    var randomizedQuestions by remember { mutableStateOf(objectQuestions.shuffled()) }
    var questionIndex by remember { mutableStateOf(0) }
    var selectedCorrectly by remember { mutableStateOf(false) }
    var response by remember { mutableStateOf("") }
    val question = randomizedQuestions[questionIndex]
    val shuffledChoices = remember(question) { question.choices.shuffled() }

    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ActivityHeader("Name the object", onBack)
        Spacer(Modifier.height(8.dp))
        Text("Object ${questionIndex + 1} of ${randomizedQuestions.size}", fontSize = 16.sp, color = HandStepColors.ink.copy(alpha = 0.8f))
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
                if (question.emoji.isEmpty()) {
                    HouseholdObjectIllustration(question.name)
                } else {
                    Text(
                        question.emoji,
                        fontSize = 112.sp,
                        modifier = Modifier.semantics { contentDescription = question.name }
                    )
                }
                Spacer(Modifier.height(16.dp))
                Text("What is this?", fontSize = 24.sp, fontWeight = FontWeight.SemiBold, color = HandStepColors.ink)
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
                colors = ButtonDefaults.outlinedButtonColors(contentColor = HandStepColors.ink)
            ) {
                Text(choice, fontSize = 19.sp, fontWeight = FontWeight.Medium)
            }
        }
        Spacer(Modifier.height(6.dp))
        Text(
            response.ifEmpty { "Choose the matching word." },
            fontSize = 16.sp,
            color = if (selectedCorrectly) HandStepColors.success else HandStepColors.ink,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(6.dp))
        if (selectedCorrectly) {
            Button(
                onClick = {
                    if (questionIndex == randomizedQuestions.lastIndex) {
                        randomizedQuestions = objectQuestions.shuffled()
                        questionIndex = 0
                    } else {
                        questionIndex += 1
                    }
                    selectedCorrectly = false
                    response = ""
                },
                modifier = Modifier.fillMaxWidth().height(58.dp)
            ) {
                Text(if (questionIndex < randomizedQuestions.lastIndex) "Next object" else "Shuffle and practice again", fontSize = 18.sp)
            }
        }
    }
}
