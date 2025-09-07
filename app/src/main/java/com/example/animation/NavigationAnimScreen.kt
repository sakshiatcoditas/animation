package com.example.animation

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color

@Composable
fun NavigationAnimScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {

        Text("Screen-level simulated navigation animation")
        
        // We simulate navigation by switching local screen state and animating Enter/Exit
        var screen by remember { mutableIntStateOf(0) }

        AnimatedContent(targetState = screen, transitionSpec = {
            (slideInHorizontally(tween(400), initialOffsetX = { it }) + fadeIn(tween(400)))
                .togetherWith(slideOutHorizontally(tween(300), targetOffsetX = { -it }) + fadeOut(tween(300)))
        }) { target ->

            if (target == 0) {
                Box(modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFFFF59D)),
                    contentAlignment = Alignment.Center) {

                    Text("Landing — Tap to go to Detail", modifier = Modifier.clickable { screen = 1 })
                }
            } else {

                Box(modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFB3E5FC)),
                    contentAlignment = Alignment.Center) {

                    Text("Detail — Tap to go back", modifier = Modifier.clickable { screen = 0 })
                }
            }
        }
    }
}
