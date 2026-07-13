package com.liyu.guardian.data.model

import androidx.compose.runtime.Immutable

/**
 * 设备在线状态
 */
enum class DeviceConnectionStatus(val displayText: String) {
    ONLINE("手环在线"),
    OFFLINE("手环离线")
}

/**
 * 智能手环设备信息
 *
 * @property model 设备型号
 * @property batteryLevel 电量百分比 0-100
 * @property signalLevel 信号强度 0-4
 * @property standbyDays 续航剩余天数
 * @property connectionStatus 连接状态
 */
@Immutable
data class DeviceInfo(
    val model: String,
    val batteryLevel: Int,
    val signalLevel: Int,
    val standbyDays: Int,
    val connectionStatus: DeviceConnectionStatus,
) {
    val isOnline: Boolean get() = connectionStatus == DeviceConnectionStatus.ONLINE

    companion object {
        const val MODEL_LY01 = "智能手环 LY-01"
    }
}
