package com.rosan.installer.ui.page.coui.installer.sheetcontent

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rosan.installer.R
import com.rosan.installer.ui.page.main.installer.InstallerStage
import com.rosan.installer.ui.page.main.installer.InstallerViewModel
import com.rosan.installer.ui.util.isGestureNavigation
import io.github.suqi8.coui.kmp.basic.InfiniteProgressIndicator
import io.github.suqi8.coui.kmp.basic.InstallLoadProgress
import io.github.suqi8.coui.kmp.basic.InstallLoadProgressDefaults
import io.github.suqi8.coui.kmp.basic.InstallLoadState
import io.github.suqi8.coui.kmp.basic.InstallLoadStyle
import io.github.suqi8.coui.kmp.basic.Text
import io.github.suqi8.coui.kmp.basic.TextButton
import io.github.suqi8.coui.kmp.theme.COUITheme

@Composable
fun InstallPreparingContent(
    viewModel: InstallerViewModel,
    onBackground: () -> Unit,
    @StringRes descriptionRes: Int = R.string.installer_preparing_desc,
    descriptionText: String? = null,
    @StringRes buttonTextRes: Int = R.string.loading,
    showButton: Boolean = true,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val stage = uiState.stage

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(0.5f),
    ) {
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(bottom = 100.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            InfiniteProgressIndicator()

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = descriptionText ?: stringResource(descriptionRes),
                color = COUITheme.colorScheme.labelPrimary,
                style = COUITheme.textStyles.bodyXL,
            )
        }

        if (showButton) {
            val buttonModifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(start = 16.dp, end = 16.dp, top = 24.dp, bottom = if (isGestureNavigation()) 24.dp else 0.dp)
            val label = stringResource(buttonTextRes)
            if (stage is InstallerStage.Preparing) {
                InstallLoadProgress(
                    text = label,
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
                    onClick = onBackground,
                    modifier = buttonModifier,
                )
            } else {
                TextButton(text = label, onClick = onBackground, modifier = buttonModifier)
            }
        }
    }
}
