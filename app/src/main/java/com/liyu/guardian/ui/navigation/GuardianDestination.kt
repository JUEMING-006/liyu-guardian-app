package com.liyu.guardian.ui.navigation

/**
 * 顶级导航目的地
 *
 * 对应 Material 3 底部 NavigationBar 的四个目的地。
 */
enum class GuardianDestination(
    val route: String,
    val labelRes: Int,
) {
    HOME(
        route = "home",
        labelRes = com.liyu.guardian.R.string.nav_home,
    ),
    HEALTH(
        route = "health",
        labelRes = com.liyu.guardian.R.string.nav_health,
    ),
    MESSAGES(
        route = "messages",
        labelRes = com.liyu.guardian.R.string.nav_messages,
    ),
    PROFILE(
        route = "profile",
        labelRes = com.liyu.guardian.R.string.nav_profile,
    );

    companion object {
        val startDestination: GuardianDestination = HOME

        /** 根据路由字符串查找目的地 */
        fun fromRoute(route: String?): GuardianDestination? =
            entries.firstOrNull { it.route == route }
    }
}
