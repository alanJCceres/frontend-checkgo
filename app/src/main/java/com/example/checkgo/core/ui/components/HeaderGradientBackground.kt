package com.example.checkgo.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun HeaderGradientBackground(
    modifier: Modifier = Modifier,
    headerHeightFraction: Float = 2f / 5f,
    cornerRadius: Dp = 32.dp,
    gradientColors: List<Color> = listOf(
        MaterialTheme .colorScheme.secondary,
        MaterialTheme.colorScheme.primary
    ),
    dotColor: Color = Color(0xFFE0E0E0).copy(alpha = 0.18f), // gris claro y tenue
    dotRadius: Dp =1.5.dp,        // radio total del punto, incluido el difuminado
    dotSpacing: Dp = 14.dp,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Capa de fondo (no participa de la lógica de la UI)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(headerHeightFraction)
                .clip(
                    RoundedCornerShape(
                        bottomStart = cornerRadius,
                        bottomEnd = cornerRadius
                    )
                )
                .drawWithCache {
                    val gradientBrush = Brush.linearGradient(
                        colors = gradientColors,
                        start = Offset.Zero,
                        end = Offset(size.width, size.height)
                    )
                    val radiusPx = dotRadius.toPx()
                    val spacingPx = dotSpacing.toPx()

                    // Un solo brush reutilizado para todos los puntos:
                    // opaco en el centro y transparente en el borde
                    val softDotBrush = Brush.radialGradient(
                        colors = listOf(dotColor, Color.Transparent),
                        center = Offset.Zero,
                        radius = radiusPx
                    )

                    onDrawBehind {
                        drawRect(brush = gradientBrush)
                        drawSoftDots(
                            brush = softDotBrush,
                            radiusPx = radiusPx,
                            spacingPx = spacingPx
                        )
                    }
                }
        )

        // Contenido de la pantalla encima del fondo
        content()
    }
}

private fun DrawScope.drawSoftDots(
    brush: Brush,
    radiusPx: Float,
    spacingPx: Float
) {
    val columns = (size.width / spacingPx).toInt() + 1
    val rows = (size.height / spacingPx).toInt() + 1

    for (row in 0..rows) {
        val xOffset = if (row % 2 == 0) 0f else spacingPx / 2f
        for (col in 0..columns) {
            // Se mueve el origen en lugar de crear un brush por punto
            translate(
                left = col * spacingPx + xOffset,
                top = row * spacingPx
            ) {
                drawCircle(
                    brush = brush,
                    radius = radiusPx,
                    center = Offset.Zero
                )
            }
        }
    }
}