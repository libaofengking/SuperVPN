package com.v2ray.ang.ui.compose

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.v2ray.ang.AppConfig
import com.v2ray.ang.handler.MmkvManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

private val LightColor = lightColorScheme(
    primary = Color(0xFF000000), // Black
    onPrimary = Color(0xFFFFFFFF), // White
    primaryContainer = Color(0xFFE0E0E0), // Light Gray
    onPrimaryContainer = Color(0xFF000000), // Black
    secondary = Color(0xFFf97910), // Orange
    onSecondary = Color(0xFFFFFFFF), // White
    secondaryContainer = Color(0xFFFFE8D6), // Pale Orange
    onSecondaryContainer = Color(0xFF2B1700), // Dark Brown
    tertiary = Color(0xFF009966), // Green
    onTertiary = Color(0xFFFFFFFF), // White
    tertiaryContainer = Color(0xFFA0F2D0), // Light Green
    onTertiaryContainer = Color(0xFF00201A), // Dark Teal
    error = Color(0xFFBA1A1A), // Red
    errorContainer = Color(0xFFFFDAD6), // Light Red
    onError = Color(0xFFFFFFFF), // White
    onErrorContainer = Color(0xFF410002), // Dark Red
    background = Color(0xFFFFFFFF), // White
    onBackground = Color(0xFF1C1B1F), // Near Black
    surface = Color(0xFFFFFFFF), // White
    onSurface = Color(0xFF1C1B1F), // Near Black
    surfaceVariant = Color(0xFFE7E0EC), // Light Purple Gray
    onSurfaceVariant = Color(0xFF49454F), // Dark Gray
    outline = Color(0xFF79747E), // Medium Gray
    outlineVariant = Color(0xFFCAC4D0), // Light Gray
    inverseSurface = Color(0xFF313033), // Dark Gray
    inverseOnSurface = Color(0xFFF4EFF4), // Very Light Gray
    inversePrimary = Color(0xFFC0C0C0), // Silver Gray
    scrim = Color(0xFF000000), // Black
    surfaceTint = Color(0xFF000000), // Black
    surfaceContainerLowest = Color(0xFFFFFFFF), // White
    surfaceContainerLow = Color(0xFFF7F7F7), // Very Light Gray
    surfaceContainer = Color(0xFFF1F1F1), // Light Gray
    surfaceContainerHigh = Color(0xFFEBEBEB), // Light Gray
    surfaceContainerHighest = Color(0xFFE5E5E5), // Light Gray
)

private val DarkColor = darkColorScheme(
    primary = Color(0xFFC0C0C0), // Silver Gray
    onPrimary = Color(0xFF303030), // Dark Gray
    primaryContainer = Color(0xFF474747), // Gray
    onPrimaryContainer = Color(0xFFE0E0E0), // Light Gray
    secondary = Color(0xFFf97910), // Orange
    onSecondary = Color(0xFF4E2600), // Dark Brown
    secondaryContainer = Color(0xFF6F3800), // Brown
    onSecondaryContainer = Color(0xFFFFE8D6), // Pale Orange
    tertiary = Color(0xFF83D6B5), // Mint Green
    onTertiary = Color(0xFF00382E), // Dark Teal
    tertiaryContainer = Color(0xFF005143), // Teal
    onTertiaryContainer = Color(0xFFA0F2D0), // Light Green
    error = Color(0xFFFFB4AB), // Light Red
    errorContainer = Color(0xFF93000A), // Dark Red
    onError = Color(0xFF690005), // Deep Red
    onErrorContainer = Color(0xFFFFDAD6), // Light Red
    background = Color(0xFF1C1B1F), // Near Black
    onBackground = Color(0xFFE6E1E5), // Light Gray
    surface = Color(0xFF1C1B1F), // Near Black
    onSurface = Color(0xFFE6E1E5), // Light Gray
    surfaceVariant = Color(0xFF49454F), // Dark Gray
    onSurfaceVariant = Color(0xFFCAC4D0), // Light Gray
    outline = Color(0xFF938F99), // Grayish Purple
    outlineVariant = Color(0xFF49454F), // Dark Gray
    inverseSurface = Color(0xFFE6E1E5), // Light Gray
    inverseOnSurface = Color(0xFF1C1B1F), // Near Black
    inversePrimary = Color(0xFF000000), // Black
    scrim = Color(0xFF000000), // Black
    surfaceTint = Color(0xFFC0C0C0), // Silver Gray
    surfaceContainerLowest = Color(0xFF0F0F12), // Near Black
    surfaceContainerLow = Color(0xFF1A191D), // Dark Gray
    surfaceContainer = Color(0xFF1E1D21), // Dark Gray
    surfaceContainerHigh = Color(0xFF282729), // Dark Gray
    surfaceContainerHighest = Color(0xFF333234), // Dark Gray
)

