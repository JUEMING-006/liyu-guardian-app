package com.liyu.guardian.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * 液态玻璃卡片组件（模仿 Apple Liquid Glass）
 *
 * 视觉效果（全部通过 drawWithContent 在 clip 之后绘制，圆角完美）：
 *
 * **空闲态动态效果**：
 * 1. 镜面高光漂移 — 光源缓慢旋转，径向高光在表面移动（12s 周期）
 * 2. 呼吸 — 玻璃底色透明度极缓脉动 ±1.5%（4s 周期）
 * 3. 微光扫过 — 低透明度光带横扫表面（7s 周期）
 * 4. 方向性顶部高光 — 顶部亮、底部暗，模拟来自上方的光源
 *
 * **按压态效果**：
 * 5. 弹簧缩放 0.96 — 物理回弹手感
 * 6. 阴影压缩 8→2 — "按入"表面
 * 7. 闪光叠层 — 白色 overlay 8% alpha，按压瞬间闪现
 * 8. 触点径向辉光 — 跟随手指位置的白色径向渐变 18% alpha
 * 9. 边缘光增强 — rim light 从 6% 增至 20%，顶部最亮
 *
 * @param containerColor 玻璃底色
 * @param alpha 基础透明度（0~1）
 * @param onClick 点击回调，非 null 时启用按压效果
 */
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    shape: Shape = MaterialTheme.shapes.medium,
    containerColor: Color = MaterialTheme.colorScheme.surface,
    alpha: Float = 0.88f,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit,
) {
    val cs = MaterialTheme.colorScheme
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val pressable = onClick != null

    // 触点位置追踪
    var pressPosition by remember { mutableStateOf(Offset.Zero) }
    LaunchedEffect(interactionSource) {
        interactionSource.interactions.collect { interaction ->
            if (interaction is PressInteraction.Press) {
                pressPosition = interaction.pressPosition
            }
        }
    }

    // ── 无限动画 ──
    val infiniteTransition = rememberInfiniteTransition(label = "glass")

    // 微光扫过进度（0→1，7s 周期）
    val shimmerProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(7000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "shimmer",
    )

    // 呼吸相位（0→1，4s 周期）
    val breathProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(4000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "breath",
    )

    // 光源旋转角度（0→360°，12s 周期）
    val lightAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(12000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "lightAngle",
    )

    // ── 按压动画 ──
    val scale by animateFloatAsState(
        targetValue = if (isPressed && pressable) 0.96f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium,
        ),
        label = "glassScale",
    )

    val pressAmount by animateFloatAsState(
        targetValue = if (isPressed && pressable) 1f else 0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = Spring.StiffnessHigh,
        ),
        label = "glassPress",
    )

    val shadowElevation by animateFloatAsState(
        targetValue = if (isPressed && pressable) 2f else 8f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = Spring.StiffnessMedium,
        ),
        label = "glassShadow",
    )

    val clickModifier = if (pressable) {
        Modifier.clickable(
            interactionSource = interactionSource,
            indication = null,
            onClick = onClick!!,
        )
    } else {
        Modifier
    }

    Box(
        modifier = modifier
            .then(clickModifier)
            .clip(shape)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
                this.shadowElevation = shadowElevation
            }
            .drawWithContent {
                // ── 计算动画值（依赖 size） ──
                val lightRad = lightAngle * PI.toFloat() / 180f
                val specCenterX = size.width * (0.5f + cos(lightRad) * 0.2f)
                val specCenterY = size.height * (0.3f + sin(lightRad) * 0.15f)
                val shimmerX = shimmerProgress * 1.5f - 0.25f
                val breathDelta = sin(breathProgress * 2f * PI.toFloat()) * 0.015f
                val currentAlpha = (alpha + breathDelta).coerceIn(0f, 1f)
                val rimAlpha = 0.06f + pressAmount * 0.14f

                // ── 1. 玻璃底色（带呼吸） ──
                drawRect(containerColor.copy(alpha = currentAlpha))

                // ── 2. 镜面高光（漂移径向渐变） ──
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.07f + pressAmount * 0.06f),
                            Color.Transparent,
                        ),
                        center = Offset(specCenterX, specCenterY),
                        radius = size.maxDimension * 0.55f,
                    ),
                )

                // ── 3. 顶部方向性高光 ──
                drawRect(
                    brush = Brush.verticalGradient(
                        colorStops = arrayOf(
                            0f to Color.White.copy(alpha = 0.05f + pressAmount * 0.04f),
                            0.25f to Color.Transparent,
                        ),
                    ),
                )

                // ── 4. 微光扫过 ──
                if (shimmerX in -0.3f..1.3f) {
                    drawRect(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.White.copy(alpha = 0.035f),
                                Color.Transparent,
                            ),
                            start = Offset(size.width * shimmerX, 0f),
                            end = Offset(size.width * (shimmerX + 0.25f), size.height),
                        ),
                    )
                }

                // ── 5. 底部阴影渐变 ──
                drawRect(
                    brush = Brush.verticalGradient(
                        colorStops = arrayOf(
                            0.8f to Color.Transparent,
                            1f to cs.onSurface.copy(alpha = 0.04f),
                        ),
                    ),
                )

                // ── 内容 ──
                drawContent()

                // ── 6. 按压闪光 ──
                if (pressAmount > 0.01f) {
                    drawRect(Color.White.copy(alpha = pressAmount * 0.08f))
                }

                // ── 7. 触点径向辉光 ──
                if (pressAmount > 0.01f && pressPosition != Offset.Zero) {
                    drawRect(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                Color.White.copy(alpha = pressAmount * 0.18f),
                                Color.Transparent,
                            ),
                            center = pressPosition,
                            radius = size.minDimension * 0.6f,
                        ),
                    )
                }

                // ── 8. 方向性边缘光（顶部最亮，底部最暗） ──
                val outline = shape.createOutline(size, layoutDirection, this)
                drawOutline(
                    outline = outline,
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = rimAlpha * 1.5f),
                            Color.White.copy(alpha = rimAlpha * 0.8f),
                            Color.White.copy(alpha = rimAlpha * 0.3f),
                        ),
                    ),
                    style = Stroke(width = 1.dp.toPx()),
                )
            },
    ) {
        content()
    }
}

/**
 * 玻璃顶部栏背景色
 */
@Composable
fun glassTopBarColor(): Color {
    return MaterialTheme.colorScheme.surface.copy(alpha = 0.92f)
}

/**
 * 玻璃底部导航栏背景色
 */
@Composable
fun glassNavBarColor(): Color {
    return MaterialTheme.colorScheme.surface.copy(alpha = 0.94f)
}
