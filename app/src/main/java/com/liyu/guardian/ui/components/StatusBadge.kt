package com.liyu.guardian.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.liyu.guardian.data.model.SafetyStatus
import com.liyu.guardian.ui.theme.Dimens
import com.liyu.guardian.ui.theme.MotionSpecs

/**
 * 安全状态徽章
 *
 * 安全区内：tertiary 色系（绿） + CheckCircle 图标
 * 已超出安全区域：error 色系（红） + Warning 图标
 *
 * 规范化：
 * - 使用 M3 Surface 组件替代手动 Row+background
 * - 颜色全部取自 MaterialTheme.colorScheme，支持深色模式
 * - 图标改用 Outlined 线性风格，更现代清爽
 * - 间距统一使用 Dimens 令牌
 */
@Composable
fun StatusBadge(
    status: SafetyStatus,
    modifier: Modifier = Modifier,
) {
    val isSafe = status.isSafe

    val bgColor by animateColorAsState(
        targetValue = if (isSafe) MaterialTheme.colorScheme.tertiaryContainer
        else MaterialTheme.colorScheme.errorContainer,
        animationSpec = MotionSpecs.standardTween(),
        label = "badgeBg",
    )
    val fgColor by animateColorAsState(
        targetValue = if (isSafe) MaterialTheme.colorScheme.tertiary
        else MaterialTheme.colorScheme.error,
        animationSpec = MotionSpecs.standardTween(),
        label = "badgeFg",
    )

    Surface(
        modifier = modifier.animateContentSize(animationSpec = MotionSpecs.standardTween()),
        shape = CircleShape,
        color = bgColor,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.06f)),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = Dimens.md, vertical = Dimens.sm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = if (isSafe) Icons.Outlined.CheckCircle else Icons.Outlined.Warning,
                contentDescription = null,
                tint = fgColor,
                modifier = Modifier.size(Dimens.iconSmall),
            )
            Spacer(Modifier.width(Dimens.sm))
            Text(
                text = status.displayText,
                color = fgColor,
                style = MaterialTheme.typography.labelLarge,
            )
        }
    }
}
