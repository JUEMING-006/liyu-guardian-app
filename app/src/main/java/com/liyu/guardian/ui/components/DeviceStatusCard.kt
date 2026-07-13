package com.liyu.guardian.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BatteryFull
import androidx.compose.material.icons.outlined.Watch
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.liyu.guardian.data.model.DeviceInfo
import com.liyu.guardian.ui.theme.Dimens
import com.liyu.guardian.ui.theme.MotionSpecs

/**
 * 设备状态卡片
 *
 * 展示手环型号、电量进度条、信号、续航、在线状态。
 * 危险态下卡片背景用 animateColorAsState 平滑变色。
 */
@Composable
fun DeviceStatusCard(
    device: DeviceInfo,
    isDanger: Boolean,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
) {
    val cs = MaterialTheme.colorScheme

    val containerColor by animateColorAsState(
        targetValue = if (isDanger) cs.errorContainer else cs.tertiaryContainer,
        animationSpec = MotionSpecs.standardTween(),
        label = "deviceContainerColor",
    )
    val accentColor by animateColorAsState(
        targetValue = if (isDanger) cs.error else cs.tertiary,
        animationSpec = MotionSpecs.standardTween(),
        label = "deviceAccentColor",
    )

    GlassCard(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        containerColor = containerColor,
        alpha = 0.88f,
        onClick = onClick,
    ) {
        Row(
            modifier = Modifier.padding(Dimens.md + Dimens.xs),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(cs.surface),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Outlined.Watch,
                    contentDescription = null,
                    tint = accentColor,
                    modifier = Modifier.size(Dimens.iconLarge),
                )
            }
            Spacer(Modifier.width(Dimens.md))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = device.model,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                )
                Text(
                    text = "续航剩余 ${device.standbyDays} 天 · 信号良好",
                    style = MaterialTheme.typography.bodySmall,
                    color = cs.onSurfaceVariant,
                )
                Spacer(Modifier.height(Dimens.sm))
                LinearProgressIndicator(
                    progress = { device.batteryLevel / 100f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(Dimens.progressBarHeight)
                        .clip(MaterialTheme.shapes.extraSmall),
                    color = accentColor,
                    trackColor = cs.surfaceVariant,
                )
            }
            Spacer(Modifier.width(Dimens.md))
            Column(horizontalAlignment = Alignment.End) {
                Icon(
                    imageVector = Icons.Outlined.BatteryFull,
                    contentDescription = null,
                    tint = accentColor,
                    modifier = Modifier.size(Dimens.iconLarge),
                )
                Text(
                    text = "${device.batteryLevel}%",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = accentColor,
                )
            }
        }
    }
}
