package com.liyu.guardian.service

import android.app.Service
import android.content.Intent
import android.os.IBinder

/**
 * 前台定位服务（占位）
 *
 * 当前 MVP 阶段使用模拟数据，此服务为后续接入真实定位的预留入口。
 * 启用真实定位时，在此实现：
 * - 创建前台通知（Foreground Service Notification）
 * - 申请 FusedLocationProviderClient 持续定位
 * - 上报位置到服务端
 * - 触发地理围栏判断
 */
class LocationService : Service() {
    override fun onBind(intent: Intent?): IBinder? = null
}
