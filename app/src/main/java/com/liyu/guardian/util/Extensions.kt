package com.liyu.guardian.util

import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * 工具扩展函数集合
 */

/**
 * 条件修饰符：根据布尔值决定是否应用给定的修饰符
 */
fun Modifier.conditional(condition: Boolean, modifier: Modifier.() -> Modifier): Modifier =
    if (condition) then(modifier()) else this

/**
 * 调试辅助：打印当前修饰符链（仅 debug 构建可用）
 */
inline fun <T> T.runIf(condition: Boolean, block: T.() -> T): T =
    if (condition) block() else this
