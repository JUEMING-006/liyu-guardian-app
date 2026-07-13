package com.liyu.guardian.ui.screens.home

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Navigation
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.liyu.guardian.R
import com.liyu.guardian.data.model.SafetyStatus
import com.liyu.guardian.ui.components.AlertItem
import com.liyu.guardian.ui.components.DeviceStatusCard
import com.liyu.guardian.ui.components.ElderlySwitcherCard
import com.liyu.guardian.ui.components.GlassCard
import com.liyu.guardian.ui.components.OsmMapView
import com.liyu.guardian.ui.components.ScrollAwareGradientTopBar
import com.liyu.guardian.ui.components.StatusBadge
import com.liyu.guardian.ui.components.rememberSlowFlingBehavior
import com.liyu.guardian.ui.theme.Dimens
import com.liyu.guardian.ui.theme.MotionSpecs
import kotlinx.coroutines.launch
import org.osmdroid.util.GeoPoint

/**
 * 守护首页（最高频页面）
 *
 * 布局：Box 浮层叠加 — 可滚动 Column + ScrollAwareGradientTopBar 渐变顶栏。
 * 顶栏内嵌 ElderlySwitcherCard（紧凑多人切换）+ StatusBadge。
 * 地图使用 osmdroid（OpenStreetMap 免费瓦片，可缩放平移）。
 */
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val scrollState = rememberScrollState()
    val isDanger = uiState.safetyStatus == SafetyStatus.DANGER
    val cs = MaterialTheme.colorScheme

    val centerGeoPoint = remember(uiState.elderly) {
        GeoPoint(uiState.elderly.latitude, uiState.elderly.longitude)
    }

    LaunchedEffect(isDanger) {
        if (isDanger) {
            scope.launch {
                snackbarHostState.showSnackbar(
                    message = "老人已超出安全区域，已发送提醒给家属",
                )
            }
        }
    }

    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { /* 预留：跳转地图导航 */ },
                icon = { Icon(Icons.Outlined.Navigation, contentDescription = null) },
                text = { Text(stringResource(R.string.home_navigate)) },
                containerColor = cs.primary,
                contentColor = cs.onPrimary,
            )
        },
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            // 可滚动内容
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
                OsmMapView(
                    centerGeoPoint = centerGeoPoint,
                    isDanger = isDanger,
                )
                Spacer(Modifier.height(Dimens.md))

                LocationInfoRow(
                    location = uiState.currentLocation,
                    time = uiState.lastUpdateTime,
                    onClick = { /* 预留：跳转位置详情 */ },
                )
                Spacer(Modifier.height(Dimens.md))

                DeviceStatusCard(
                    device = uiState.device,
                    isDanger = isDanger,
                    onClick = { /* 预留：跳转设备详情 */ },
                )
                Spacer(Modifier.height(Dimens.lg))

                SimulateAlertButton(
                    isDanger = isDanger,
                    onClick = { viewModel.toggleAlert() },
                )
                Spacer(Modifier.height(Dimens.lg))

                Text(
                    text = stringResource(R.string.home_recent_alerts),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                )
                Spacer(Modifier.height(Dimens.sm))

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .animateContentSize(animationSpec = MotionSpecs.standardTween()),
                ) {
                    uiState.alertRecords.forEach { record ->
                        key(record.id) {
                            AlertItem(record = record, onClick = { /* 预留：跳转预警详情 */ })
                            Spacer(Modifier.height(Dimens.sm))
                        }
                    }
                }

                Spacer(Modifier.height(Dimens.screenBottomSpace))
            }

            // 渐变顶栏浮层
            ScrollAwareGradientTopBar(
                scrollState = scrollState,
                modifier = Modifier.align(Alignment.TopCenter),
            ) {
                ElderlySwitcherCard(
                    elderlyList = uiState.elderlyList,
                    selectedIndex = uiState.selectedElderlyIndex,
                    onSelect = { viewModel.selectElderly(it) },
                    modifier = Modifier.weight(1f),
                )
                Spacer(Modifier.width(Dimens.sm))
                StatusBadge(status = uiState.safetyStatus)
            }
        }
    }

    if (uiState.showAlertDialog) {
        AlertDialog(
            onDismissRequest = { viewModel.dismissAlertDialog() },
            icon = { Icon(Icons.Outlined.Warning, contentDescription = null, tint = cs.error) },
            title = { Text(stringResource(R.string.alert_title)) },
            text = { Text(stringResource(R.string.alert_out_of_zone)) },
            confirmButton = {
                TextButton(onClick = { viewModel.dismissAlertDialog() }) {
                    Text(stringResource(R.string.alert_confirm))
                }
            },
        )
    }
}

@Composable
private fun LocationInfoRow(location: String, time: String, onClick: (() -> Unit)? = null) {
    val cs = MaterialTheme.colorScheme
    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        containerColor = cs.surface,
        alpha = 0.88f,
        onClick = onClick,
    ) {
        Row(
            modifier = Modifier.padding(Dimens.md),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = Icons.Outlined.LocationOn,
                contentDescription = null,
                tint = cs.primary,
                modifier = Modifier.size(Dimens.iconMedium),
            )
            Spacer(Modifier.width(Dimens.sm))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = location,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium,
                )
                Text(
                    text = time,
                    style = MaterialTheme.typography.labelSmall,
                    color = cs.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun SimulateAlertButton(isDanger: Boolean, onClick: () -> Unit) {
    val cs = MaterialTheme.colorScheme
    val containerColor by animateColorAsState(
        targetValue = if (isDanger) cs.tertiary else cs.secondary,
        animationSpec = MotionSpecs.standardTween(),
        label = "buttonContainer",
    )
    val contentColor = if (isDanger) cs.onTertiary else cs.onSecondary

    GlassCard(
        modifier = Modifier
            .fillMaxWidth()
            .height(Dimens.buttonHeight),
        shape = MaterialTheme.shapes.medium,
        containerColor = containerColor,
        alpha = 1f,
        onClick = onClick,
    ) {
        AnimatedContent(
            targetState = isDanger,
            transitionSpec = {
                (fadeIn(animationSpec = MotionSpecs.enterTween()) +
                    slideInVertically(animationSpec = MotionSpecs.enterTween()) { it / 4 }) togetherWith
                    (fadeOut(animationSpec = MotionSpecs.exitTween()) +
                        slideOutVertically(animationSpec = MotionSpecs.exitTween()) { -it / 4 })
            },
            label = "buttonContent",
        ) { danger ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    imageVector = if (danger) Icons.Outlined.CheckCircle else Icons.Outlined.Warning,
                    contentDescription = null,
                    tint = contentColor,
                )
                Spacer(Modifier.width(Dimens.sm))
                Text(
                    text = stringResource(
                        if (danger) R.string.home_reset_status else R.string.home_simulate_alert
                    ),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = contentColor,
                )
            }
        }
    }
}
