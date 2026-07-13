package com.liyu.guardian.ui.theme

import androidx.compose.ui.unit.dp

/**
 * 统一间距令牌（Design Tokens）
 *
 * 全项目统一使用此对象的值，禁止散落硬编码 dp 值。
 * 依据 Material 3 间距规范，采用 4dp 基准网格。
 */
object Dimens {
    // 基础间距（4dp 网格）
    val xs = 4.dp
    val sm = 8.dp
    val md = 12.dp
    val lg = 16.dp
    val xl = 20.dp
    val xxl = 24.dp
    val xxxl = 32.dp

    // 卡片内边距
    val cardPadding = lg        // 16dp — 标准卡片内边距
    val cardPaddingSmall = md   // 12dp — 紧凑卡片内边距
    val cardPaddingLarge = xl   // 20dp — 宽松卡片内边距（个人页）

    // 屏幕外层边距
    val screenHorizontal = lg   // 16dp
    val screenVertical = md     // 12dp
    val screenBottomSpace = 80.dp // 底部留白（给 FAB/BottomBar）

    // 图标尺寸
    val iconSmall = 16.dp
    val iconMedium = 20.dp
    val iconLarge = 24.dp
    val iconXLarge = 32.dp

    // 组件尺寸
    val avatarSmall = 40.dp
    val avatarMedium = 56.dp
    val buttonHeight = 52.dp
    val progressBarHeight = 6.dp
    val alertBarWidth = 4.dp

    // 地图
    val mapHeight = 300.dp

    // 渐变顶栏
    val gradientTopBarHeight = 56.dp
}
