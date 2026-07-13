package com.liyu.guardian

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.liyu.guardian.ui.navigation.GuardianNavHost
import com.liyu.guardian.ui.theme.GuardianTheme

/**
 * 离域守护 单 Activity 入口
 *
 * 承载 Compose 根，应用 GuardianTheme 与 GuardianNavHost。
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GuardianTheme {
                GuardianNavHost()
            }
        }
    }
}
