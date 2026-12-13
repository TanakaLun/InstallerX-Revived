// SPDX-License-Identifier: GPL-3.0-only
// Copyright (C) 2025-2026 InstallerX Revived contributors
package com.rosan.installer.ui.page.coui.settings.preferred.about

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rosan.installer.BuildConfig
import com.rosan.installer.R
import com.rosan.installer.core.device.model.Level
import com.rosan.installer.core.env.AppConfig
import com.rosan.installer.ui.navigation.LocalNavigator
import com.rosan.installer.ui.navigation.Route
import com.rosan.installer.ui.page.coui.widgets.CouiUpdateDialog
import com.rosan.installer.ui.page.coui.widgets.ErrorDisplaySheet
import com.rosan.installer.ui.page.coui.widgets.InstallerCouiBackButton
import com.rosan.installer.ui.page.coui.widgets.InstallerCouiBackdropSurface
import com.rosan.installer.ui.page.coui.widgets.InstallerCouiTopAppBar
import com.rosan.installer.ui.page.main.settings.preferred.about.AboutAction
import com.rosan.installer.ui.page.main.settings.preferred.about.AboutEvent
import com.rosan.installer.ui.page.main.settings.preferred.about.AboutState
import com.rosan.installer.ui.page.main.settings.preferred.about.AboutViewModel
import com.rosan.installer.ui.page.main.widget.util.LogEventCollector
import com.rosan.installer.ui.theme.rememberCouiBlurBackdrop
import io.github.suqi8.coui.kmp.basic.BasicComponent
import io.github.suqi8.coui.kmp.basic.COUIScrollBehavior
import io.github.suqi8.coui.kmp.basic.Card
import io.github.suqi8.coui.kmp.basic.CardListGroup
import io.github.suqi8.coui.kmp.basic.InfiniteProgressIndicator
import io.github.suqi8.coui.kmp.basic.Scaffold
import io.github.suqi8.coui.kmp.basic.Text
import io.github.suqi8.coui.kmp.basic.TextButton
import io.github.suqi8.coui.kmp.preference.ArrowPreference
import io.github.suqi8.coui.kmp.preference.PreferenceCategory
import io.github.suqi8.coui.kmp.preference.SwitchPreference
import io.github.suqi8.coui.kmp.theme.COUITheme
import io.github.suqi8.coui.kmp.window.WindowDialog
import org.koin.androidx.compose.koinViewModel

// Unified entry point
@Composable
fun CouiAboutPage(
    useBlur: Boolean,
    viewModel: AboutViewModel = koinViewModel(),
) {
    val uiState by viewModel.state.collectAsStateWithLifecycle()
    val showUpdateDialog = remember { mutableStateOf(false) }
    val showLoadingDialog = remember { mutableStateOf(false) }
    val showUpdateErrorDialog = remember { mutableStateOf(false) }
    var updateErrorInfo by remember { mutableStateOf<AboutEvent.ShowInAppUpdateErrorDetail?>(null) }

    LogEventCollector(viewModel)

    LaunchedEffect(Unit) {
        viewModel.uiEvents.collect { event ->
            when (event) {
                is AboutEvent.ShowUpdateLoading -> showLoadingDialog.value = true

                is AboutEvent.HideUpdateLoading -> showLoadingDialog.value = false

                is AboutEvent.ShowInAppUpdateErrorDetail -> {
                    showLoadingDialog.value = false
                    updateErrorInfo = event
                    showUpdateErrorDialog.value = true
                }

                else -> {}
            }
        }
    }

    CouiAboutPageInternal(
        useBlur = useBlur,
        uiState = uiState,
        viewModel = viewModel,
        onShowUpdateDialog = { showUpdateDialog.value = true },
    )

    // Hoisted common dialogs
    CouiUpdateDialog(
        showState = showUpdateDialog,
        onDismiss = { showUpdateDialog.value = false },
    )

    WindowDialog(show = showLoadingDialog.value) {
        BackHandler { /* Block Input */ }
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            InfiniteProgressIndicator()
            Spacer(modifier = Modifier.width(16.dp))
            Text(text = stringResource(R.string.updating))
        }
    }

    updateErrorInfo?.let { sheetInfo ->
        ErrorDisplaySheet(
            title = sheetInfo.title,
            showState = showUpdateErrorDialog,
            exception = sheetInfo.exception,
            onDismissRequest = {
                showUpdateErrorDialog.value = false
                updateErrorInfo = null
            },
        )
    }
}

