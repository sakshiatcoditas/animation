package com.example.animation

import androidx.compose.animation.*
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp

@Composable
fun VisibilityScreen() {

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Text("AnimatedVisibility (removes from composition)", style = MaterialTheme.typography.titleMedium)

        var visible by remember { mutableStateOf(true) }

        Button(onClick = { visible = !visible }) { Text(if (visible) "Hide" else "Show") }

        AnimatedVisibility(
            visible = visible,
            enter = fadeIn(animationSpec = tween(400)) + expandVertically(),
            exit = fadeOut(animationSpec = tween(300)) + shrinkVertically()
        ) {

            Box(
                modifier = Modifier
                    .size(140.dp)
                    .background(Color(0xFF60DDAD))
                    .clickable { visible = !visible },
                contentAlignment = Alignment.Center
            ) {
                Text("Tap to toggle")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text("Alpha animation (stays in composition)", style = androidx.compose.material3.MaterialTheme.typography.titleMedium)

        var visible2 by remember { mutableStateOf(true) }
        val alpha by animateFloatAsState(targetValue = if (visible2) 1f else 0f)

        Button(onClick = { visible2 = !visible2 }) { Text("Fade toggle") }

        Box(
            modifier = Modifier
                .size(120.dp)
                .graphicsLayer { this.alpha = alpha }
                .background(Color(0xFF8BC34A)),
            contentAlignment = Alignment.Center
        ) {

            Text("I fade")
        }
    }
}
