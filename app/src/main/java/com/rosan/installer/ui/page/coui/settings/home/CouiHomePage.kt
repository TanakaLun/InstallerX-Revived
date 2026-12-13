// SPDX-License-Identifier: GPL-3.0-only
// Copyright (C) 2026 InstallerX Revived contributors
package com.rosan.installer.ui.page.coui.settings.home

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rosan.installer.R
import com.rosan.installer.core.env.DeviceConfig
import com.rosan.installer.domain.settings.model.config.Authorizer
import com.rosan.installer.domain.settings.model.preferences.RootMode
import com.rosan.installer.ui.icons.AppIcons
import com.rosan.installer.ui.navigation.LocalNavigator
import com.rosan.installer.ui.navigation.Route
import com.rosan.installer.ui.page.coui.widgets.InstallerCouiBackdropSurface
import com.rosan.installer.ui.page.coui.widgets.InstallerCouiTopAppBar
import com.rosan.installer.ui.page.main.settings.home.HomePageViewAction
import com.rosan.installer.ui.page.main.settings.home.HomePageViewEvent
import com.rosan.installer.ui.page.main.settings.home.HomePageViewModel
import com.rosan.installer.ui.page.main.settings.home.HomePageViewState
import com.rosan.installer.ui.page.main.widget.util.OnLifecycleEvent
import com.rosan.installer.ui.theme.rememberCouiBlurBackdrop
import io.github.suqi8.coui.kmp.basic.BasicComponent
import io.github.suqi8.coui.kmp.basic.COUIScrollBehavior
import io.github.suqi8.coui.kmp.basic.Card
import io.github.suqi8.coui.kmp.basic.CardDefaults
import io.github.suqi8.coui.kmp.basic.Icon
import io.github.suqi8.coui.kmp.basic.Scaffold
import io.github.suqi8.coui.kmp.basic.SnackbarHostState
import io.github.suqi8.coui.kmp.basic.Text
import io.github.suqi8.coui.kmp.theme.COUITheme
import io.github.suqi8.coui.kmp.utils.overScrollVertical
import io.github.suqi8.coui.kmp.utils.scrollEndHaptic
import org.koin.androidx.compose.koinViewModel

