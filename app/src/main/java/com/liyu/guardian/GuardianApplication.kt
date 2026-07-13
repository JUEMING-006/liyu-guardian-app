package com.liyu.guardian

import android.app.Application
import android.preference.PreferenceManager
import org.osmdroid.config.Configuration

/**
 * 离域守护 Application 入口
 *
 * 初始化 osmdroid Configuration（设置 userAgent，加载缓存配置）。
 * 后续可在此初始化日志、崩溃上报、推送 SDK 等。
 */
class GuardianApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // osmdroid 初始化：必须设置 userAgent，否则瓦片服务器会返回 403
        Configuration.getInstance().load(
            this,
            PreferenceManager.getDefaultSharedPreferences(this),
        )
        Configuration.getInstance().userAgentValue = packageName
    }
}
