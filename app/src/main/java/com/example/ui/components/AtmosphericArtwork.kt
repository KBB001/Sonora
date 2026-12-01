package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.SubcomposeAsyncImage
import kotlin.math.abs

enum class AtmosphericScene {
    CITY_SKYLINE_AMBER,
    MISTY_PEAKS_EMERALD,
    STAGE_SPOTLIGHTS_VIOLET,
    OCEAN_HORIZON_TEAL
}

fun atmosphericSceneForKey(key: String?): AtmosphericScene {
    if (key.isNullOrBlank()) return AtmosphericScene.MISTY_PEAKS_EMERALD
    val idx = abs(key.hashCode()) % AtmosphericScene.entries.size
    return AtmosphericScene.entries[idx]
}

@Composable
fun AtmosphericArtworkCanvas(
    scene: AtmosphericScene,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        when (scene) {
            AtmosphericScene.CITY_SKYLINE_AMBER -> {
                drawRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF472B17),
                            Color(0xFF6B3E1D),
                            Color(0xFF281910),
                            Color(0xFF0A0B0D)
                        )
                    )
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0x88F9A84D), Color.Transparent),
                        center = Offset(w * 0.72f, h * 0.28f),
                        radius = w * 0.48f
                    ),
                    center = Offset(w * 0.72f, h * 0.28f),
                    radius = w * 0.48f
                )
                drawCircle(
                    color = Color(0xFFFFD8A6).copy(alpha = 0.85f),
                    radius = (w.coerceAtMost(h)) * 0.06f,
                    center = Offset(w * 0.72f, h * 0.28f)
                )

                val buildingWidths = floatArrayOf(0.09f, 0.11f, 0.08f, 0.13f, 0.10f, 0.14f, 0.09f, 0.12f, 0.14f)
                val buildingHeights = floatArrayOf(0.32f, 0.46f, 0.36f, 0.56f, 0.42f, 0.60f, 0.38f, 0.48f, 0.34f)
                var curX = 0f
                for (i in buildingWidths.indices) {
                    val bw = w * buildingWidths[i]
                    val bh = h * buildingHeights[i]
                    val topY = h - bh
                    drawRect(
                        color = Color(0xFF141112).copy(alpha = 0.88f),
                        topLeft = Offset(curX, topY),
                        size = androidx.compose.ui.geometry.Size(bw * 0.92f, bh)
                    )
                    if (i % 2 == 1) {
                        val winSize = (bw * 0.14f).coerceAtLeast(2.5f)
                        drawRect(
                            color = Color(0xFFFFC178).copy(alpha = 0.26f),
                            topLeft = Offset(curX + bw * 0.28f, topY + bh * 0.16f),
                            size = androidx.compose.ui.geometry.Size(winSize, winSize)
                        )
                        drawRect(
                            color = Color(0xFFFFC178).copy(alpha = 0.18f),
                            topLeft = Offset(curX + bw * 0.54f, topY + bh * 0.28f),
                            size = androidx.compose.ui.geometry.Size(winSize, winSize)
                        )
                    }
                    curX += bw
                }
            }

            AtmosphericScene.MISTY_PEAKS_EMERALD -> {
                drawRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF162C28),
                            Color(0xFF244940),
                            Color(0xFF112622),
                            Color(0xFF0A0D0E)
                        )
                    )
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0x587CF5C7), Color.Transparent),
                        center = Offset(w * 0.62f, h * 0.28f),
                        radius = w * 0.45f
                    ),
                    center = Offset(w * 0.62f, h * 0.28f),
                    radius = w * 0.45f
                )
                drawCircle(
                    color = Color(0xFFE7FFF4).copy(alpha = 0.92f),
                    radius = (w.coerceAtMost(h)) * 0.068f,
                    center = Offset(w * 0.62f, h * 0.28f)
                )

                val backPeaks = Path().apply {
                    moveTo(0f, h)
                    lineTo(0f, h * 0.68f)
                    lineTo(w * 0.24f, h * 0.48f)
                    lineTo(w * 0.48f, h * 0.64f)
                    lineTo(w * 0.74f, h * 0.44f)
                    lineTo(w, h * 0.62f)
                    lineTo(w, h)
                    close()
                }
                drawPath(backPeaks, color = Color(0xFF0F201D).copy(alpha = 0.85f))

                // Subtle valley mist layer
                drawRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color(0x28A7F9CB),
                            Color.Transparent
                        ),
                        startY = h * 0.50f,
                        endY = h * 0.72f
                    )
                )

                val frontPeaks = Path().apply {
                    moveTo(0f, h)
                    lineTo(0f, h * 0.78f)
                    lineTo(w * 0.18f, h * 0.66f)
                    lineTo(w * 0.42f, h * 0.76f)
                    lineTo(w * 0.68f, h * 0.58f)
                    lineTo(w * 0.90f, h * 0.74f)
                    lineTo(w, h * 0.68f)
                    lineTo(w, h)
                    close()
                }
                drawPath(frontPeaks, color = Color(0xFF091211).copy(alpha = 0.94f))

                // Subtle floating note watermark
                val noteRadius = (w.coerceAtMost(h)) * 0.025f
                drawCircle(
                    color = Color.White.copy(alpha = 0.14f),
                    radius = noteRadius,
                    center = Offset(w * 0.47f, h * 0.54f)
                )
                drawLine(
                    color = Color.White.copy(alpha = 0.14f),
                    start = Offset(w * 0.47f + noteRadius * 0.8f, h * 0.54f),
                    end = Offset(w * 0.47f + noteRadius * 0.8f, h * 0.47f),
                    strokeWidth = (noteRadius * 0.45f).coerceAtLeast(1.5f),
                    cap = StrokeCap.Round
                )
            }

            AtmosphericScene.STAGE_SPOTLIGHTS_VIOLET -> {
                drawRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF3E2654),
                            Color(0xFF28193B),
                            Color(0xFF130E1D),
                            Color(0xFF090A0D)
                        )
                    )
                )

                val beamLeft = Path().apply {
                    moveTo(w * 0.28f, 0f)
                    lineTo(w * 0.02f, h * 0.88f)
                    lineTo(w * 0.46f, h * 0.88f)
                    close()
                }
                drawPath(
                    beamLeft,
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0x55D49EFF), Color(0x05D49EFF))
                    )
                )

                val beamRight = Path().apply {
                    moveTo(w * 0.76f, 0f)
                    lineTo(w * 0.44f, h * 0.88f)
                    lineTo(w * 0.95f, h * 0.88f)
                    close()
                }
                drawPath(
                    beamRight,
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0x457AF3C9), Color(0x057AF3C9))
                    )
                )

                drawCircle(
                    color = Color(0xFFF3E2FF).copy(alpha = 0.82f),
                    radius = (w.coerceAtMost(h)) * 0.045f,
                    center = Offset(w * 0.28f, h * 0.14f)
                )
                drawCircle(
                    color = Color(0xFFD1FFE9).copy(alpha = 0.76f),
                    radius = (w.coerceAtMost(h)) * 0.045f,
                    center = Offset(w * 0.76f, h * 0.16f)
                )
                drawCircle(
                    color = Color(0xFFFFD8A6).copy(alpha = 0.25f),
                    radius = (w.coerceAtMost(h)) * 0.06f,
                    center = Offset(w * 0.56f, h * 0.36f)
                )
                drawCircle(
                    color = Color(0xFFD49EFF).copy(alpha = 0.22f),
                    radius = (w.coerceAtMost(h)) * 0.05f,
                    center = Offset(w * 0.42f, h * 0.48f)
                )

                val crowd = Path().apply {
                    moveTo(0f, h)
                    lineTo(0f, h * 0.82f)
                    val steps = 14
                    for (i in 1..steps) {
                        val x = w * (i.toFloat() / steps)
                        val bump = if (i % 2 == 0) h * 0.76f else h * 0.83f
                        lineTo(x, bump)
                    }
                    lineTo(w, h)
                    close()
                }
                drawPath(crowd, color = Color(0xFF08080C).copy(alpha = 0.92f))
            }

            AtmosphericScene.OCEAN_HORIZON_TEAL -> {
                drawRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF102A38),
                            Color(0xFF1B4558),
                            Color(0xFF0E232E),
                            Color(0xFF090C10)
                        )
                    )
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0x6684E8FF), Color.Transparent),
                        center = Offset(w * 0.55f, h * 0.34f),
                        radius = w * 0.45f
                    ),
                    center = Offset(w * 0.55f, h * 0.34f),
                    radius = w * 0.45f
                )
                drawCircle(
                    color = Color(0xFFDDF7FF).copy(alpha = 0.88f),
                    radius = (w.coerceAtMost(h)) * 0.065f,
                    center = Offset(w * 0.55f, h * 0.34f)
                )

                drawRect(
                    color = Color(0xFF09161E).copy(alpha = 0.88f),
                    topLeft = Offset(0f, h * 0.62f),
                    size = androidx.compose.ui.geometry.Size(w, h * 0.38f)
                )
                drawRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0x2884E8FF), Color.Transparent),
                        startY = h * 0.58f,
                        endY = h * 0.68f
                    )
                )
                for (row in 0..4) {
                    val y = h * (0.68f + row * 0.065f)
                    val halfSpan = w * (0.16f - row * 0.02f)
                    drawLine(
                        color = Color(0x488BE8FF),
                        start = Offset(w * 0.55f - halfSpan, y),
                        end = Offset(w * 0.55f + halfSpan, y),
                        strokeWidth = 2.5f,
                        cap = StrokeCap.Round
                    )
                }
            }
        }
    }
}

