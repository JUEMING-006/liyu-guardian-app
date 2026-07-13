package com.liyu.guardian.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

/**
 * 亮色主题配色方案（Material 3 ColorScheme）
 *
 * 修复项：
 * - surfaceVariant 改为中性灰（0xFFECEFF1），不再与 primaryContainer 混淆
 * - outlineVariant 改为中性分隔线色，不再与 primaryContainer 混淆
 * - 每个 onXxxContainer 使用对应的深色变体，确保对比度和语义区分
 */
private val GuardianLightColorScheme = lightColorScheme(
    primary = PrimaryBlue,
    onPrimary = OnPrimaryBlue,
    primaryContainer = PrimaryBlueContainer,
    onPrimaryContainer = OnPrimaryContainerLight,
    secondary = AccentOrange,
    onSecondary = OnPrimaryBlue,
    secondaryContainer = AccentOrangeContainer,
    onSecondaryContainer = OnSecondaryContainerLight,
    tertiary = SuccessGreen,
    onTertiary = OnPrimaryBlue,
    tertiaryContainer = SuccessGreenContainer,
    onTertiaryContainer = OnTertiaryContainerLight,
    error = DangerRed,
    onError = OnPrimaryBlue,
    errorContainer = DangerRedContainer,
    onErrorContainer = OnErrorContainerLight,
    background = BackgroundLight,
    onBackground = TextPrimaryLight,
    surface = SurfaceLight,
    onSurface = TextPrimaryLight,
    surfaceVariant = SurfaceVariantLight,
    onSurfaceVariant = OnSurfaceVariantLight,
    outline = OutlineLight,
    outlineVariant = OutlineVariantLight,
)

/**
 * 深色主题配色方案
 *
 * 修复项：
 * - surface 改为深灰（0xFF1A1C1E），不再过蓝
 * - surfaceVariant 改为稍亮的深灰，与 surface 有明确层次
 * - 每个 onXxxContainer 使用对应的浅色变体
 */
private val GuardianDarkColorScheme = darkColorScheme(
    primary = PrimaryBlueLight,
    onPrimary = OnPrimaryContainerLight,
    primaryContainer = PrimaryBlueDark,
    onPrimaryContainer = OnPrimaryContainerDark,
    secondary = AccentOrangeLight,
    onSecondary = OnSecondaryContainerLight,
    secondaryContainer = AccentOrange,
    onSecondaryContainer = OnSecondaryContainerDark,
    tertiary = SuccessGreenLight,
    onTertiary = OnTertiaryContainerLight,
    tertiaryContainer = SuccessGreen,
    onTertiaryContainer = OnTertiaryContainerDark,
    error = DangerRedLight,
    onError = OnErrorContainerLight,
    errorContainer = DangerRed,
    onErrorContainer = OnErrorContainerDark,
    background = BackgroundDark,
    onBackground = TextPrimaryDark,
    surface = SurfaceDark,
    onSurface = TextPrimaryDark,
    surfaceVariant = SurfaceVariantDark,
    onSurfaceVariant = OnSurfaceVariantDark,
    outline = OutlineDark,
    outlineVariant = OutlineVariantDark,
)

/**
 * 离域守护 主题入口
 *
 * @param darkTheme 是否深色模式，默认跟随系统
 * @param dynamicColor 是否启用 Material You 动态取色（Android 12+），默认关闭以保持品牌一致性
 */
@Composable
fun GuardianTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> GuardianDarkColorScheme
        else -> GuardianLightColorScheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = GuardianTypography,
        shapes = GuardianShapes,
        content = content,
    )
}
