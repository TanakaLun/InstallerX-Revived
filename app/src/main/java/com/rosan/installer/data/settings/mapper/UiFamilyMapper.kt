// SPDX-License-Identifier: GPL-3.0-only
// Copyright (C) 2026 InstallerX Revived contributors
package com.rosan.installer.data.settings.mapper

import com.rosan.installer.domain.settings.model.preferences.theme.UiFamily

/**
 * Resolve the stored UI family.
 *
 * Read the former COUI [legacyStyle] before falling back to the original boolean preference.
 */
internal fun resolveUiFamily(storedFamily: String?, legacyUseMiuix: Boolean?, legacyStyle: String? = null): UiFamily = UiFamily.fromValueOrNull(storedFamily)
    ?: UiFamily.fromValueOrNull(if (legacyStyle == "MATERIAL") "MATERIAL3" else legacyStyle)
    ?: if (legacyUseMiuix == true) UiFamily.MIUIX else UiFamily.MATERIAL3

/** The value written to the legacy Miuix key so older versions and their restores keep the same UI family. */
internal fun UiFamily.toLegacyUseMiuix(): Boolean = this == UiFamily.MIUIX
