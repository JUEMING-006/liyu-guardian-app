package com.liyu.guardian.ui.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.graphics.graphicsLayer

/**
 * 液态玻璃按压修饰符（简化版）
 *
 * 仅处理物理按压反馈（缩放 + 阴影压缩），不含 AGSL 折射。
 * 玻璃的视觉效果（镜面高光、边缘光、呼吸动画等）由 [GlassCard] 的 drawWithContent 统一处理，
 * 这样所有绘制都在 clip 之后，圆角完美无破损。
 *
 * 适用于非 GlassCard 的可点击元素（如 SettingsItemRow、SwitcherAvatar）。
 *
 * @param interactionSource 按压交互源（与 clickable 共享）
 * @param enabled 是否启用
 * @param pressedScale 按压时的缩放比例
 */
fun Modifier.liquidGlassPress(
    interactionSource: InteractionSource,
    enabled: Boolean = true,
    pressedScale: Float = 0.96f,
): Modifier = composed {
    if (!enabled) return@composed this

    val isPressed by interactionSource.collectIsPressedAsState()

    val scale by animateFloatAsState(
        targetValue = if (isPressed) pressedScale else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium,
        ),
        label = "glassPressScale",
    )

    val shadowElevation by animateFloatAsState(
        targetValue = if (isPressed) 2f else 6f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = Spring.StiffnessMedium,
        ),
        label = "glassPressShadow",
    )

    this.graphicsLayer {
        scaleX = scale
        scaleY = scale
        this.shadowElevation = shadowElevation
    }
}
