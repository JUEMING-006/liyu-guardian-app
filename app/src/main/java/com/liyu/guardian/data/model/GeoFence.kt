package com.liyu.guardian.data.model

import androidx.compose.runtime.Immutable

/**
 * 安全区域（电子围栏）
 *
 * @property id 唯一标识
 * @property name 围栏名称（如"家"、"菜市场"）
 * @property address 地址描述
 * @property radiusMeters 围栏半径（米）
 */
@Immutable
data class GeoFence(
    val id: Long,
    val name: String,
    val address: String,
    val radiusMeters: Int,
)
