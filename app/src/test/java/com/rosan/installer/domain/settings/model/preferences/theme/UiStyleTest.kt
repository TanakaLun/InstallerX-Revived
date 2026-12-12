// SPDX-License-Identifier: GPL-3.0-only
// Copyright (C) 2026 InstallerX Revived contributors
package com.rosan.installer.domain.settings.model.preferences.theme

import kotlin.test.Test
import kotlin.test.assertEquals

class UiStyleTest {
    @Test
    fun legacyChoiceIsUsedOnlyWhenNewSettingIsAbsent() {
        assertEquals(UiStyle.MATERIAL, UiStyle.fromStoredValue(null))
        assertEquals(UiStyle.MIUIX, UiStyle.fromStoredValue(null, legacyMiuix = true))
        assertEquals(UiStyle.COUI, UiStyle.fromStoredValue("COUI", legacyMiuix = true))
        assertEquals(UiStyle.MATERIAL, UiStyle.fromStoredValue("MATERIAL", legacyMiuix = true))
    }

    @Test
    fun allFamiliesRoundTripAndUnknownValuesFallBack() {
        UiStyle.entries.forEach { assertEquals(it, UiStyle.fromStoredValue(it.name)) }
        assertEquals(UiStyle.MATERIAL, UiStyle.fromStoredValue("unknown", legacyMiuix = true))
    }
}
