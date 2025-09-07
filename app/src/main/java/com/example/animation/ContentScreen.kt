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

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun ContentScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("AnimatedContent (switching composables)")

       
        var isLoading by remember { mutableStateOf(true) }

        AnimatedContent(
            targetState = isLoading,
            transitionSpec = {
                fadeIn(tween(600)) + slideInHorizontally(tween(600)) togetherWith
                        fadeOut(tween(300)) + slideOutHorizontally(tween(300))
            }
        ) { loading ->
            if (loading) {
                Box(
                    modifier = Modifier
                        .size(180.dp)
                        .background(Color(0xFFFFF9C4)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Loading")
                }
            } else {
                Box(
                    modifier = Modifier
                        .size(180.dp)
                        .background(Color(0xFFC8E6C9)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Loaded")
                }
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { isLoading = !isLoading } // simple toggle
                .padding(12.dp)
        ) {
            Text("Tap to toggle content")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text("Crossfade ")

        var cf by remember { mutableStateOf(true) }

        Crossfade(targetState = cf, animationSpec = tween(500)) { shown ->
            if (shown) {
                Box(
                    modifier = Modifier
                        .size(160.dp)
                        .background(Color(0xFFBBDEFB))
                )
            } else {
                Box(
                    modifier = Modifier
                        .size(160.dp)
                        .background(Color(0xFFFFCCBC))
                )
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { cf = !cf }
                .padding(12.dp)
        ) {
            Text("Tap crossfade")
        }
    }
}
