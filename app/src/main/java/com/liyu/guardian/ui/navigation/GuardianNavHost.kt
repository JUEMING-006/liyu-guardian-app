package com.liyu.guardian.ui.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.Devices
import androidx.compose.material.icons.outlined.FamilyRestroom
import androidx.compose.material.icons.outlined.HealthAndSafety
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.liyu.guardian.R
import com.liyu.guardian.ui.components.glassNavBarColor
import com.liyu.guardian.ui.screens.health.HealthScreen
import com.liyu.guardian.ui.screens.home.HomeScreen
import com.liyu.guardian.ui.screens.messages.MessagesScreen
import com.liyu.guardian.ui.screens.profile.ProfileScreen
import com.liyu.guardian.ui.screens.profile.SettingsDetailScreen
import com.liyu.guardian.ui.theme.MotionSpecs

/**
 * 设置项路由常量
 */
object SettingsRoutes {
    const val ACCOUNT = "settings/account"
    const val FAMILY = "settings/family"
    const val DEVICE = "settings/device"
    const val NOTIFICATION = "settings/notification"
    const val PRIVACY = "settings/privacy"
    const val ABOUT = "settings/about"
}

/**
 * 底部导航图标映射（Outlined 线性风格）
 */
private fun GuardianDestination.icon(): ImageVector = when (this) {
    GuardianDestination.HOME -> Icons.Outlined.Shield
    GuardianDestination.HEALTH -> Icons.Outlined.HealthAndSafety
    GuardianDestination.MESSAGES -> Icons.Outlined.Notifications
    GuardianDestination.PROFILE -> Icons.Outlined.AccountCircle
}

/**
 * 设置项路由 -> 图标映射
 */
private fun settingsIcon(route: String): ImageVector = when (route) {
    SettingsRoutes.ACCOUNT -> Icons.Outlined.Person
    SettingsRoutes.FAMILY -> Icons.Outlined.FamilyRestroom
    SettingsRoutes.DEVICE -> Icons.Outlined.Devices
    SettingsRoutes.NOTIFICATION -> Icons.Outlined.Notifications
    SettingsRoutes.PRIVACY -> Icons.Outlined.Lock
    SettingsRoutes.ABOUT -> Icons.Outlined.Info
    else -> Icons.Outlined.Info
}

/**
 * 设置项路由 -> 标题资源映射
 */
private fun settingsTitleRes(route: String): Int = when (route) {
    SettingsRoutes.ACCOUNT -> R.string.profile_account
    SettingsRoutes.FAMILY -> R.string.profile_family
    SettingsRoutes.DEVICE -> R.string.profile_device
    SettingsRoutes.NOTIFICATION -> R.string.profile_notification
    SettingsRoutes.PRIVACY -> R.string.profile_privacy
    SettingsRoutes.ABOUT -> R.string.profile_about
    else -> R.string.profile_about
}

/**
 * 应用根导航
 *
 * 单 Activity 架构，使用 Navigation Compose 管理四个顶级目的地 + 设置子页面。
 * 底部导航栏使用液态玻璃效果（半透明 + 模糊）。
 * 页面切换使用 MD3 标准时长 + Emphasized 缓动的淡入淡出过渡。
 */
@Composable
fun GuardianNavHost() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val currentDestination = GuardianDestination.fromRoute(currentRoute)
    val showBottomBar = currentDestination != null

    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = glassNavBarColor(),
                ) {
                    GuardianDestination.entries.forEach { destination ->
                        val isSelected = currentDestination == destination
                        NavigationBarItem(
                            selected = isSelected,
                            onClick = {
                                if (!isSelected) {
                                    navController.navigate(destination.route) {
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = destination.icon(),
                                    contentDescription = null,
                                )
                            },
                            label = {
                                Text(text = stringResource(destination.labelRes))
                            },
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = GuardianDestination.startDestination.route,
            modifier = Modifier.padding(innerPadding),
            enterTransition = { fadeIn(animationSpec = MotionSpecs.enterTween()) },
            exitTransition = { fadeOut(animationSpec = MotionSpecs.exitTween()) },
            popEnterTransition = { fadeIn(animationSpec = MotionSpecs.enterTween()) },
            popExitTransition = { fadeOut(animationSpec = MotionSpecs.exitTween()) },
        ) {
            composable(GuardianDestination.HOME.route) {
                HomeScreen()
            }
            composable(GuardianDestination.HEALTH.route) {
                HealthScreen()
            }
            composable(GuardianDestination.MESSAGES.route) {
                MessagesScreen()
            }
            composable(GuardianDestination.PROFILE.route) {
                ProfileScreen(
                    onNavigateToSettings = { route ->
                        navController.navigate(route)
                    },
                )
            }

            // 设置项详情页（占位）
            listOf(
                SettingsRoutes.ACCOUNT,
                SettingsRoutes.FAMILY,
                SettingsRoutes.DEVICE,
                SettingsRoutes.NOTIFICATION,
                SettingsRoutes.PRIVACY,
                SettingsRoutes.ABOUT,
            ).forEach { route ->
                composable(route) {
                    SettingsDetailScreen(
                        title = stringResource(settingsTitleRes(route)),
                        icon = settingsIcon(route),
                        onBack = { navController.popBackStack() },
                    )
                }
            }
        }
    }
}
