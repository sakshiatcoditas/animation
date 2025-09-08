package com.example.animation

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape

@Composable
fun LookFeelScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // Background color animation
        Text("Background color animation")
        var blue by remember { mutableStateOf(true) }
        val bgColor by animateColorAsState(
            targetValue = if (blue) Color(0xFF60DDAD) else Color(0xFF4285F4),
            animationSpec = tween(800)
        )
        Button(onClick = { blue = !blue }) { Text("Toggle color") }
        Box(
            modifier = Modifier
                .size(140.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(bgColor)
        )

        // Padding animation
        Text("Padding animation")

        var small by remember { mutableStateOf(true) }

        val padding by animateDpAsState(
            targetValue = if (small) 8.dp else 32.dp,
            animationSpec = tween(400)
        )
        Button(onClick = { small = !small }) { Text("Toggle padding") }
        Spacer(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .padding(padding)
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFFFFC107))
        )

        // Elevation / Shadow animation
        Text("Elevation / Shadow animation")
        var pressed by remember { mutableStateOf(false) }
        val elevation by animateDpAsState(
            targetValue = if (pressed) 24.dp else 6.dp,
            animationSpec = spring()
        )
        Button(onClick = { pressed = !pressed }) { Text("Toggle elevation") }
        Spacer(
            modifier = Modifier
                .size(120.dp)
                .graphicsLayer { shadowElevation = elevation.toPx() }
                .background(Color(0xFF9C27B0))
        )
    }
}
