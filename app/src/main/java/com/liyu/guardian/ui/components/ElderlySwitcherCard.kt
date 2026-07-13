package com.liyu.guardian.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.liyu.guardian.data.model.ElderlyProfile
import com.liyu.guardian.ui.theme.Dimens
import com.liyu.guardian.ui.theme.MotionSpecs

/**
 * 紧凑多人信息切换卡
 *
 * 用于顶栏位置，替代原来占空间的老人信息行。
 * 左侧显示当前选中老人的头像+姓名+关系，右侧显示其他老人小头像可点击切换。
 * 后续支持更多追踪对象，横向排列即可。
 *
 * @param elderlyList 老人列表
 * @param selectedIndex 当前选中索引
 * @param onSelect 切换回调
 */
@Composable
fun ElderlySwitcherCard(
    elderlyList: List<ElderlyProfile>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val cs = MaterialTheme.colorScheme
    val selected = elderlyList.getOrElse(selectedIndex) { elderlyList.first() }

    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        // 当前选中老人头像
        val avatarColor by animateColorAsState(
            targetValue = if (selected.safetyStatus.isSafe) cs.primary else cs.error,
            animationSpec = MotionSpecs.standardTween(),
            label = "avatarColor",
        )
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(Brush.linearGradient(listOf(avatarColor, cs.primaryContainer))),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = selected.avatarInitials,
                color = cs.onPrimary,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
            )
        }
        Spacer(Modifier.width(Dimens.sm))
        // 姓名与关系
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = selected.name,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                color = cs.onSurface,
            )
            Text(
                text = "${selected.relationship} · ${selected.age}岁",
                style = MaterialTheme.typography.labelSmall,
                color = cs.onSurfaceVariant,
            )
        }
        // 其他老人头像（可点击切换）
        elderlyList.forEachIndexed { index, elderly ->
            if (index != selectedIndex) {
                Spacer(Modifier.width(Dimens.sm))
                SwitcherAvatar(
                    initials = elderly.avatarInitials,
                    onSelect = { onSelect(index) },
                )
            }
        }
    }
}

@Composable
private fun SwitcherAvatar(
    initials: String,
    onSelect: () -> Unit,
) {
    val cs = MaterialTheme.colorScheme
    val interactionSource = remember { MutableInteractionSource() }
    Box(
        modifier = Modifier
            .size(28.dp)
            .clip(CircleShape)
            .background(cs.surfaceVariant)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onSelect,
            )
            .liquidGlassPress(
                interactionSource = interactionSource,
                pressedScale = 0.85f,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = initials,
            style = MaterialTheme.typography.labelSmall,
            color = cs.onSurfaceVariant,
        )
    }
}
