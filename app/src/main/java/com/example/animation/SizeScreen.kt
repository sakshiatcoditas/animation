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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.layout
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.animation.core.animateIntOffsetAsState

import androidx.compose.ui.Alignment
import kotlin.math.roundToInt

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun SizeScreen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("animateContentSize example")

        var expanded by remember { mutableStateOf(false) }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFBBDEFB))
                .animateContentSize()
                .height(if (expanded) 220.dp else 120.dp)
                .clickable { expanded = !expanded }   // simple toggle
                .padding(12.dp)
        ) {
            Text(if (expanded) "I expanded! Tap to collapse." else "Tap to expand")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text("AnimatedContent + SizeTransform")

        var isFirstState by remember { mutableStateOf(true) }

        AnimatedContent(
            targetState = isFirstState,
            transitionSpec = {
                fadeIn(tween(400)) + slideInVertically(tween(400)) togetherWith
                        fadeOut(tween(200)) + slideOutVertically(tween(200))
            }
        ) { target ->

            Box(
                modifier = Modifier
                    .height(160.dp)
                    .fillMaxWidth()
                    .background(if (target) Color(0xFFFFCDD2) else Color(0xFFC8E6C9)),
                contentAlignment = Alignment.Center
            ) {
                Text(if (target) "State 1 — tap to change" else "State 2 — tap to change")
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Box(Modifier.fillMaxWidth()) {
            Text(
                "Tap to change below",
                modifier = Modifier.clickable { isFirstState = !isFirstState } // simple toggle
            )
        }


        Spacer(modifier = Modifier.height(10.dp))

        Text("Position animation (offset)")

        var moved by remember { mutableStateOf(false) }

        val pxToMove = with(LocalDensity.current) { 80.dp.toPx().roundToInt() }

        val offset by animateIntOffsetAsState(targetValue = if (moved) IntOffset(pxToMove, pxToMove) else IntOffset.Zero)

        Box(modifier = Modifier
            .size(80.dp)
            .background(Color(0xFFB39DDB)))
        Box(modifier = Modifier
            .layout { measurable, constraints ->
                val placeable = measurable.measure(constraints)
                val offsetValue = offset
                layout(placeable.width + offsetValue.x, placeable.height + offsetValue.y) {
                    placeable.placeRelative(offsetValue.x, offsetValue.y)
                }
            }
            .size(80.dp)
            .background(Color(0xFF80CBC4))
            .clickable { moved = !moved }) {}
    }
}



