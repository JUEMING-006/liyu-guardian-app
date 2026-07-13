package com.liyu.guardian.data.model

import androidx.compose.runtime.Immutable

/**
 * 健康指标快照
 *
 * @property heartRate 心率（次/分）
 * @property steps 步数
 * @property bloodOxygen 血氧饱和度百分比 0-100
 * @property bloodPressureSystolic 收缩压
 * @property bloodPressureDiastolic 舒张压
 * @property trendHeartRate 近7天心率趋势数据
 * @property trendSteps 近7天步数趋势数据
 */
@Immutable
data class HealthSnapshot(
    val heartRate: Int,
    val steps: Int,
    val bloodOxygen: Int,
    val bloodPressureSystolic: Int,
    val bloodPressureDiastolic: Int,
    val trendHeartRate: List<Int>,
    val trendSteps: List<Int>,
)
