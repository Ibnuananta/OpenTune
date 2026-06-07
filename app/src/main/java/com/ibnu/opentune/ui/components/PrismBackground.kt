package com.ibnu.opentune.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.ibnu.opentune.ui.theme.Night
import com.ibnu.opentune.ui.theme.PrismCyan
import com.ibnu.opentune.ui.theme.PrismPink
import com.ibnu.opentune.ui.theme.PrismPurple

@Composable
fun PrismBackground(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Night)
    ) {
        GlowOrb(
            color = PrismPurple,
            modifier = Modifier
                .size(340.dp)
                .offset(x = (-120).dp, y = 70.dp)
        )
        GlowOrb(
            color = PrismCyan,
            modifier = Modifier
                .size(300.dp)
                .align(Alignment.BottomEnd)
                .offset(x = 90.dp, y = 60.dp)
        )
        GlowOrb(
            color = PrismPink,
            modifier = Modifier
                .size(220.dp)
                .align(Alignment.Center)
                .offset(x = 80.dp, y = (-120).dp)
        )
    }
}

@Composable
private fun GlowOrb(color: Color, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .blur(90.dp)
            .background(
                Brush.radialGradient(
                    colors = listOf(color.copy(alpha = 0.72f), Color.Transparent)
                )
            )
    )
}
