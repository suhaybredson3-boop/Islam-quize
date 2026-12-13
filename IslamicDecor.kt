package com.example.ui.theme

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.dp

/**
 * Subtle non-distracting Islamic geometric eight-pointed star lattice background drawn via Canvas.
 */
@Composable
fun IslamicGeometricBackground(
    modifier: Modifier = Modifier,
    lineColor: Color = MaterialTheme.colorScheme.primary.copy(alpha = 0.06f)
) {
    Canvas(modifier = modifier.fillMaxSize()) {
        val cellSize = 110.dp.toPx()
        val cols = (size.width / cellSize).toInt() + 2
        val rows = (size.height / cellSize).toInt() + 2
        val stroke = Stroke(width = 1.dp.toPx())

        for (r in 0..rows) {
            for (c in 0..cols) {
                val cx = c * cellSize
                val cy = r * cellSize
                val sq = cellSize * 0.44f
                val topLeft = Offset(cx - sq / 2f, cy - sq / 2f)
                val rectSize = Size(sq, sq)

                drawRect(
                    color = lineColor,
                    topLeft = topLeft,
                    size = rectSize,
                    style = stroke
                )
                rotate(degrees = 45f, pivot = Offset(cx, cy)) {
                    drawRect(
                        color = lineColor,
                        topLeft = topLeft,
                        size = rectSize,
                        style = stroke
                    )
                }
                drawCircle(
                    color = lineColor,
                    radius = cellSize * 0.11f,
                    center = Offset(cx, cy),
                    style = stroke
                )
            }
        }
    }
}

@Composable
fun AuthenticityBadge(
    label: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = MaterialTheme.colorScheme.secondaryContainer,
        contentColor = MaterialTheme.colorScheme.onSecondaryContainer
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.Verified,
                contentDescription = null,
                modifier = Modifier.size(14.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall
            )
        }
    }
}

@Composable
fun CategoryBadgePill(
    code: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(34.dp)
            .background(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = RoundedCornerShape(10.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = code,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
    }
}
