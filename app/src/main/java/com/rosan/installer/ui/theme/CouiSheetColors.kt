// SPDX-License-Identifier: GPL-3.0-only
// Copyright (C) 2026 InstallerX Revived contributors
package com.rosan.installer.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import io.github.suqi8.coui.kmp.basic.CardColors
import io.github.suqi8.coui.kmp.basic.CardDefaults
import io.github.suqi8.coui.kmp.theme.COUITheme
import io.github.suqi8.coui.kmp.theme.COUITheme.isDynamicColor

@Composable
fun couiSheetCardColor(): Color = if (isDynamicColor) {
    COUITheme.colorScheme.cardBackground
} else if (InstallerTheme.isDark) {
    io.github.suqi8.coui.kmp.theme.COUITheme.colorScheme.cardBackground
} else {
    Color.White
}

@Composable
fun couiSheetCardColors(contentColor: Color = COUITheme.colorScheme.labelPrimary): CardColors = CardColors(
    pressedColor = COUITheme.colorScheme.cardPressed,
    color = couiSheetCardColor(),
    contentColor = contentColor,
)

@Composable
fun couiInstallerSheetCardColors(): CardColors = CardDefaults.defaultColors(
    color = COUITheme.colorScheme.secondaryContainer,
)
