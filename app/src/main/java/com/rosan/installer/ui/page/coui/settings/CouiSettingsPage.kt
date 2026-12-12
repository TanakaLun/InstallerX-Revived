// SPDX-License-Identifier: GPL-3.0-only
// Copyright (C) 2026 InstallerX Revived contributors
package com.rosan.installer.ui.page.coui.settings

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.rosan.installer.R
import com.rosan.installer.ui.icons.AppIcons
import com.rosan.installer.ui.navigation.*
import com.rosan.installer.ui.page.coui.settings.config.all.CouiAllPage
import com.rosan.installer.ui.page.coui.settings.history.CouiHistoryPage
import com.rosan.installer.ui.page.coui.settings.home.CouiHomePage
import com.rosan.installer.ui.page.coui.settings.preferred.CouiPreferredPage
import com.rosan.installer.ui.theme.LocalWindowLayoutInfo
import com.rosan.installer.ui.theme.WindowLayoutType
import io.github.suqi8.coui.kmp.basic.*
import io.github.suqi8.coui.kmp.blur.LayerBackdrop
import io.github.suqi8.coui.kmp.blur.layerBackdrop

@Composable
fun CouiMainLayout(
    configCount: Int,
    mainPagerState: MainPagerState,
    navigationItems: List<NavigationItem>,
    snackbarHostState: SnackbarHostState,
    backdrop: LayerBackdrop?,
) {
    val navigator = LocalNavigator.current
    val layout = LocalWindowLayoutInfo.current
    val wide = layout.type == WindowLayoutType.EXPANDED || layout.showNavigationRail
    Row(Modifier.fillMaxSize()) {
        if (wide) {
            NavigationRail {
                navigationItems.forEachIndexed { index, item ->
                    NavigationRailItem(selected = mainPagerState.selectedPage == index,
                        onClick = { mainPagerState.animateToPage(index) }, icon = item.icon, label = item.label)
                }
            }
        }
        Scaffold(
            modifier = Modifier.weight(1f).fillMaxHeight(),
            bottomBar = {
                if (!wide) {
                    NavigationBar {
                        navigationItems.forEachIndexed { index, item ->
                            NavigationBarItem(selected = mainPagerState.selectedPage == index,
                                onClick = { mainPagerState.animateToPage(index) }, icon = item.icon, label = item.label)
                        }
                    }
                }
            },
            snackbarHost = { SnackbarHost(state = snackbarHostState) },
            floatingActionButton = {
                if (mainPagerState.selectedPage == 1) {
                    FloatingActionButton(onClick = { navigator.push(Route.EditConfig(-1)) }) {
                        Icon(imageVector = AppIcons.Add, contentDescription = stringResource(R.string.add))
                    }
                }
            },
        ) { padding ->
            SettingsPagerContent(configCount = configCount, mainPagerState = mainPagerState,
                navigationItems = navigationItems, snackbarHostState = snackbarHostState,
                modifier = Modifier.fillMaxSize(), outerPadding = padding, useFloatingBottomBar = false,
                useOs4 = false, floatingBackdrop = backdrop, couiBackdrop = backdrop)
        }
    }
}

@Composable
private fun SettingsPagerContent(
    configCount: Int,
    modifier: Modifier = Modifier,
    mainPagerState: MainPagerState,
    navigationItems: List<NavigationItem>,
    snackbarHostState: SnackbarHostState,
    outerPadding: PaddingValues,
    useFloatingBottomBar: Boolean,
    useOs4: Boolean,
    floatingBackdrop: LayerBackdrop?,
    couiBackdrop: LayerBackdrop?,
) {
    HorizontalPager(
        state = mainPagerState.pagerState,
        userScrollEnabled = true,
        overscrollEffect = null,
        beyondViewportPageCount = 1,
        modifier = modifier
            .then(if (useFloatingBottomBar && floatingBackdrop != null) Modifier.layerBackdrop(floatingBackdrop) else Modifier)
            .then(if (!useFloatingBottomBar && couiBackdrop != null) Modifier.layerBackdrop(couiBackdrop) else Modifier),
    ) { page ->
        val useBlur = floatingBackdrop != null && couiBackdrop != null
        when (page) {
            0 -> CouiHomePage(
                enableBlur = useBlur,
                useOs4 = useOs4,
                title = navigationItems[page].label,
                configCount = configCount,
                outerPadding = outerPadding,
                snackbarHostState = snackbarHostState,
                onNavigateToProfiles = { mainPagerState.animateToPage(1) },
            )

            1 -> CouiAllPage(
                enableBlur = useBlur,
                useOs4 = useOs4,
                title = navigationItems[page].label,
                outerPadding = outerPadding,
                snackbarHostState = snackbarHostState,
            )

            2 -> CouiHistoryPage(
                enableBlur = useBlur,
                useOs4 = useOs4,
                title = navigationItems[page].label,
                outerPadding = outerPadding,
            )

            3 -> CouiPreferredPage(
                enableBlur = useBlur,
                useOs4 = useOs4,
                title = navigationItems[page].label,
                outerPadding = outerPadding,
                snackbarHostState = snackbarHostState,
            )
        }
    }
}
