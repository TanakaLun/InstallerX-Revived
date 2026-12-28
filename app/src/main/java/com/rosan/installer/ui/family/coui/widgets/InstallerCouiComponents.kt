// SPDX-License-Identifier: GPL-3.0-only
// Copyright (C) 2026 InstallerX Revived contributors
package com.rosan.installer.ui.family.coui.widgets

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.rosan.installer.ui.miuix.icons.AppMiuixIcons
import com.rosan.installer.ui.theme.getCouiAppBarColor
import com.rosan.installer.ui.theme.installerCouiBlurEffect
import com.rosan.installer.ui.theme.rememberCouiBlurBackdrop
import com.rosan.installer.ui.theme.rememberCouiPopupMaterialBlur
import io.github.suqi8.coui.kmp.basic.BasicComponentDefaults
import io.github.suqi8.coui.kmp.basic.DropdownItem
import io.github.suqi8.coui.kmp.basic.IconButton
import io.github.suqi8.coui.kmp.basic.Scaffold
import io.github.suqi8.coui.kmp.basic.ScrollBehavior
import io.github.suqi8.coui.kmp.basic.Snackbar
import io.github.suqi8.coui.kmp.basic.SnackbarDefaults
import io.github.suqi8.coui.kmp.basic.SnackbarHost
import io.github.suqi8.coui.kmp.basic.SnackbarHostState
import io.github.suqi8.coui.kmp.basic.TopAppBar
import io.github.suqi8.coui.kmp.basic.glowScrollOffsetPx
import io.github.suqi8.coui.kmp.blur.LayerBackdrop
import io.github.suqi8.coui.kmp.blur.TopAppBarGlow
import io.github.suqi8.coui.kmp.blur.layerBackdrop
import io.github.suqi8.coui.kmp.effect.LocalPopupMaterialBlur
import io.github.suqi8.coui.kmp.preference.WindowSpinnerPreference
import io.github.suqi8.coui.kmp.theme.COUITheme

internal data class CouiComponentScope(val contentBackdrop: LayerBackdrop? = null) {
    val useOs4: Boolean get() = false
    val contentBackdropModifier: Modifier get() = contentBackdrop?.let { Modifier.layerBackdrop(it) } ?: Modifier
    val pageBackdropModifier: Modifier get() = Modifier
}

private val LocalCouiComponentScope = compositionLocalOf { CouiComponentScope() }

@Composable
internal fun InstallerCouiComponentHost(
    useOs4: Boolean = false,
    useBlur: Boolean,
    modifier: Modifier = Modifier,
    popupInRootScaffold: Boolean = true,
    containerColor: Color = COUITheme.colorScheme.backgroundWithCard,
    content: @Composable (CouiComponentScope) -> Unit,
) {
    val backdrop = rememberCouiBlurBackdrop(useBlur)
    val scope = remember(backdrop) { CouiComponentScope(backdrop) }
    CompositionLocalProvider(
        LocalCouiComponentScope provides scope,
        LocalPopupMaterialBlur provides rememberCouiPopupMaterialBlur(backdrop),
    ) {
        Scaffold(modifier = modifier, containerColor = containerColor, contentWindowInsets = WindowInsets(0)) {
            content(scope)
        }
    }
}

@Composable
internal fun InstallerCouiSnackbarHost(state: SnackbarHostState) {
    SnackbarHost(state = state) { data ->
        val hasControls = data.visuals.withDismissAction || !data.visuals.actionLabel.isNullOrEmpty()
        Snackbar(
            data = data,
            singleLineCornerRadius = if (hasControls) SnackbarDefaults.CornerRadius else SnackbarDefaults.SingleLineCornerRadius,
            insideMargin = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
        )
    }
}

@Composable
internal fun InstallerCouiTopAppBar(
    title: String,
    isContentScrolled: Boolean? = null,
    modifier: Modifier = Modifier,
    useOs4: Boolean = false,
    backdrop: LayerBackdrop? = LocalCouiComponentScope.current.contentBackdrop,
    scrollBehavior: ScrollBehavior? = null,
    persistentProgressiveBlur: Boolean = true,
    navigationIcon: @Composable () -> Unit = {},
    actions: @Composable RowScope.() -> Unit = {},
) {
    val colors = COUITheme.colorScheme
    val glow: (@Composable BoxScope.() -> Unit)? = if (backdrop != null) {
        {
            TopAppBarGlow(
                backdrop = backdrop,
                scrollOffsetPx = scrollBehavior?.glowScrollOffsetPx() ?: if (isContentScrolled == true) Float.MAX_VALUE else 0f,
                isDark = colors.isDark,
                baseColor = colors.backgroundWithCard,
                enabled = true,
            )
        }
    } else {
        null
    }
    TopAppBar(
        title = title,
        modifier = modifier,
        glow = glow,
        color = backdrop.getCouiAppBarColor(),
        scrollBehavior = scrollBehavior,
        navigationIcon = navigationIcon,
        actions = actions,
    )
}

@Composable
internal fun InstallerCouiBackdropSurface(backdrop: LayerBackdrop?, modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    CompositionLocalProvider(LocalPopupMaterialBlur provides rememberCouiPopupMaterialBlur(backdrop)) {
        Box(modifier.then(backdrop?.let { Modifier.layerBackdrop(it) } ?: Modifier)) { content() }
    }
}

@Composable
internal fun InstallerCouiProgressiveAppBarSurface(backdrop: LayerBackdrop?, modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Box(modifier.installerCouiBlurEffect(backdrop)) { content() }
}

@Composable
internal fun InstallerCouiBackButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    iconTint: Color = COUITheme.colorScheme.labelPrimary,
    surfaceAlpha: Float = 1f,
) {
    CouiBackButton(onClick = onClick, modifier = modifier, icon = icon ?: AppMiuixIcons.Back, iconTint = iconTint)
}

@Composable
internal fun InstallerCouiTopBarIconButton(onClick: () -> Unit, modifier: Modifier = Modifier, surfaceAlpha: Float = 1f, content: @Composable () -> Unit) {
    IconButton(onClick = onClick, modifier = modifier, content = content)
}

@Composable
internal fun InstallerCouiSpinnerPreference(
    items: List<DropdownItem>,
    selectedIndex: Int,
    title: String,
    onSelectedIndexChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
    summary: String? = null,
    enabled: Boolean = true,
    showValue: Boolean = true,
    insideMargin: PaddingValues = BasicComponentDefaults.InsideMargin,
) {
    WindowSpinnerPreference(
        items = items, selectedIndex = selectedIndex, title = title, onSelectedIndexChange = onSelectedIndexChange,
        modifier = modifier, summary = summary, enabled = enabled, showValue = showValue, insideMargin = insideMargin,
    )
}
