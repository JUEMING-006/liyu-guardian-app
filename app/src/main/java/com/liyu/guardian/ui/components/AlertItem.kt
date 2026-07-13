package com.liyu.guardian.ui.components

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import com.liyu.guardian.data.model.AlertLevel
import com.liyu.guardian.data.model.AlertRecord
import com.liyu.guardian.ui.theme.Dimens
import com.liyu.guardian.ui.theme.MotionSpecs

/**
 * 预警记录条目
 *
 * 根据预警级别显示不同颜色：
 * - CRITICAL（高危）：error / errorContainer
 * - WARNING（提醒）：secondary / secondaryContainer
 * - INFO（信息）：primary / primaryContainer
 *
 * 规范化：
 * - 颜色全部取自 MaterialTheme.colorScheme
 * - 圆角使用 MaterialTheme.shapes.medium（16dp）
 * - 间距统一使用 Dimens 令牌
 * - 图标改用 Outlined 线性风格
 */
@Composable
fun AlertItem(
    record: AlertRecord,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
) {
    val (bgColor, accentColor) = alertStyle(record.level)

    GlassCard(
        modifier = modifier
            .fillMaxWidth()
            .animateContentSize(animationSpec = MotionSpecs.standardTween()),
        shape = MaterialTheme.shapes.medium,
        containerColor = bgColor,
        alpha = 0.8f,
        onClick = onClick,
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            // 左侧色条（全高，由 Card 自动裁剪左侧圆角）
            Box(
                modifier = Modifier
                    .width(Dimens.alertBarWidth)
                    .fillMaxHeight()
                    .background(accentColor),
            )
            // 内容区
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(Dimens.cardPaddingSmall),
            ) {
                // 时间
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Outlined.Schedule,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(Dimens.iconSmall),
                    )
                    Spacer(Modifier.width(Dimens.xs))
                    Text(
                        text = record.timeText,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Spacer(Modifier.size(Dimens.xs))
                // 标题
                Text(
                    text = record.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = accentColor,
                )
                Spacer(Modifier.size(Dimens.xs))
                // 详情
                Text(
                    text = record.detail,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        }
    }
}

private data class AlertStyle(
    val bgColor: Color,
    val accentColor: Color,
)

@Composable
private fun alertStyle(level: AlertLevel): AlertStyle {
    val cs = MaterialTheme.colorScheme
    return when (level) {
        AlertLevel.CRITICAL -> AlertStyle(
            bgColor = cs.errorContainer,
            accentColor = cs.error,
        )
        AlertLevel.WARNING -> AlertStyle(
            bgColor = cs.secondaryContainer,
            accentColor = cs.secondary,
        )
        AlertLevel.INFO -> AlertStyle(
            bgColor = cs.primaryContainer,
            accentColor = cs.primary,
        )
    }
}
