package com.example.animation
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip

@Composable
fun InfiniteScreen() {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {

        Text("Infinite Pulse")


        val infinite = rememberInfiniteTransition()

        val scale by infinite.animateFloat(initialValue = 0.8f, targetValue = 1.25f,
            animationSpec = infiniteRepeatable(animation = tween(700, easing = FastOutSlowInEasing), repeatMode = RepeatMode.Reverse))

        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {


            Box(modifier = Modifier
                .size((80 * scale).dp)
                .clip(CircleShape)
                .background(Color(0xFFEF5350)))
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text("Loading dots (staggered)")

        DotsLoading()

        Spacer(modifier = Modifier.height(12.dp))

        Text("Repeating background color")

        val color by infinite.animateColor(initialValue = Color(0xFF60DDAD), targetValue = Color(0xFF4285F4),
            animationSpec = infiniteRepeatable(animation = tween(1000), repeatMode = RepeatMode.Reverse))

        Box(modifier = Modifier
            .height(100.dp)
            .fillMaxWidth()
            .background(color))
    }
}

@Composable
fun DotsLoading() {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {

        //Starting of each dot in ms
        val delays = listOf(0, 150, 300)

        delays.forEach { d ->

            val infinite = rememberInfiniteTransition()

            // Animate a float scale (grow-shrink)
            val scale by infinite.animateFloat(
                initialValue = 0.5f,
                targetValue = 1.2f,
                animationSpec = infiniteRepeatable(animation = tween(600, delayMillis = d), repeatMode = RepeatMode.Reverse)
            )

            Spacer(
                modifier = Modifier
                    .size((12 * scale).dp)
                    .clip(CircleShape)
                    .background(Color(0xFF7C4DFF))
            )


            Spacer(modifier = Modifier.width(8.dp))
        }
    }
}
