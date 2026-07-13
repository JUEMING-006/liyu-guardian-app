package com.liyu.guardian.ui.screens.health

import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.automirrored.filled.DirectionsWalk
import androidx.compose.material.icons.outlined.Air
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.MonitorHeart
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import com.liyu.guardian.R
import com.liyu.guardian.data.mock.MockData
import com.liyu.guardian.ui.components.GlassCard
import com.liyu.guardian.ui.components.ScrollAwareGradientTopBar
import com.liyu.guardian.ui.components.rememberSlowFlingBehavior
import com.liyu.guardian.ui.theme.Dimens
import com.liyu.guardian.ui.theme.MotionSpecs

/**
 * 健康监测页
 *
 * 规范化：
 * - 所有颜色取自 colorScheme（error=心率, primary=步数, tertiary=血氧, secondary=血压）
 * - 圆角使用 MaterialTheme.shapes
 * - 间距使用 Dimens 令牌
 * - 图标使用 Outlined 线性风格
 */
@Composable
fun HealthScreen() {
    val health = MockData.healthSnapshot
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
            Text(
                text = stringResource(R.string.health_today),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
            )
            Spacer(Modifier.height(Dimens.md))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Dimens.md),
            ) {
                HealthMetricCard(
                    icon = Icons.Outlined.Favorite,
                    iconColor = cs.error,
                    value = "${health.heartRate}",
                    unit = "次/分",
                    label = stringResource(R.string.health_heart_rate),
                    modifier = Modifier.weight(1f),
                    onClick = { /* 预留：心率详情 */ },
                )
                HealthMetricCard(
                    icon = Icons.AutoMirrored.Filled.DirectionsWalk,
                    iconColor = cs.primary,
                    value = "${health.steps}",
                    unit = "步",
                    label = stringResource(R.string.health_steps),
                    modifier = Modifier.weight(1f),
                    onClick = { /* 预留：步数详情 */ },
                )
            }
            Spacer(Modifier.height(Dimens.md))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Dimens.md),
            ) {
                HealthMetricCard(
                    icon = Icons.Outlined.Air,
                    iconColor = cs.tertiary,
                    value = "${health.bloodOxygen}",
                    unit = "%",
                    label = stringResource(R.string.health_blood_oxygen),
                    modifier = Modifier.weight(1f),
                    onClick = { /* 预留：血氧详情 */ },
                )
                HealthMetricCard(
                    icon = Icons.Outlined.MonitorHeart,
                    iconColor = cs.secondary,
                    value = "${health.bloodPressureSystolic}/${health.bloodPressureDiastolic}",
                    unit = "mmHg",
                    label = "血压",
                    modifier = Modifier.weight(1f),
                    onClick = { /* 预留：血压详情 */ },
                )
            }
            Spacer(Modifier.height(Dimens.lg + Dimens.xs))

            Text(
                text = "心率趋势（近7天）",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
            )
            Spacer(Modifier.height(Dimens.md))
            TrendChart(
                data = health.trendHeartRate,
                barColor = cs.error,
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(Modifier.height(Dimens.lg + Dimens.xs))

            Text(
                text = "步数趋势（近7天）",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
            )
            Spacer(Modifier.height(Dimens.md))
            TrendChart(
                data = health.trendSteps,
                barColor = cs.primary,
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(Modifier.height(Dimens.screenBottomSpace))
        }

        ScrollAwareGradientTopBar(
            scrollState = scrollState,
            modifier = Modifier.align(Alignment.TopCenter),
        ) {
            Text(
                text = stringResource(R.string.health_title),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
            )
        }
    }
}

