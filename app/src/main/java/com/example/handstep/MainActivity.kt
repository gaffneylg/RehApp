package com.example.handstep

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.graphics.Color

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { HandStepApp() }
    }
}

@Composable
private fun HandStepApp() {
    var currentScreen by remember { mutableStateOf(AppScreen.Menu) }

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = HandStepColors.teal,
            onPrimary = Color.White,
            background = HandStepColors.canvas,
            surface = Color.White,
            onSurface = HandStepColors.ink,
            secondary = HandStepColors.dot
        )
    ) {
        Surface(modifier = Modifier.fillMaxSize(), color = HandStepColors.canvas) {
            when (currentScreen) {
                AppScreen.Menu -> MenuScreen(onChoose = { currentScreen = it })
                AppScreen.SingleDot -> TargetActivity(
                    multiple = false,
                    onBack = { currentScreen = AppScreen.Menu }
                )
                AppScreen.MultiDot -> TargetActivity(
                    multiple = true,
                    onBack = { currentScreen = AppScreen.Menu }
                )
                AppScreen.ReverseDots -> TargetActivity(
                    multiple = true,
                    reverse = true,
                    onBack = { currentScreen = AppScreen.Menu }
                )
                AppScreen.Matching -> MatchingActivity(onBack = { currentScreen = AppScreen.Menu })
            }
        }
    }
}
