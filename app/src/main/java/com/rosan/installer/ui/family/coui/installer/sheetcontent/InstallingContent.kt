// SPDX-License-Identifier: GPL-3.0-only
// Copyright (C) 2025-2026 InstallerX Revived contributors
package com.rosan.installer.ui.family.coui.installer.sheetcontent

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.rosan.installer.R
import com.rosan.installer.domain.engine.model.install.InstallPhase
import com.rosan.installer.ui.family.coui.installer.components.AppInfoSlot
import com.rosan.installer.ui.family.coui.installer.components.AppInfoState
import com.rosan.installer.ui.feature.installer.InstallerStage
import com.rosan.installer.ui.util.isGestureNavigation
import io.github.suqi8.coui.kmp.basic.InstallLoadProgress
import io.github.suqi8.coui.kmp.basic.InstallLoadProgressDefaults
import io.github.suqi8.coui.kmp.basic.InstallLoadState
import io.github.suqi8.coui.kmp.basic.InstallLoadStyle
import io.github.suqi8.coui.kmp.basic.Text
import io.github.suqi8.coui.kmp.theme.COUITheme

@Composable
fun InstallingContent(
    stage: InstallerStage.Installing,
    appInfo: AppInfoState,
    onButtonClick: () -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        val displayLabel = stage.appLabel ?: appInfo.label

        AppInfoSlot(appInfo = appInfo)

        Spacer(modifier = Modifier.height(32.dp))

        val progressText = if (stage.total > 1) {
            // Batch install: "Installing AppName (1/5)"
            stringResource(
                R.string.installing_progress_text,
                displayLabel,
                stage.current,
                stage.total,
            )
        } else {
            null
        }

        progressText?.let {
            Text(
                text = it,
                style = COUITheme.textStyles.bodyS,
                color = COUITheme.colorScheme.labelPrimary,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp),
            )
        }

        InstallLoadProgress(
            text = stringResource(
                if (stage.total == 1 && stage.phase == InstallPhase.WRITING) {
                    R.string.installer_writing
                } else {
                    R.string.installer_installing
                },
            ),
            progress = stage.progress.takeIf { it.isFinite() } ?: 0f,
            state = InstallLoadState.Loading,
            style = InstallLoadStyle.Large,
            colors = InstallLoadProgressDefaults.installLoadProgressColors(
                progressColor = COUITheme.colorScheme.primary,
                trackColor = COUITheme.colorScheme.secondaryButton,
                disabledColor = COUITheme.colorScheme.disabledSecondaryButton,
                contentColor = COUITheme.colorScheme.labelPrimary,
                onProgressContentColor = COUITheme.colorScheme.onPrimary,
            ),
            onClick = onButtonClick,
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(top = 24.dp, bottom = if (isGestureNavigation()) 24.dp else 0.dp),
        )
    }
}