@Composable
private fun HealthMetricCard(
    icon: ImageVector,
    iconColor: Color,
    value: String,
    unit: String,
    label: String,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
) {
    val cs = MaterialTheme.colorScheme
    GlassCard(
        modifier = modifier,
        containerColor = cs.surface,
        alpha = 0.88f,
        shape = MaterialTheme.shapes.medium,
        onClick = onClick,
    ) {
        Column(
            modifier = Modifier.padding(Dimens.cardPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(
                modifier = Modifier
                    .size(Dimens.xl + Dimens.md)
                    .clip(CircleShape)
                    .background(iconColor.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconColor,
                    modifier = Modifier.size(Dimens.iconLarge + Dimens.xs),
                )
            }
            Spacer(Modifier.height(Dimens.md - Dimens.xs))
            Row(
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.Center,
            ) {
                Text(
                    text = value,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = cs.onSurface,
                )
                Spacer(Modifier.width(Dimens.xs))
                Text(
                    text = unit,
                    style = MaterialTheme.typography.labelSmall,
                    color = cs.onSurfaceVariant,
                )
            }
            Spacer(Modifier.height(Dimens.xs))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = cs.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun TrendChart(
    data: List<Int>,
    barColor: Color,
    modifier: Modifier = Modifier,
) {
    val cs = MaterialTheme.colorScheme
    // 用 remember(data) 缓存最大值，data 不变时跳过重复计算
    val maxVal = remember(data) { data.maxOrNull() ?: 1 }

    val growthProgress = remember { Animatable(0f) }
    LaunchedEffect(data) {
        growthProgress.snapTo(0f)
        growthProgress.animateTo(
            targetValue = 1f,
            animationSpec = MotionSpecs.standardSpring(),
        )
    }

    // 预先测量文本布局（数值标签 + 日期标签），避免在 DrawScope 每帧重复测量
    val textMeasurer = rememberTextMeasurer()
    val labelColor = cs.onSurfaceVariant
    val labelStyle = MaterialTheme.typography.labelSmall.copy(color = labelColor)
    val labels = remember(data, labelStyle) {
        data.mapIndexed { index, value ->
            textMeasurer.measure(value.toString(), labelStyle) to
                textMeasurer.measure("D${index + 1}", labelStyle)
        }
    }

    GlassCard(
        modifier = modifier,
        containerColor = cs.surface,
        alpha = 0.88f,
        shape = MaterialTheme.shapes.medium,
    ) {
        Canvas(
            modifier = Modifier
                .padding(Dimens.cardPadding)
                .fillMaxWidth()
                .height(160.dp),
        ) {
            val gap = Dimens.xs.toPx()
            val valueLabelH = (labels.firstOrNull()?.first?.size?.height ?: 0).toFloat()
            val dayLabelH = (labels.firstOrNull()?.second?.size?.height ?: 0).toFloat()
            val topReserve = gap + valueLabelH
            val bottomReserve = gap + dayLabelH
            val barAreaHeight = (size.height - topReserve - bottomReserve).coerceAtLeast(0f)
            val barAreaBottom = size.height - bottomReserve

            val slotWidth = size.width / data.size
            val barWidth = slotWidth * 0.5f
            // 关键：在 DrawScope 中读取动画值，仅触发重绘而不会引起重组
            val progress = growthProgress.value

            data.forEachIndexed { index, value ->
                val (valueLayout, dayLayout) = labels[index]
                val slotCenter = slotWidth * (index + 0.5f)
                val barHeight = (value.toFloat() / maxVal) * barAreaHeight * progress
                val barTop = barAreaBottom - barHeight
                val barLeft = slotCenter - barWidth / 2f

                // 数值标签：随柱顶浮动
                drawText(
                    textLayoutResult = valueLayout,
                    topLeft = Offset(
                        x = slotCenter - valueLayout.size.width / 2f,
                        y = barTop - gap - valueLayout.size.height,
                    ),
                )

                // 柱状条：垂直渐变 + 圆角
                drawRoundRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(barColor, barColor.copy(alpha = 0.5f)),
                        startY = barTop,
                        endY = barAreaBottom,
                    ),
                    topLeft = Offset(barLeft, barTop),
                    size = Size(barWidth, barHeight),
                    cornerRadius = CornerRadius(barWidth / 4f, barWidth / 4f),
                )

                // 日期标签：固定在底部
                drawText(
                    textLayoutResult = dayLayout,
                    topLeft = Offset(
                        x = slotCenter - dayLayout.size.width / 2f,
                        y = barAreaBottom + gap,
                    ),
                )
            }
        }
    }
}
