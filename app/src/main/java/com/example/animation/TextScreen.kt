package com.example.animation

import androidx.compose.animation.animateColor
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.Color

import androidx.compose.ui.text.TextStyle

import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.graphicsLayer

@Composable
fun TextScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
        Text("Scaling text (infinite pulse)")

        val infiniteTransition = rememberInfiniteTransition()

        val scale by infiniteTransition.animateFloat(
            initialValue = 1f,
            targetValue = 1.6f,
            animationSpec = infiniteRepeatable(tween(800), RepeatMode.Reverse)
        )
        Text("Pulse", modifier = Modifier.graphicsLayer { scaleX = scale; scaleY = scale }, style = TextStyle(fontSize = 24.sp))

        Spacer(modifier = Modifier.height(12.dp))

        Text("Animated text color")

        val infinite = rememberInfiniteTransition()

        val color by infinite.animateColor(initialValue = Color(0xFF60DDAD), targetValue = Color(0xFF4285F4),
            animationSpec = infiniteRepeatable(tween(1000), RepeatMode.Reverse))

        androidx.compose.foundation.text.BasicText("Hello Compose", style = LocalTextStyle.current.copy(color = color, fontSize = 20.sp))
    }
}
