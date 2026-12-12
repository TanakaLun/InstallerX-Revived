// SPDX-License-Identifier: GPL-3.0-only
// Copyright (C) 2026 InstallerX Revived contributors
package com.rosan.installer.ui.theme

import android.os.Build
import androidx.activity.ComponentActivity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.colorResource
import androidx.core.view.WindowCompat
import com.rosan.installer.domain.settings.model.preferences.theme.PaletteStyle
import com.rosan.installer.domain.settings.model.preferences.theme.ThemeColorSpec
import com.rosan.installer.domain.settings.model.preferences.theme.ThemeMode
import io.github.suqi8.coui.kmp.theme.COUITheme
import io.github.suqi8.coui.kmp.theme.ColorSchemeMode
import io.github.suqi8.coui.kmp.theme.ThemeController
import io.github.suqi8.coui.kmp.theme.ThemePaletteStyle
import io.github.suqi8.coui.kmp.theme.ThemeColorSpec as CouiColorSpec

@Composable
fun InstallerCouiTheme(
    themeMode: ThemeMode,
    useMiuixMonet: Boolean,
    seedColor: Color,
    paletteStyle: PaletteStyle,
    colorSpec: ThemeColorSpec,
    darkTheme: Boolean = isSystemInDarkTheme(),
    useDynamicColor: Boolean = false,
    compatStatusBarColor: Boolean = true,
    useAmoled: Boolean = false,
    content: @Composable () -> Unit,
) {
    val view = LocalView.current
    if (compatStatusBarColor && !view.isInEditMode) {
        SideEffect {
            (view.context as? ComponentActivity)?.window?.let { window ->
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
            }
        }
    }
    val keyColor = if (useDynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        colorResource(android.R.color.system_accent1_500)
    } else {
        seedColor
    }
    val mode = when (themeMode) {
        ThemeMode.SYSTEM -> if (useMiuixMonet) ColorSchemeMode.MonetSystem else ColorSchemeMode.System
        ThemeMode.LIGHT -> if (useMiuixMonet) ColorSchemeMode.MonetLight else ColorSchemeMode.Light
        ThemeMode.DARK -> if (useMiuixMonet) ColorSchemeMode.MonetDark else ColorSchemeMode.Dark
    }
    // COUI has no Cmf/SPEC_2026 palette. Keep the saved preference for the other families.
    val style = ThemePaletteStyle.entries.firstOrNull { it.name == paletteStyle.name } ?: ThemePaletteStyle.TonalSpot
    val spec = if (colorSpec == ThemeColorSpec.SPEC_2021) CouiColorSpec.Spec2021 else CouiColorSpec.Spec2025
    val controller = remember(mode, keyColor, style, spec, darkTheme) {
        ThemeController(colorSchemeMode = mode, keyColor = keyColor, paletteStyle = style, colorSpec = spec, isDark = darkTheme)
    }
    COUITheme(controller = controller) {
        val colors = COUITheme.colorScheme
        COUITheme(colors = if (useAmoled && darkTheme) colors.copy(background = Color.Black, backgroundWithCard = Color.Black) else colors) {
            content()
        }
    }
}
