package com.liyu.guardian.ui.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowRight
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.Devices
import androidx.compose.material.icons.outlined.FamilyRestroom
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.liyu.guardian.R
import com.liyu.guardian.data.mock.MockData
import com.liyu.guardian.ui.components.GlassCard
import com.liyu.guardian.ui.components.ScrollAwareGradientTopBar
import com.liyu.guardian.ui.components.liquidGlassPress
import com.liyu.guardian.ui.components.rememberSlowFlingBehavior
import com.liyu.guardian.ui.navigation.SettingsRoutes
import com.liyu.guardian.ui.theme.Dimens

/**
 * 我的/设置页
 *
 * 规范化：
 * - 所有颜色取自 colorScheme
 * - 圆角使用 MaterialTheme.shapes
 * - 间距使用 Dimens 令牌
 * - 图标使用 Outlined 线性风格
 * - 设置项图标按功能区分颜色（primary/secondary/tertiary/error）
 * - 卡片使用 GlassCard 液态玻璃效果
 * - 设置项可点击进入详情页（占位）
 */
@Composable
fun ProfileScreen(
    onNavigateToSettings: (String) -> Unit,
) {
    val elderly = MockData.elderlyProfile
    val device = MockData.deviceInfoSafe
    val cs = MaterialTheme.colorScheme
    val scrollState = rememberScrollState()

    Box(Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(
                    state = scrollState,
                    flingBehavior = rememberSlowFlingBehavior(),
                )
                .statusBarsPadding()
                .padding(top = Dimens.gradientTopBarHeight)
                .padding(horizontal = Dimens.screenHorizontal)
                .padding(bottom = Dimens.screenVertical),
        ) {
            GuardianInfoCard()
            Spacer(Modifier.height(Dimens.lg))

            ElderlyInfoCard(name = elderly.name, age = elderly.age, note = elderly.conditionNote)
            Spacer(Modifier.height(Dimens.lg))

            DeviceInfoCard(model = device.model, battery = device.batteryLevel, standby = device.standbyDays)
            Spacer(Modifier.height(Dimens.lg))

            SettingsGroup(
                title = "管理",
                items = listOf(
                    SettingsItemData(
                        icon = Icons.Outlined.Person,
                        iconColor = cs.primary,
                        title = stringResource(R.string.profile_account),
                        subtitle = "李女士 · 已实名认证",
                        route = SettingsRoutes.ACCOUNT,
                    ),
                    SettingsItemData(
                        icon = Icons.Outlined.FamilyRestroom,
                        iconColor = cs.tertiary,
                        title = stringResource(R.string.profile_family),
                        subtitle = "1 位老人 · 可添加多位监护人",
                        route = SettingsRoutes.FAMILY,
                    ),
                    SettingsItemData(
                        icon = Icons.Outlined.Devices,
                        iconColor = cs.secondary,
                        title = stringResource(R.string.profile_device),
                        subtitle = "${device.model} · 在线",
                        route = SettingsRoutes.DEVICE,
                    ),
                ),
                onItemClick = onNavigateToSettings,
            )
            Spacer(Modifier.height(Dimens.lg))

            SettingsGroup(
                title = "偏好",
                items = listOf(
                    SettingsItemData(
                        icon = Icons.Outlined.Notifications,
                        iconColor = cs.primary,
                        title = stringResource(R.string.profile_notification),
                        subtitle = "预警推送、震动、铃声",
                        route = SettingsRoutes.NOTIFICATION,
                    ),
                    SettingsItemData(
                        icon = Icons.Outlined.Lock,
                        iconColor = cs.error,
                        title = stringResource(R.string.profile_privacy),
                        subtitle = "定位授权、数据保护",
                        route = SettingsRoutes.PRIVACY,
                    ),
                    SettingsItemData(
                        icon = Icons.Outlined.Info,
                        iconColor = cs.onSurfaceVariant,
                        title = stringResource(R.string.profile_about),
                        subtitle = "版本 1.0.0",
                        route = SettingsRoutes.ABOUT,
                    ),
                ),
                onItemClick = onNavigateToSettings,
            )
            Spacer(Modifier.height(Dimens.screenBottomSpace))
        }

        ScrollAwareGradientTopBar(
            scrollState = scrollState,
            modifier = Modifier.align(Alignment.TopCenter),
        ) {
            Text(
                text = stringResource(R.string.profile_title),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
            )
        }
    }
}

