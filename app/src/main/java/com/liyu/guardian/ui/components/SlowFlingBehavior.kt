package com.liyu.guardian.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FloatExponentialDecaySpec
import androidx.compose.animation.core.generateDecayAnimationSpec
import androidx.compose.foundation.gestures.FlingBehavior
import androidx.compose.foundation.gestures.ScrollScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember

/**
 * 慢速 fling 行为
 *
 * 使用更高的摩擦系数（frictionMultiplier = 2f）使滚动更快减速，
 * 滑动手感更柔和、更可控，避免内容短时滑动过快的问题。
 */
@Composable
fun rememberSlowFlingBehavior(): FlingBehavior {
    return remember {
        val decaySpec = FloatExponentialDecaySpec(frictionMultiplier = 2f)
            .generateDecayAnimationSpec<Float>()
        object : FlingBehavior {
            override suspend fun ScrollScope.performFling(initialVelocity: Float): Float {
                if (initialVelocity == 0f) return 0f
                val animatable = Animatable(0f)
                var lastValue = 0f
                animatable.animateDecay(
                    initialVelocity = initialVelocity,
                    animationSpec = decaySpec,
                ) {
                    val delta = value - lastValue
                    lastValue = value
                    scrollBy(delta)
                }
                return animatable.velocity
            }
        }
    }
}
