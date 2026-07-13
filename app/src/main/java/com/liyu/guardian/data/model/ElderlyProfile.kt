package com.liyu.guardian.data.model

import androidx.compose.runtime.Immutable

/**
 * 老人档案
 *
 * @property id 唯一标识
 * @property name 姓名
 * @property age 年龄
 * @property relationship 与监护人的关系（如"父亲"）
 * @property avatarInitials 头像占位字母
 * @property conditionNote 健康状况备注
 * @property currentLocation 当前位置描述
 * @property safetyStatus 安全状态
 */
@Immutable
data class ElderlyProfile(
    val id: Long = 0L,
    val name: String,
    val age: Int,
    val relationship: String,
    val avatarInitials: String,
    val conditionNote: String,
    val currentLocation: String = "",
    val safetyStatus: SafetyStatus = SafetyStatus.SAFE,
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
)
