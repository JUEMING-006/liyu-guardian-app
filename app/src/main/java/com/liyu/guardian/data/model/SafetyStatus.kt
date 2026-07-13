package com.liyu.guardian.data.model

/**
 * 安全状态枚举
 */
enum class SafetyStatus(val displayText: String) {
    SAFE("安全区内"),
    DANGER("已超出安全区域");

    val isSafe: Boolean get() = this == SAFE
}
