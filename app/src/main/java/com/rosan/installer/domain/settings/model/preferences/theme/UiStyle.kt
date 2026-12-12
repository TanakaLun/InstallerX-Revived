// SPDX-License-Identifier: GPL-3.0-only
// Copyright (C) 2026 InstallerX Revived contributors
package com.rosan.installer.domain.settings.model.preferences.theme

/** The presentation family; independent of light/dark mode and navigation animation. */
enum class UiStyle {
    MATERIAL,
    MIUIX,
    COUI,
    ;

    companion object {
        fun fromStoredValue(value: String?, legacyMiuix: Boolean = false): UiStyle =
            if (value == null) {
                if (legacyMiuix) MIUIX else MATERIAL
            } else {
                entries.firstOrNull { it.name == value } ?: MATERIAL
            }
    }
}