@Composable
private fun CouiAboutPageInternal(
    useBlur: Boolean,
    uiState: AboutState,
    viewModel: AboutViewModel,
    onShowUpdateDialog: () -> Unit,
) {
    val navigator = LocalNavigator.current
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    val colors = COUITheme.colorScheme
    val backdrop = rememberCouiBlurBackdrop(useBlur)
    val scrollBehavior = COUIScrollBehavior()
    val level = stringResource(
        when (AppConfig.LEVEL) {
            Level.STABLE -> R.string.stable
            Level.PREVIEW -> R.string.preview
            Level.UNSTABLE -> R.string.unstable
        },
    )
    val version = stringResource(R.string.app_version_info_format, level, AppConfig.VERSION_NAME, AppConfig.VERSION_CODE)
    Scaffold(
        topBar = {
            InstallerCouiTopAppBar(
                title = stringResource(R.string.about),
                backdrop = backdrop,
                scrollBehavior = scrollBehavior,
                navigationIcon = { InstallerCouiBackButton(onClick = { navigator.pop() }) },
            )
        },
    ) { padding ->
        InstallerCouiBackdropSurface(backdrop = backdrop, modifier = Modifier.fillMaxSize()) {
            LazyColumn(
                modifier = Modifier.fillMaxSize().nestedScroll(scrollBehavior.nestedScrollConnection),
                contentPadding = PaddingValues(top = padding.calculateTopPadding() + 12.dp, bottom = padding.calculateBottomPadding()),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                item(key = "hero") {
                    // White branding is part of the gradient artwork, matching the COUI example.
                    Column(
                        modifier = Modifier.padding(horizontal = 16.dp).fillMaxWidth()
                            .clip(RoundedCornerShape(24.dp))
                            .background(Brush.linearGradient(listOf(colors.violet, colors.primary, colors.cyan)))
                            .padding(horizontal = 24.dp, vertical = 32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        Image(painter = painterResource(R.drawable.ic_launcher_monochrome), contentDescription = null, modifier = Modifier.size(60.dp))
                        Text(text = stringResource(R.string.app_name), fontSize = 32.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
                        Text(text = version, style = COUITheme.textStyles.bodyM, color = Color.White.copy(alpha = 0.85f), textAlign = TextAlign.Center)
                        TextButton(text = stringResource(R.string.get_source_code), onClick = { uriHandler.openUri("https://github.com/wxxsfxyzm/InstallerX-Revived") })
                    }
                }
                item(key = "summary") {
                    Card(modifier = Modifier.padding(horizontal = 16.dp)) {
                        CardListGroup {
                            item { BasicComponent(title = stringResource(R.string.app_name), summary = version) }
                            if (uiState.hasUpdate) {
                                item {
                                    BasicComponent(
                                        title = stringResource(R.string.update_available, uiState.remoteVersion),
                                        onClick = onShowUpdateDialog,
                                    )
                                }
                            }
                        }
                    }
                }
                item(key = "project") {
                    PreferenceCategory(title = stringResource(R.string.about))
                    Card(modifier = Modifier.padding(horizontal = 16.dp)) {
                        CardListGroup {
                            item {
                                ArrowPreference(
                                    title = stringResource(R.string.get_source_code),
                                    summary = stringResource(R.string.get_source_code_detail),
                                    onClick = { uriHandler.openUri("https://github.com/wxxsfxyzm/InstallerX-Revived") },
                                )
                            }
                            item {
                                ArrowPreference(
                                    title = stringResource(R.string.get_update),
                                    summary = stringResource(R.string.get_update_detail),
                                    onClick = onShowUpdateDialog,
                                )
                            }
                            if (uiState.hasUpdate) {
                                item {
                                    ArrowPreference(
                                        title = stringResource(R.string.get_update_directly),
                                        summary = stringResource(R.string.get_update_directly_desc),
                                        onClick = { viewModel.dispatch(AboutAction.PerformUpdate) },
                                    )
                                }
                            }
                        }
                    }
                }
                item(key = "legal") {
                    PreferenceCategory(title = stringResource(R.string.open_source_license))
                    Card(modifier = Modifier.padding(horizontal = 16.dp)) {
                        CardListGroup {
                            item {
                                ArrowPreference(
                                    title = stringResource(R.string.open_source_license),
                                    summary = stringResource(R.string.open_source_license_settings_description),
                                    onClick = { navigator.push(Route.OpenSourceLicense) },
                                )
                            }
                        }
                    }
                }
                if (AppConfig.isLogEnabled && context.packageName == BuildConfig.APPLICATION_ID) {
                    item(key = "debug") {
                        PreferenceCategory(title = stringResource(R.string.debug))
                        Card(modifier = Modifier.padding(horizontal = 16.dp)) {
                            CardListGroup {
                                item {
                                    SwitchPreference(
                                        title = stringResource(R.string.save_logs),
                                        summary = stringResource(R.string.save_logs_desc),
                                        checked = uiState.enableFileLogging,
                                        onCheckedChange = { viewModel.dispatch(AboutAction.SetEnableFileLogging(it)) },
                                    )
                                }
                                if (uiState.enableFileLogging) {
                                    item {
                                        BasicComponent(
                                            title = stringResource(R.string.export_logs),
                                            summary = stringResource(R.string.export_logs_desc),
                                            onClick = { viewModel.dispatch(AboutAction.ShareLog) },
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                item { Spacer(modifier = Modifier.height(16.dp).navigationBarsPadding()) }
            }
        }
    }
}
