package com.liyu.guardian.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.liyu.guardian.ui.theme.Dimens
import com.liyu.guardian.ui.theme.MotionSpecs

/**
 * 滚动感知渐变透明顶栏
 *
 * 替代 Scaffold+TopAppBar 的浮层顶栏，解决 edge-to-edge 下的顶部空白问题。
 *
 * 效果：
 * - 未滚动时半透明（alpha 0.5），可隐约看到内容
 * - 滚动时渐变加深（alpha 0.88），保证标题可读性
 * - 底部渐变到完全透明，内容滚动时"消失"在顶栏中
 *
 * @param scrollState 滚动状态，驱动透明度动画
 * @param content 顶栏内容（标题/个人信息卡等）
 * @param fadeHeight 底部渐变 fade 区域高度
 */
@Composable
fun ScrollAwareGradientTopBar(
    scrollState: ScrollState,
    modifier: Modifier = Modifier,
    fadeHeight: Dp = 20.dp,
    content: @Composable RowScope.() -> Unit,
) {
    val cs = MaterialTheme.colorScheme
    val isScrolled = scrollState.value > 0
    val baseAlpha by animateFloatAsState(
        targetValue = if (isScrolled) 0.88f else 0.5f,
        animationSpec = MotionSpecs.standardTween(),
        label = "topBarAlpha",
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .drawBehind {
                drawRect(
                    brush = Brush.verticalGradient(
                        colorStops = arrayOf(
                            0f to cs.surface.copy(alpha = baseAlpha),
                            0.65f to cs.surface.copy(alpha = baseAlpha * 0.7f),
                            1f to Color.Transparent,
                        ),
                    ),
                )
            },
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(Dimens.gradientTopBarHeight)
                .padding(horizontal = Dimens.screenHorizontal),
            verticalAlignment = Alignment.CenterVertically,
            content = content,
        )
        // 底部渐变 fade 区域，让滚动内容"消失"在顶栏中
        Spacer(Modifier.height(fadeHeight))
    }
}
