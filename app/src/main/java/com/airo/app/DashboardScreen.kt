package com.airo.app

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


private val Background = Color(0xFF05080E)
private val GridColor = Color(0xFF0F2140)
private val RingColor = Color(0xFF1D4ED8)
private val AccentBlue = Color(0xFF2563EB)
private val AccentBlueText = Color(0xFF3B82F6)
private val TextBright = Color(0xFFE6F0FF)
private val TextMuted = Color(0xFF7C93B8)

@Composable
fun DashboardScreen(
    isListening: Boolean,
    onMicClick: () -> Unit
) {
    val pulse by rememberInfiniteTransition(label = "pulse").animateFloat(
        initialValue = 1f,
        targetValue = if (isListening) 1.12f else 1f,
        animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse),
        label = "pulseScale"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCyberBackground()
        }

        Text(
            text = buildAnnotatedString {
                append("AIRO ")
                withStyle(SpanStyle(color = AccentBlueText)) { append("A.I") }
            },
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 28.dp),
            color = TextBright,
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            letterSpacing = 4.sp
        )

        Box(
            modifier = Modifier
                .align(Alignment.Center)
                .size(120.dp)
                .scale(pulse)
                .clip(CircleShape)
                .background(AccentBlue)
                .clickable(onClick = onMicClick),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Mic,
                contentDescription = "Mikrofon",
                tint = Color.White,
                modifier = Modifier.size(44.dp)
            )
        }

        Text(
            text = if (isListening) "MENDENGARKAN" else "SIAP MENDENGARKAN",
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 36.dp),
            color = TextMuted,
            fontSize = 12.sp,
            letterSpacing = 2.sp
        )
    }
}

private fun DrawScope.drawCyberBackground() {
    val step = 34.dp.toPx()
    val lineWidth = 1.dp.toPx()

    var x = 0f
    while (x <= size.width) {
        drawLine(GridColor, Offset(x, 0f), Offset(x, size.height), lineWidth)
        x += step
    }
    var y = 0f
    while (y <= size.height) {
        drawLine(GridColor, Offset(0f, y), Offset(size.width, y), lineWidth)
        y += step
    }

    val center = Offset(size.width / 2f, size.height / 2f)
    val dashed = PathEffect.dashPathEffect(floatArrayOf(10f, 14f))
    val dotted = PathEffect.dashPathEffect(floatArrayOf(2f, 16f))

    drawCircle(RingColor.copy(alpha = 0.7f), radius = 80.dp.toPx(), center = center, style = Stroke(lineWidth))
    drawCircle(RingColor.copy(alpha = 0.6f), radius = 110.dp.toPx(), center = center, style = Stroke(lineWidth, pathEffect = dashed))
    drawCircle(RingColor.copy(alpha = 0.5f), radius = 145.dp.toPx(), center = center, style = Stroke(lineWidth))
    drawCircle(RingColor.copy(alpha = 0.6f), radius = 180.dp.toPx(), center = center, style = Stroke(lineWidth, pathEffect = dotted))
}