@Composable
fun AtmosphericArtworkBox(
    scene: AtmosphericScene,
    modifier: Modifier = Modifier,
    bottomDarkOverlay: Boolean = true,
    content: @Composable BoxScope.() -> Unit = {}
) {
    Box(modifier = modifier) {
        AtmosphericArtworkCanvas(
            scene = scene,
            modifier = Modifier.fillMaxSize()
        )
        if (bottomDarkOverlay) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0x18000000),
                                Color(0x5508090A),
                                Color(0xE008090A)
                            )
                        )
                    )
            )
        }
        content()
    }
}

@Composable
fun SonoraArtworkImage(
    model: Any?,
    contentDescription: String?,
    fallbackKey: String? = null,
    fallbackScene: AtmosphericScene? = null,
    modifier: Modifier = Modifier
) {
    val scene = remember(fallbackKey, fallbackScene) {
        fallbackScene ?: atmosphericSceneForKey(fallbackKey)
    }

    if (model == null || (model is String && model.isBlank())) {
        AtmosphericArtworkCanvas(
            scene = scene,
            modifier = modifier
        )
    } else {
        SubcomposeAsyncImage(
            model = model,
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            loading = {
                AtmosphericArtworkCanvas(
                    scene = scene,
                    modifier = Modifier.fillMaxSize()
                )
            },
            error = {
                AtmosphericArtworkCanvas(
                    scene = scene,
                    modifier = Modifier.fillMaxSize()
                )
            },
            modifier = modifier
        )
    }
}

@Composable
fun ArtworkCornerBadge(
    text: String,
    modifier: Modifier = Modifier,
    containerColor: Color = Color(0xB8111317),
    contentColor: Color = Color(0xFFF5F7FA)
) {
    Surface(
        shape = RoundedCornerShape(6.dp),
        color = containerColor,
        modifier = modifier
    ) {
        Text(
            text = text.uppercase(),
            style = MaterialTheme.typography.labelSmall.copy(
                fontSize = 9.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.6.sp
            ),
            color = contentColor,
            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
        )
    }
}
