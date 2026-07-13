package com.liyu.guardian.ui.screens.messages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.NotificationsNone
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.liyu.guardian.R
import com.liyu.guardian.data.mock.MockData
import com.liyu.guardian.data.model.AlertLevel
import com.liyu.guardian.data.model.AlertRecord
import com.liyu.guardian.data.model.ForumPost
import com.liyu.guardian.ui.components.AlertItem
import com.liyu.guardian.ui.components.ForumPostItem
import com.liyu.guardian.ui.components.ScrollAwareGradientTopBar
import com.liyu.guardian.ui.components.rememberSlowFlingBehavior
import com.liyu.guardian.ui.theme.Dimens

/**
 * 消息/预警中心
 *
 * 布局：Box 浮层叠加 — 固定 TabRow + 可滚动内容 + ScrollAwareGradientTopBar 渐变顶栏。
 * Tab 0：预警记录（AlertItem 列表）
 * Tab 1：社区论坛（ForumPostItem 列表，家属交流老人护理经验）
 */
@Composable
fun MessagesScreen() {
    val alerts = MockData.alertRecords
    val forumPosts = MockData.forumPosts
    val cs = MaterialTheme.colorScheme
    val scrollState = rememberScrollState()
    var selectedTab by remember { mutableIntStateOf(0) }

    LaunchedEffect(selectedTab) {
        scrollState.scrollTo(0)
    }

    Box(Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(top = Dimens.gradientTopBarHeight),
        ) {
            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = cs.surface.copy(alpha = 0.88f),
            ) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    text = { Text(stringResource(R.string.messages_tab_alerts)) },
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = { Text(stringResource(R.string.messages_tab_forum)) },
                )
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(
                        state = scrollState,
                        flingBehavior = rememberSlowFlingBehavior(),
                    )
                    .padding(horizontal = Dimens.screenHorizontal)
                    .padding(top = Dimens.md)
                    .padding(bottom = Dimens.screenVertical),
            ) {
                when (selectedTab) {
                    0 -> AlertsContent(alerts)
                    1 -> ForumContent(forumPosts)
                }
                Spacer(Modifier.height(Dimens.screenBottomSpace))
            }
        }

        ScrollAwareGradientTopBar(
            scrollState = scrollState,
            modifier = Modifier.align(Alignment.TopCenter),
        ) {
            Text(
                text = stringResource(R.string.messages_title),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
            )
        }
    }
}

@Composable
private fun AlertsContent(alerts: List<AlertRecord>) {
    val cs = MaterialTheme.colorScheme
    if (alerts.isEmpty()) {
        EmptyState(
            icon = Icons.Outlined.NotificationsNone,
            message = stringResource(R.string.messages_empty),
        )
    } else {
        val criticalCount = alerts.count { it.level == AlertLevel.CRITICAL }
        if (criticalCount > 0) {
            Text(
                text = "共 ${alerts.size} 条记录，其中 $criticalCount 条高危预警",
                style = MaterialTheme.typography.bodyMedium,
                color = cs.onSurfaceVariant,
            )
            Spacer(Modifier.height(Dimens.md))
        }
        alerts.forEach { record ->
            key(record.id) {
                AlertItem(record = record, onClick = { /* 预留：跳转预警详情 */ })
                Spacer(Modifier.height(Dimens.sm))
            }
        }
    }
}

@Composable
private fun ForumContent(forumPosts: List<ForumPost>) {
    if (forumPosts.isEmpty()) {
        EmptyState(
            icon = Icons.Outlined.ChatBubbleOutline,
            message = stringResource(R.string.forum_empty),
        )
    } else {
        forumPosts.forEach { post ->
            key(post.id) {
                ForumPostItem(post = post, onClick = { /* 预留：跳转帖子详情 */ })
                Spacer(Modifier.height(Dimens.sm))
            }
        }
    }
}

@Composable
private fun EmptyState(icon: ImageVector, message: String) {
    val cs = MaterialTheme.colorScheme
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = Dimens.xxxl),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = cs.onSurfaceVariant,
            modifier = Modifier.size(48.dp),
        )
        Spacer(Modifier.height(Dimens.md))
        Text(
            text = message,
            style = MaterialTheme.typography.bodyLarge,
            color = cs.onSurfaceVariant,
        )
    }
}
