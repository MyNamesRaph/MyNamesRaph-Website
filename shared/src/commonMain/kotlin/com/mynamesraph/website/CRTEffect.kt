package com.mynamesraph.website

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.toRect
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.graphics.withSaveLayer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlin.random.Random

// Adapted from https://www.sinasamaki.com/creating-a-crt-screen-effect-in-jetpack-compose/

@Composable
@Preview
fun CRTBox(
    modifier: Modifier = Modifier,
    flickerDelay: Int = 32,
    xSize: Float = 10f,
    ySize: Float = 10f,
    content: @Composable () -> Unit = {},
) {
    val graphicsLayer = rememberGraphicsLayer()

    Box(
        modifier = modifier
            .graphicsLayer {
            }
    ) {
        Box(Modifier.drawWithContent {
            graphicsLayer.record { this@drawWithContent.drawContent() }
        }) {
            content()
        }

        val blurLayers = remember {
            listOf(
                //Triple(5.dp, .3f, 1.02f to 1.03f),
                Triple(0.dp, .8f, 1f to 1f),
                Triple(1.dp, .9f, 1f to 1f),
                Triple(10.dp, .6f, 1.001f to 1f),
                Triple(40.dp, .7f, 1f to 1f),
            )
        }

        blurLayers.forEach { (blur, alpha, scale) ->
            Box(
                Modifier
                    .matchParentSize()
                    .blur(blur, BlurredEdgeTreatment.Unbounded)
                    .graphicsLayer {
                        scaleX = scale.first
                        scaleY = scale.second
                        this.alpha = alpha
                    }
                    .drawBehind {
                        layer {
                            drawLayer(graphicsLayer)
                            drawScanLines(
                                alpha = 0.1f,
                                xSize = xSize,
                                ySize = ySize,
                                blendMode = BlendMode.DstOut,
                            )
                        }
                    }
            )
        }
    }}

private fun DrawScope.layer(
    bounds: Rect = size.toRect(),
    block: DrawScope.() -> Unit
) =
    drawIntoCanvas { canvas ->
        canvas.withSaveLayer(
            bounds = bounds,
            paint = Paint(),
        ) { block() }
    }

private fun DrawScope.drawScanLines(
    alpha: Float,
    xSize: Float,
    ySize: Float,
    blendMode: BlendMode
) {
    val color = Color(255,255,255,200)
    if (ySize != 0f) {
        drawRect(
            brush = Brush.verticalGradient(
                0f to color,
                0.4f to color,
                0.4f to Color.Transparent,
                1f to Color.Transparent,
                tileMode = TileMode.Repeated,
                startY = 0f,
                endY = ySize,
            ),
            blendMode = blendMode
        )
    }

    if (xSize != 0f) {
        drawRect(
            brush = Brush.horizontalGradient(
                0f to color,
                0.1f to color,
                0.1f to Color.Transparent,
                1f to Color.Transparent,
                tileMode = TileMode.Repeated,
                startX = 0f,
                endX = xSize,
            ),
            blendMode = blendMode
        )
    }
}