@Composable
fun CouiHomePage(
    enableBlur: Boolean,
    useOs4: Boolean = false,
    viewModel: HomePageViewModel = koinViewModel(),
    title: String,
    configCount: Int = 0,
    outerPadding: PaddingValues,
    snackbarHostState: SnackbarHostState,
    onNavigateToProfiles: () -> Unit = {},
) {
    val navigator = LocalNavigator.current
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    val uiState by viewModel.state.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()
    val isContentScrolled by remember { derivedStateOf { listState.canScrollBackward } }
    val scrollBehavior = COUIScrollBehavior()
    val layoutDirection = LocalLayoutDirection.current

    OnLifecycleEvent(event = Lifecycle.Event.ON_RESUME) {
        viewModel.dispatch(HomePageViewAction.RefreshActivateStatus)
    }

    @SuppressLint("LocalContextGetResourceValueCall")
    LaunchedEffect(Unit) {
        viewModel.uiEvents.collect { event ->
            when (event) {
                is HomePageViewEvent.ShowDefaultInstallerResult -> {
                    snackbarHostState.showSnackbar(context.getString(event.messageResId))
                }

                is HomePageViewEvent.ShowDefaultInstallerErrorDetail -> {
                    snackbarHostState.showSnackbar(context.getString(event.titleResId))
                }
            }
        }
    }

    val backdrop = rememberCouiBlurBackdrop(enableBlur)

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            InstallerCouiTopAppBar(
                useOs4 = useOs4,
                backdrop = backdrop,
                isContentScrolled = isContentScrolled,
                title = title,
                scrollBehavior = scrollBehavior,
            )
        },
    ) { innerPadding ->
        InstallerCouiBackdropSurface(
            backdrop = backdrop,
            modifier = Modifier.fillMaxSize(),
        ) {
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .scrollEndHaptic()
                    .overScrollVertical()
                    .nestedScroll(scrollBehavior.nestedScrollConnection),
                contentPadding = PaddingValues(
                    start = innerPadding.calculateStartPadding(layoutDirection) + 16.dp,
                    top = innerPadding.calculateTopPadding() + 16.dp,
                    end = innerPadding.calculateEndPadding(layoutDirection) + 16.dp,
                    bottom = outerPadding.calculateBottomPadding(),
                ),
                overscrollEffect = null,
            ) {
                item {
                    CouiStatusGrid(
                        uiState = uiState,
                        configCount = configCount,
                        onInstallerClick = { navigator.push(Route.DefaultInstaller) },
                        onAuthorizersClick = { navigator.push(Route.Priv) },
                        onProfilesClick = onNavigateToProfiles,
                    )
                }

                item {
                    Card(modifier = Modifier.padding(vertical = 16.dp)) {
                        BasicComponent(
                            title = stringResource(R.string.home_device_info_model),
                            summary = uiState.deviceName,
                        )
                        BasicComponent(
                            title = stringResource(R.string.home_device_info_system),
                            summary = DeviceConfig.systemVersion,
                        )
                        val isCustomizeAuthorizer = uiState.globalAuthorizer == Authorizer.Customize
                        val authorizerText = when {
                            isCustomizeAuthorizer ->
                                uiState.customizeAuthorizer
                                    .takeIf { it.isNotBlank() }
                                    ?.let { stringResource(R.string.config_authorizer_command_desc, it) }
                                    ?: stringResource(R.string.config_authorizer_customize)

                            uiState.isSystemApp -> stringResource(R.string.working_status_system_installer)

                            uiState.globalAuthorizer == Authorizer.Shizuku -> {
                                stringResource(R.string.config_authorizer_shizuku) + " " + when {
                                    uiState.shizukuAuthorized -> "(${uiState.shizukuMode.desc})"
                                    uiState.shizukuAvailable -> "(${stringResource(R.string.shizuku_not_authorized)})"
                                    else -> "(${stringResource(R.string.shizuku_not_available)})"
                                }
                            }

                            uiState.globalAuthorizer == Authorizer.Root -> {
                                stringResource(R.string.config_authorizer_root) + " " + if (uiState.rootMode != RootMode.None) {
                                    "(${uiState.rootMode.name})"
                                } else {
                                    "(${stringResource(R.string.unavailable)})"
                                }
                            }

                            uiState.globalAuthorizer == Authorizer.Dhizuku -> {
                                stringResource(R.string.config_authorizer_dhizuku) + " " + when {
                                    uiState.dhizukuAuthorized -> "(${stringResource(R.string.activate)})"
                                    uiState.dhizukuAvailable -> "(${stringResource(R.string.dhizuku_not_authorized)})"
                                    else -> "(${stringResource(R.string.dhizuku_not_available)})"
                                }
                            }

                            else -> stringResource(uiState.globalAuthorizer.displayNameRes)
                        }
                        BasicComponent(
                            title = stringResource(R.string.home_device_info_active_authorizer),
                            summary = authorizerText,
                        )
                        BasicComponent(
                            title = stringResource(R.string.home_device_info_default_installer),
                            summary = uiState.defaultInstaller,
                        )
                    }
                }

                item {
                    Card(modifier = Modifier.padding(bottom = 16.dp)) {
                        BasicComponent(
                            title = stringResource(R.string.home_learn_more_installerx_title),
                            summary = stringResource(R.string.home_learn_more_installerx_desc),
                            endActions = {
                                Icon(
                                    painter = painterResource(id = R.drawable.ic_link_icon),
                                    contentDescription = null,
                                )
                            },
                            onClick = { uriHandler.openUri("https://wxxsfxyzm.github.io/InstallerX-Revived-Website/") },
                        )
                    }
                }

                item { Spacer(modifier = Modifier.navigationBarsPadding()) }
            }
        }
    }
}

