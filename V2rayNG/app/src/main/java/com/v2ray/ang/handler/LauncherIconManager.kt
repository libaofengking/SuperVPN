package com.v2ray.ang.handler

import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager
import com.v2ray.ang.R
import com.v2ray.ang.ui.compose.ThemeAccent

/**
 * 桌面图标跟随主题切换。
 *
 * 四个 activity-alias 各带一套自适应图标，运行时只启用当前主题对应的那个。
 * 先启用目标别名、再禁用其余别名，避免出现“桌面无图标”的中间态。
 * 别名类名使用 namespace（com.v2ray.ang），与 applicationId 无关。
 */
object LauncherIconManager {

    private val aliasByAccent = mapOf(
        ThemeAccent.PURPLE to "com.v2ray.ang.LauncherPurple",
        ThemeAccent.TEAL to "com.v2ray.ang.LauncherTeal",
        ThemeAccent.AMBER to "com.v2ray.ang.LauncherAmber",
        ThemeAccent.MINT to "com.v2ray.ang.LauncherMint",
    )

    /** 按主题启用对应别名，其余全部禁用。包管理器调用，勿在主线程直接调用。 */
    fun apply(context: Context, accent: String) {
        val normalized = if (accent in ThemeAccent.values) accent else ThemeAccent.DEFAULT
        val target = aliasByAccent[normalized] ?: return
        val pm = context.packageManager
        setEnabled(context, pm, target, true)
        aliasByAccent.values.forEach { alias ->
            if (alias != target) setEnabled(context, pm, alias, false)
        }
    }

    /**
     * 抽屉顶部的 Logo 跟随主题。
     *
     * 用 drawable-nodpi 下的透明底彩色盾牌：mipmap 里的自适应图标 XML 不能被
     * Compose painterResource 解析（只接受 VectorDrawable 或位图）。
     * 前景层是白色盾牌，浅色主题下会与背景同色，故单独出这套 Logo 资源。
     */
    fun logoRes(accent: String): Int = when (accent) {
        ThemeAccent.TEAL -> R.drawable.ic_logo_teal
        ThemeAccent.AMBER -> R.drawable.ic_logo_amber
        ThemeAccent.MINT -> R.drawable.ic_logo_mint
        else -> R.drawable.ic_logo_purple
    }

    private fun setEnabled(
        context: Context,
        pm: PackageManager,
        alias: String,
        enabled: Boolean
    ) {
        val component = ComponentName(context.packageName, alias)
        val state = if (enabled) {
            PackageManager.COMPONENT_ENABLED_STATE_ENABLED
        } else {
            PackageManager.COMPONENT_ENABLED_STATE_DISABLED
        }
        if (pm.getComponentEnabledSetting(component) != state) {
            pm.setComponentEnabledSetting(component, state, PackageManager.DONT_KILL_APP)
        }
    }
}