@Composable
private fun GuardianInfoCard() {
    val cs = MaterialTheme.colorScheme
    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        containerColor = cs.surface,
        alpha = 0.88f,
        onClick = { /* 预留：监护人信息详情 */ },
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Dimens.cardPaddingLarge),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(Dimens.avatarMedium)
                    .clip(CircleShape)
                    .background(Brush.linearGradient(listOf(cs.primary, cs.primaryContainer))),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Outlined.AccountCircle,
                    contentDescription = null,
                    tint = cs.onPrimary,
                    modifier = Modifier.size(Dimens.iconXLarge),
                )
            }
            Spacer(Modifier.width(Dimens.lg))
            Column {
                Text(
                    text = "李女士",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold,
                )
                Text(
                    text = "监护人 · 已实名认证",
                    style = MaterialTheme.typography.bodyMedium,
                    color = cs.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun ElderlyInfoCard(name: String, age: Int, note: String) {
    val cs = MaterialTheme.colorScheme
    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        containerColor = cs.surface,
        alpha = 0.88f,
        onClick = { /* 预留：守护对象详情 */ },
    ) {
        Column(modifier = Modifier.padding(Dimens.cardPaddingLarge)) {
            Text(
                text = "守护对象",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
            )
            Spacer(Modifier.height(Dimens.md))
            InfoRow(label = "姓名", value = name)
            Spacer(Modifier.height(Dimens.sm))
            InfoRow(label = "年龄", value = "$age 岁")
            Spacer(Modifier.height(Dimens.sm))
            InfoRow(label = "健康状况", value = note)
        }
    }
}

@Composable
private fun DeviceInfoCard(model: String, battery: Int, standby: Int) {
    val cs = MaterialTheme.colorScheme
    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        containerColor = cs.surface,
        alpha = 0.88f,
        onClick = { /* 预留：设备详情 */ },
    ) {
        Column(modifier = Modifier.padding(Dimens.cardPaddingLarge)) {
            Text(
                text = "设备信息",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
            )
            Spacer(Modifier.height(Dimens.md))
            InfoRow(label = "型号", value = model)
            Spacer(Modifier.height(Dimens.sm))
            InfoRow(label = "电量", value = "$battery%")
            Spacer(Modifier.height(Dimens.sm))
            InfoRow(label = "续航剩余", value = "$standby 天")
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    val cs = MaterialTheme.colorScheme
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = cs.onSurfaceVariant,
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
        )
    }
}

private data class SettingsItemData(
    val icon: ImageVector,
    val iconColor: Color,
    val title: String,
    val subtitle: String,
    val route: String,
)

@Composable
private fun SettingsGroup(
    title: String,
    items: List<SettingsItemData>,
    onItemClick: (String) -> Unit,
) {
    val cs = MaterialTheme.colorScheme
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.SemiBold,
        color = cs.onSurfaceVariant,
    )
    Spacer(Modifier.height(Dimens.sm))
    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        containerColor = cs.surface,
        alpha = 0.88f,
    ) {
        Column {
            items.forEachIndexed { index, item ->
                SettingsItemRow(
                    item = item,
                    onClick = { onItemClick(item.route) },
                )
                if (index < items.lastIndex) {
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = Dimens.lg),
                        color = cs.outlineVariant,
                    )
                }
            }
        }
    }
}

@Composable
private fun SettingsItemRow(item: SettingsItemData, onClick: () -> Unit) {
    val interactionSource = remember { MutableInteractionSource() }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick,
            )
            .liquidGlassPress(interactionSource)
            .padding(Dimens.lg),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(Dimens.lg + Dimens.md + Dimens.xs)
                .clip(CircleShape)
                .background(item.iconColor.copy(alpha = 0.12f)),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = item.icon,
                contentDescription = null,
                tint = item.iconColor,
                modifier = Modifier.size(Dimens.iconMedium),
            )
        }
        Spacer(Modifier.width(Dimens.lg))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = item.title,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium,
            )
            Text(
                text = item.subtitle,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Icon(
            imageVector = Icons.AutoMirrored.Outlined.KeyboardArrowRight,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
