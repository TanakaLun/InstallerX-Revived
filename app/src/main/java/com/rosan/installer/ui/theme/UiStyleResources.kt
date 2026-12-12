// SPDX-License-Identifier: GPL-3.0-only
// Copyright (C) 2026 InstallerX Revived contributors
package com.rosan.installer.ui.theme

import androidx.annotation.StringRes
import com.rosan.installer.R
import com.rosan.installer.domain.settings.model.preferences.theme.UiStyle

val UiStyle.titleRes: Int
    @StringRes get() = when (this) {
        UiStyle.MATERIAL -> R.string.theme_settings_google_ui
        UiStyle.MIUIX -> R.string.theme_settings_miuix_ui
        UiStyle.COUI -> R.string.theme_settings_coui_ui
    }

val UiStyle.descriptionRes: Int
    @StringRes get() = when (this) {
        UiStyle.MATERIAL -> R.string.theme_settings_google_ui_desc
        UiStyle.MIUIX -> R.string.theme_settings_miuix_ui_desc
        UiStyle.COUI -> R.string.theme_settings_coui_ui_desc
    }
