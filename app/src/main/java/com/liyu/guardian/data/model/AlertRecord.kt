package com.liyu.guardian.data.model

import androidx.compose.runtime.Immutable

/**
 * 预警级别
 */
enum class AlertLevel(val label: String) {
    /** 高危预警（红色） */
    CRITICAL("高危"),

    /** 提醒（橙色） */
    WARNING("提醒"),

    /** 信息（蓝色） */
    INFO("信息")
}

/**
 * 预警记录
 *
 * @property id 唯一标识
 * @property level 预警级别
 * @property title 标题摘要
 * @property detail 详情描述
 * @property timeText 时间文本（如 "2026-06-22 09:15"）
 * @property locationText 位置文本
 */
@Immutable
data class AlertRecord(
    val id: Long,
    val level: AlertLevel,
    val title: String,
    val detail: String,
    val timeText: String,
    val locationText: String,
)