// 可选主题配色：紫（默认）/ 青绿 / 琥珀 / 薄荷
object ThemeAccent {
    const val PURPLE = "purple"
    const val TEAL = "teal"
    const val AMBER = "amber"
    const val MINT = "mint"
    const val DEFAULT = PURPLE
    val values = listOf(PURPLE, TEAL, AMBER, MINT)
}

private fun accentScheme(base: ColorScheme, dark: Boolean, accent: String): ColorScheme =
    when (accent) {
        ThemeAccent.TEAL -> if (dark) base.copy(
            primary = Color(0xFF5EEAD4), onPrimary = Color(0xFF042F2E),
            primaryContainer = Color(0xFF115E59), onPrimaryContainer = Color(0xFFCCFBF1),
            secondary = Color(0xFF2DD4BF), onSecondary = Color(0xFF042F2E),
            secondaryContainer = Color(0xFF134E4A), onSecondaryContainer = Color(0xFFCCFBF1),
            tertiary = Color(0xFF99F6E4), onTertiary = Color(0xFF042F2E)
        ) else base.copy(
            primary = Color(0xFF0D9488), onPrimary = Color(0xFFFFFFFF),
            primaryContainer = Color(0xFFCCFBF1), onPrimaryContainer = Color(0xFF042F2E),
            secondary = Color(0xFF0F766E), onSecondary = Color(0xFFFFFFFF),
            secondaryContainer = Color(0xFF99F6E4), onSecondaryContainer = Color(0xFF042F2E),
            tertiary = Color(0xFF14B8A6), onTertiary = Color(0xFFFFFFFF)
        )

        ThemeAccent.AMBER -> if (dark) base.copy(
            primary = Color(0xFFFCD34D), onPrimary = Color(0xFF451A03),
            primaryContainer = Color(0xFF92400E), onPrimaryContainer = Color(0xFFFEF3C7),
            secondary = Color(0xFFFBBF24), onSecondary = Color(0xFF451A03),
            secondaryContainer = Color(0xFF78350F), onSecondaryContainer = Color(0xFFFEF3C7),
            tertiary = Color(0xFFFDE68A), onTertiary = Color(0xFF451A03)
        ) else base.copy(
            primary = Color(0xFFD97706), onPrimary = Color(0xFFFFFFFF),
            primaryContainer = Color(0xFFFEF3C7), onPrimaryContainer = Color(0xFF451A03),
            secondary = Color(0xFFB45309), onSecondary = Color(0xFFFFFFFF),
            secondaryContainer = Color(0xFFFDE68A), onSecondaryContainer = Color(0xFF451A03),
            tertiary = Color(0xFFF59E0B), onTertiary = Color(0xFF451A03)
        )

        ThemeAccent.MINT -> if (dark) base.copy(
            primary = Color(0xFF6EE7B7), onPrimary = Color(0xFF022C22),
            primaryContainer = Color(0xFF065F46), onPrimaryContainer = Color(0xFFD1FAE5),
            secondary = Color(0xFF34D399), onSecondary = Color(0xFF022C22),
            secondaryContainer = Color(0xFF064E3B), onSecondaryContainer = Color(0xFFD1FAE5),
            tertiary = Color(0xFFA7F3D0), onTertiary = Color(0xFF022C22)
        ) else base.copy(
            primary = Color(0xFF059669), onPrimary = Color(0xFFFFFFFF),
            primaryContainer = Color(0xFFD1FAE5), onPrimaryContainer = Color(0xFF022C22),
            secondary = Color(0xFF047857), onSecondary = Color(0xFFFFFFFF),
            secondaryContainer = Color(0xFFA7F3D0), onSecondaryContainer = Color(0xFF022C22),
            tertiary = Color(0xFF10B981), onTertiary = Color(0xFF022C22)
        )

        else -> if (dark) base.copy(
            primary = Color(0xFFC4B5FD), onPrimary = Color(0xFF2E1065),
            primaryContainer = Color(0xFF5B21B6), onPrimaryContainer = Color(0xFFEDE9FE),
            secondary = Color(0xFFA78BFA), onSecondary = Color(0xFF1E1B4B),
            secondaryContainer = Color(0xFF4C1D95), onSecondaryContainer = Color(0xFFEDE9FE),
            tertiary = Color(0xFFD8B4FE), onTertiary = Color(0xFF2E1065)
        ) else base.copy(
            primary = Color(0xFF7C3AED), onPrimary = Color(0xFFFFFFFF),
            primaryContainer = Color(0xFFEDE9FE), onPrimaryContainer = Color(0xFF2E1065),
            secondary = Color(0xFF6D28D9), onSecondary = Color(0xFFFFFFFF),
            secondaryContainer = Color(0xFFDDD6FE), onSecondaryContainer = Color(0xFF1E1B4B),
            tertiary = Color(0xFFA855F7), onTertiary = Color(0xFFFFFFFF)
        )
    }

