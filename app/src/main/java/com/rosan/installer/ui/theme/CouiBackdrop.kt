// SPDX-License-Identifier: GPL-3.0-only
// Copyright (C) 2026 InstallerX Revived contributors
package com.rosan.installer.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import io.github.suqi8.coui.kmp.blur.BlendColorEntry
import io.github.suqi8.coui.kmp.blur.BlurColors
import io.github.suqi8.coui.kmp.blur.LayerBackdrop
import io.github.suqi8.coui.kmp.blur.MaterialBlendMode
import io.github.suqi8.coui.kmp.blur.MaterialBlurStyle
import io.github.suqi8.coui.kmp.blur.ViewBlurStyle
import io.github.suqi8.coui.kmp.blur.couiMaterialBlur
import io.github.suqi8.coui.kmp.blur.couiViewBlur
import io.github.suqi8.coui.kmp.blur.isRuntimeShaderSupported
import io.github.suqi8.coui.kmp.blur.rememberLayerBackdrop
import io.github.suqi8.coui.kmp.blur.textureBlur
import io.github.suqi8.coui.kmp.effect.MaterialBackdropProvider
import io.github.suqi8.coui.kmp.effect.MaterialBlurProvider
import io.github.suqi8.coui.kmp.theme.COUITheme

/**
 * Remember a LayerBackdrop with a solid background to prevent alpha-blending artifacts.
 * @param enableBlur Whether the blur effect is globally enabled.
 * @return A LayerBackdrop instance if supported and enabled, null otherwise.
 */
@Composable
fun rememberCouiBlurBackdrop(enableBlur: Boolean): LayerBackdrop? {
    if (!enableBlur || !isRuntimeShaderSupported()) return null
    val surfaceColor = COUITheme.colorScheme.backgroundWithCard
    return rememberLayerBackdrop {
        drawRect(surfaceColor)
        drawContent()
    }
}

/**
 * Determine the app bar background color based on the Backdrop availability.
 * @return Transparent if Backdrop is active, otherwise the default surface color.
 */
@Composable
fun LayerBackdrop?.getCouiAppBarColor(): Color = this?.let { Color.Transparent } ?: COUITheme.colorScheme.backgroundWithCard

/**
 * Apply a standard glassmorphism blur effect using Coui Backdrop.
 * @param backdrop The LayerBackdrop providing the visual source.
 * @param enabled Whether the effect is locally enabled for this component.
 * @param blurRadius The radius of the Gaussian blur.
 * @param shape The clipping shape for the blurred area.
 */
@Composable
fun Modifier.installerCouiBlurEffect(
    backdrop: LayerBackdrop?,
    enabled: Boolean = true,
    blurRadius: Float = 25f,
    shape: Shape = RectangleShape,
): Modifier {
    // Return early if disabled or backdrop is unavailable
    if (!enabled || backdrop == null) return this

    // Grab the current theme surface color for blending
    val blendColor = COUITheme.colorScheme.backgroundWithCard.copy(alpha = 0.8f)

    return this.then(
        Modifier.textureBlur(
            backdrop = backdrop,
            shape = shape,
            blurRadius = blurRadius,
            colors = BlurColors(
                blendColors = listOf(
                    BlendColorEntry(color = blendColor),
                ),
            ),
        ),
    )
}

/** Only provide this around chrome outside the recorded page. */
@Composable
fun rememberCouiMaterialBackdrop(backdrop: LayerBackdrop?): MaterialBackdropProvider? = remember(backdrop) {
    backdrop?.let {
        MaterialBackdropProvider { spec, shape ->
            Modifier.couiViewBlur(
                backdrop = it,
                style = ViewBlurStyle(
                    blurRadiusPx = spec.blurRadiusPx,
                    layer1 = spec.layer1,
                    mode1 = spec.mode1,
                    layer2 = spec.layer2,
                    mode2 = spec.mode2,
                ),
                shape = shape,
            )
        }
    }
}

/** Popup windows render outside the recorded content and can sample the page. */
@Composable
fun rememberCouiPopupMaterialBlur(backdrop: LayerBackdrop?): MaterialBlurProvider? = remember(backdrop) {
    backdrop?.let {
        MaterialBlurProvider { spec, shape ->
            Modifier.couiMaterialBlur(
                backdrop = it,
                style = MaterialBlurStyle(
                    blurRadiusPx = spec.blurRadiusPx,
                    mixColor = spec.mixColor,
                    blendColor = spec.blendColor,
                    blendMode = MaterialBlendMode.valueOf(spec.blendMode.name),
                ),
                shape = shape,
            )
        }
    }
}