@Composable
private fun CouiStatusGrid(
    uiState: HomePageViewState,
    configCount: Int,
    onInstallerClick: () -> Unit,
    onAuthorizersClick: () -> Unit,
    onProfilesClick: () -> Unit,
) {
    val isActive = uiState.isDefaultInstaller || uiState.isSystemApp
    val isSystemInstallerActive = uiState.isSystemApp && uiState.globalAuthorizer == Authorizer.None

    val colors = COUITheme.colorScheme
    val statusColor = if (isActive) colors.primary else colors.error
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.defaultColors(color = if (isActive) colors.secondaryContainer else colors.errorTextBg),
            onClick = onInstallerClick,
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Icon(
                    imageVector = if (isActive) AppIcons.Active else Icons.Rounded.ErrorOutline,
                    contentDescription = null,
                    modifier = Modifier.size(40.dp),
                    tint = statusColor,
                )
                Text(
                    text = stringResource(
                        when {
                            uiState.isSystemApp -> R.string.working_status_system_installer
                            uiState.isDefaultInstaller -> R.string.working_status_default_installer
                            else -> R.string.working_status_not_default_installer
                        },
                    ),
                    style = COUITheme.textStyles.headlineS,
                    color = colors.labelPrimary,
                )
                Text(
                    text = stringResource(
                        when {
                            uiState.isSystemApp -> R.string.working_status_system_installer_desc
                            uiState.isDefaultInstaller -> R.string.working_status_default_installer_desc
                            else -> R.string.working_status_not_default_installer_click_details
                        },
                    ),
                    style = COUITheme.textStyles.bodyM,
                    color = colors.labelSecondary,
                )
                if (!isSystemInstallerActive) {
                    Text(
                        text = stringResource(uiState.globalAuthorizer.displayNameRes),
                        style = COUITheme.textStyles.bodyM,
                        color = statusColor,
                    )
                }
            }
        }

        // Two smaller cards placed flat on the second row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            CouiStatCard(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                title = stringResource(R.string.home_stat_authorizers),
                value = uiState.availableAuthorizerCount.toString(),
                onClick = onAuthorizersClick,
            )
            CouiStatCard(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                title = stringResource(R.string.home_stat_profiles),
                value = configCount.toString(),
                onClick = onProfilesClick,
            )
        }
    }
}

@Composable
private fun CouiStatCard(modifier: Modifier = Modifier, title: String, value: String, onClick: () -> Unit) {
    Card(
        modifier = modifier,
        insideMargin = PaddingValues(16.dp),
        onClick = onClick,
        showIndication = true,
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.Start,
        ) {
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = title,
                fontWeight = FontWeight.Medium,
                fontSize = 15.sp,
                color = COUITheme.colorScheme.labelSecondaryVariant,
            )
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = value,
                fontSize = 26.sp,
                fontWeight = FontWeight.SemiBold,
                color = COUITheme.colorScheme.labelPrimary,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CouiStatusGridPreview() {
    val uiState = HomePageViewState(
        isDefaultInstaller = true,
        availableAuthorizerCount = 3,
        isSystemApp = false,
    )
    CouiStatusGrid(
        uiState = uiState,
        configCount = 5,
        onInstallerClick = {},
        onAuthorizersClick = {},
        onProfilesClick = {},
    )
}

@Preview(showBackground = true)
@Composable
private fun CouiStatusGridInactivePreview() {
    val uiState = HomePageViewState(
        isDefaultInstaller = false,
        availableAuthorizerCount = 1,
        isSystemApp = false,
    )
    CouiStatusGrid(
        uiState = uiState,
        configCount = 2,
        onInstallerClick = {},
        onAuthorizersClick = {},
        onProfilesClick = {},
    )
}