// Semantic Colors
val colorPing = Color(0xFF009966) // Green
val colorPingRed = Color(0xFFFF0099) // Pink Red
val colorConfigType = Color(0xFFf97910) // Orange
val colorFabActive = Color(0xFFf97910) // Orange
val colorFabInactiveLight = Color(0xFF9C9C9C) // Gray
val colorFabInactiveDark = Color(0xFF646464) // Dark Gray
val dividerColorLight = Color(0xFFE0E0E0) // Light Gray
val dividerColorDark = Color(0xFF424242) // Dark Gray

// Toast Colors 85%
val toastNormalBgLight = Color(0xD9353A3E) // Dark Gray
val toastNormalBgDark = Color(0xD94A4F54) // Darker Gray
val toastSuccessBg = Color(0xD9388E3C) // Green
val toastErrorBg = Color(0xD9D50000) // Red
val toastInfoBg = Color(0xD93F51B5) // Indigo Blue
val toastIconCircleBg = Color(0x33FFFFFF) // Semi-transparent White
val toastTextColor = Color.White // White

object ThemeManager {
    private val _themeMode = MutableStateFlow(
        MmkvManager.decodeSettingsString(AppConfig.PREF_UI_MODE_NIGHT, "0") ?: "0"
    )
    val themeMode: StateFlow<String> = _themeMode.asStateFlow()

    private val _dynamicColorEnabled = MutableStateFlow(
        MmkvManager.decodeSettingsBool(AppConfig.PREF_DYNAMIC_COLOR, false)
    )
    val dynamicColorEnabled: StateFlow<Boolean> = _dynamicColorEnabled.asStateFlow()

    private val _themeAccent = MutableStateFlow(
        MmkvManager.decodeSettingsString(AppConfig.PREF_THEME_COLOR, ThemeAccent.DEFAULT)
            ?: ThemeAccent.DEFAULT
    )
    val themeAccent: StateFlow<String> = _themeAccent.asStateFlow()

    fun setThemeMode(mode: String) {
        MmkvManager.encodeSettings(AppConfig.PREF_UI_MODE_NIGHT, mode)
        _themeMode.value = mode
    }

    fun setDynamicColorEnabled(enabled: Boolean) {
        MmkvManager.encodeSettings(AppConfig.PREF_DYNAMIC_COLOR, enabled)
        _dynamicColorEnabled.value = enabled
    }

    fun setThemeAccent(accent: String) {
        val normalized = if (accent in ThemeAccent.values) accent else ThemeAccent.DEFAULT
        MmkvManager.encodeSettings(AppConfig.PREF_THEME_COLOR, normalized)
        _themeAccent.value = normalized
    }

    fun refresh() {
        _themeMode.value =
            MmkvManager.decodeSettingsString(AppConfig.PREF_UI_MODE_NIGHT, "0") ?: "0"
        _dynamicColorEnabled.value =
            MmkvManager.decodeSettingsBool(AppConfig.PREF_DYNAMIC_COLOR, false)
        _themeAccent.value =
            MmkvManager.decodeSettingsString(AppConfig.PREF_THEME_COLOR, ThemeAccent.DEFAULT)
                ?: ThemeAccent.DEFAULT
    }
}

@Composable
fun resolveDarkTheme(): Boolean {
    val mode by ThemeManager.themeMode.collectAsState()
    return when (mode) {
        "1" -> false
        "2" -> true
        else -> isSystemInDarkTheme()
    }
}

val LocalDarkTheme = compositionLocalOf { false }

@Composable
fun AppTheme(
    darkTheme: Boolean = resolveDarkTheme(),
    content: @Composable () -> Unit
) {
    val dynamicColor by ThemeManager.dynamicColorEnabled.collectAsState()
    val accent by ThemeManager.themeAccent.collectAsState()
    val context = LocalContext.current
    val colorScheme = if (dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
    } else {
        val base = if (darkTheme) DarkColor else LightColor
        accentScheme(base, darkTheme, accent)
    }
    val snackbarController = rememberAppSnackbarController()

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val activity = view.context as? Activity ?: return@SideEffect
            val window = activity.window
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    CompositionLocalProvider(
        LocalDarkTheme provides darkTheme,
        LocalAppSnackbar provides snackbarController
    ) {
        MaterialTheme(
            colorScheme = colorScheme
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                AppSnackbarBridge(controller = snackbarController)
                content()
                AppSnackbarHost(hostState = snackbarController.hostState)
            }
        }
    }
}
