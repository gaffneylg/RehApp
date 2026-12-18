package com.example.handstep

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

internal enum class AppScreen { Menu, SingleDot, MultiDot, ReverseDots, Matching }

@Composable
internal fun MenuScreen(onChoose: (AppScreen) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp, vertical = 28.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("RehApp", fontSize = 36.sp, fontWeight = FontWeight.Bold, color = HandStepColors.ink)
        Spacer(Modifier.height(8.dp))
        Text(
            "Short, gentle practice for hand movement and recognition.",
            fontSize = 18.sp,
            lineHeight = 26.sp,
            color = HandStepColors.ink.copy(alpha = 0.82f),
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(28.dp))
        MenuChoice("1", "Drag & Drop", "Drag one dot into the target") { onChoose(AppScreen.SingleDot) }
        Spacer(Modifier.height(14.dp))
        MenuChoice("2", "Move together", "Coordinate several finger movements at once") { onChoose(AppScreen.MultiDot) }
        Spacer(Modifier.height(14.dp))
        MenuChoice("3", "Move outward", "Drag dots out of the central safe area") { onChoose(AppScreen.ReverseDots) }
        Spacer(Modifier.height(14.dp))
        MenuChoice("4", "Name the object", "Match a household object to its name") { onChoose(AppScreen.Matching) }
        Spacer(Modifier.height(20.dp))
        Text(
            "Practice at a comfortable pace. Stop if you feel pain or fatigue.",
            fontSize = 14.sp,
            color = HandStepColors.ink.copy(alpha = 0.75f),
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun MenuChoice(number: String, title: String, subtitle: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().height(86.dp).clickable(role = Role.Button, onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = androidx.compose.ui.graphics.Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(48.dp).background(HandStepColors.teal, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(number, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = androidx.compose.ui.graphics.Color.White)
            }
            Spacer(Modifier.width(16.dp))
            Column {
                Text(title, fontSize = 19.sp, fontWeight = FontWeight.SemiBold, color = HandStepColors.ink)
                Text(subtitle, fontSize = 14.sp, color = HandStepColors.ink.copy(alpha = 0.76f))
            }
        }
    }
}
