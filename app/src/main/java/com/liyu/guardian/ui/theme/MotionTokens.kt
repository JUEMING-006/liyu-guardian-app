package com.liyu.guardian.ui.theme

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset

/**
 * Material Design 3 Motion Tokens
 *
 * 依据 Material Design 3 官方 motion 规范定义动画时长与缓动曲线。
 * 参考：https://m3.material.io/styles/motion/easing-and-duration
 *
 * MD3 将动画分为四个时长等级：
 * - Short 1-4：50ms-200ms，用于小幅元素变化（状态切换、波纹）
 * - Medium 1-4：250ms-400ms，用于中等元素变化（卡片展开、列表项动画）
 * - Long 1-4：450ms-550ms，用于大幅元素变化（页面过渡、全屏展开）
 *
 * MD3 定义三组标准缓动曲线：
 * - Emphasized：主过渡曲线，用于大部分场景
 * - Emphasized Decelerate：进入动画（元素出现）
 * - Emphasized Accelerate：退出动画（元素消失）
 */
object MotionTokens {

    // ===== Duration（毫秒） =====
    /** 小幅变化快：50ms */
    const val DurationShort1 = 50

    /** 小幅变化：100ms */
    const val DurationShort2 = 100

    /** 小幅变化慢：150ms */
    const val DurationShort3 = 150

    /** 小幅变化最慢：200ms */
    const val DurationShort4 = 200

    /** 中等变化快：250ms */
    const val DurationMedium1 = 250

    /** 中等变化：300ms — 推荐用于大部分状态切换 */
    const val DurationMedium2 = 300

    /** 中等变化慢：350ms */
    const val DurationMedium3 = 350

    /** 中等变化最慢：400ms */
    const val DurationMedium4 = 400

    /** 大幅变化快：450ms */
    const val DurationLong1 = 450

    /** 大幅变化：500ms — 推荐用于页面过渡 */
    const val DurationLong2 = 500

    // ===== Easing Curves =====

    /**
     * Emphasized 缓动曲线（标准）
     *
     * 用于大部分过渡场景，具有自然的加速减速感。
     * cubic-bezier(0.2, 0.0, 0, 1.0)
     */
    val EasingEmphasized: Easing = CubicBezierEasing(0.2f, 0.0f, 0f, 1.0f)

    /**
     * Emphasized Decelerate 缓动曲线（进入）
     *
     * 用于元素进入场景，快速启动后缓慢减速。
     * cubic-bezier(0.05, 0.7, 0.1, 1.0)
     */
    val EasingEmphasizedDecelerate: Easing = CubicBezierEasing(0.05f, 0.7f, 0.1f, 1.0f)

    /**
     * Emphasized Accelerate 缓动曲线（退出）
     *
     * 用于元素离开场景，缓慢启动后快速加速。
     * cubic-bezier(0.3, 0.0, 0.8, 0.15)
     */
    val EasingEmphasizedAccelerate: Easing = CubicBezierEasing(0.3f, 0.0f, 0.8f, 0.15f)

    /**
     * Linear 缓动曲线
     *
     * 用于连续循环动画（如脉动、进度条）。
     */
    val EasingLinear: Easing = CubicBezierEasing(0.0f, 0.0f, 1.0f, 1.0f)
}

/**
 * 动画规格工厂
 *
 * 将 MD3 Motion Tokens 转换为 Compose 可用的 AnimationSpec，
 * 统一管理动画参数，避免在各处硬编码。
 */
object MotionSpecs {

    /** 标准状态切换（颜色/透明度）：Medium2 + Emphasized */
    fun <T> standardTween() = tween<T>(
        durationMillis = MotionTokens.DurationMedium2,
        easing = MotionTokens.EasingEmphasized,
    )

    /** 进入动画：Medium2 + Decelerate */
    fun <T> enterTween() = tween<T>(
        durationMillis = MotionTokens.DurationMedium2,
        easing = MotionTokens.EasingEmphasizedDecelerate,
    )

    /** 退出动画：Medium2 + Accelerate */
    fun <T> exitTween() = tween<T>(
        durationMillis = MotionTokens.DurationMedium2,
        easing = MotionTokens.EasingEmphasizedAccelerate,
    )

    /** 快速反馈（按钮按压/波纹）：Short3 + Emphasized */
    fun <T> quickTween() = tween<T>(
        durationMillis = MotionTokens.DurationShort3,
        easing = MotionTokens.EasingEmphasized,
    )

    /** 页面过渡：Long2 + Emphasized */
    fun <T> pageTransitionTween() = tween<T>(
        durationMillis = MotionTokens.DurationLong2,
        easing = MotionTokens.EasingEmphasized,
    )

    /** 标准弹簧动画（用于位移/缩放等物理运动） */
    fun <T> standardSpring(
        dampingRatio: Float = Spring.DampingRatioMediumBouncy,
        stiffness: Float = Spring.StiffnessMediumLow,
    ) = spring<T>(
        dampingRatio = dampingRatio,
        stiffness = stiffness,
    )

    /** 低弹跳弹簧（用于颜色/大小平滑过渡） */
    fun <T> gentleSpring() = spring<T>(
        dampingRatio = Spring.DampingRatioLowBouncy,
        stiffness = Spring.StiffnessLow,
    )

    /** 无弹跳弹簧（用于需要精确停止的动画） */
    fun <T> noBouncySpring() = spring<T>(
        dampingRatio = Spring.DampingRatioNoBouncy,
        stiffness = Spring.StiffnessMedium,
    )
}
