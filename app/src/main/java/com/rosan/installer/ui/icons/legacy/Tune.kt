// Copyright 2025, compose-miuix-ui contributors
// SPDX-License-Identifier: Apache-2.0

package com.rosan.installer.ui.icons.legacy

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathNode
import androidx.compose.ui.graphics.vector.group
import androidx.compose.ui.unit.dp

val LegacyMiuixVectors.Tune: ImageVector
    get() {
        if (_tuneRegular != null) return _tuneRegular!!
        _tuneRegular = ImageVector.Builder(
            name = "Tune.Regular",
            defaultWidth = 24.0f.dp,
            defaultHeight = 24.0f.dp,
            viewportWidth = 1183.2f,
            viewportHeight = 1183.2f,
        ).apply {
            group(scaleY = -1.0f, translationY = 1183.2f) {
                addPath(
                    pathData = listOf(
                        PathNode.MoveTo(600.6f, 301.6f),
                        PathNode.QuadTo(600.6f, 350.6f, 576.6f, 392.1f),
                        PathNode.QuadTo(552.6f, 433.6f, 511.1f, 457.6f),
                        PathNode.QuadTo(469.6f, 481.6f, 420.6f, 481.6f),
                        PathNode.QuadTo(371.6f, 481.6f, 330.6f, 457.6f),
                        PathNode.QuadTo(289.6f, 433.6f, 265.1f, 392.1f),
                        PathNode.QuadTo(240.6f, 350.6f, 240.6f, 301.6f),
                        PathNode.QuadTo(240.6f, 252.6f, 265.1f, 211.6f),
                        PathNode.QuadTo(289.6f, 170.6f, 330.6f, 146.1f),
                        PathNode.QuadTo(371.6f, 121.6f, 420.6f, 121.6f),
                        PathNode.QuadTo(469.6f, 121.6f, 511.1f, 146.1f),
                        PathNode.QuadTo(552.6f, 170.6f, 576.6f, 211.6f),
                        PathNode.QuadTo(600.6f, 252.6f, 600.6f, 301.6f),
                        PathNode.Close,
                        PathNode.MoveTo(326.6f, 301.6f),
                        PathNode.QuadTo(326.6f, 340.6f, 354.1f, 368.6f),
                        PathNode.QuadTo(381.6f, 396.6f, 420.6f, 396.6f),
                        PathNode.QuadTo(460.6f, 396.6f, 488.1f, 368.6f),
                        PathNode.QuadTo(515.6f, 340.6f, 515.6f, 301.6f),
                        PathNode.QuadTo(515.6f, 262.6f, 488.1f, 234.6f),
                        PathNode.QuadTo(460.6f, 206.6f, 420.6f, 206.6f),
                        PathNode.QuadTo(381.6f, 206.6f, 354.1f, 234.6f),
                        PathNode.QuadTo(326.6f, 262.6f, 326.6f, 301.6f),
                        PathNode.Close,
                        PathNode.MoveTo(291.6f, 344.6f),
                        PathNode.HorizontalTo(126.6f),
                        PathNode.QuadTo(115.6f, 344.6f, 107.1f, 337.6f),
                        PathNode.QuadTo(98.6f, 330.6f, 98.6f, 313.6f),
                        PathNode.VerticalTo(290.6f),
                        PathNode.QuadTo(98.6f, 273.6f, 106.6f, 266.6f),
                        PathNode.QuadTo(114.6f, 259.6f, 126.6f, 259.6f),
                        PathNode.HorizontalTo(291.6f),
                        PathNode.Close,
                        PathNode.MoveTo(1084.6f, 290.6f),
                        PathNode.VerticalTo(313.6f),
                        PathNode.QuadTo(1084.6f, 330.6f, 1076.1f, 337.6f),
                        PathNode.QuadTo(1067.6f, 344.6f, 1056.6f, 344.6f),
                        PathNode.HorizontalTo(558.6f),
                        PathNode.VerticalTo(258.6f),
                        PathNode.LineTo(1056.6f, 259.6f),
                        PathNode.QuadTo(1068.6f, 259.6f, 1076.6f, 266.6f),
                        PathNode.QuadTo(1084.6f, 273.6f, 1084.6f, 290.6f),
                        PathNode.Close,
                        PathNode.MoveTo(1084.6f, 870.6f),
                        PathNode.VerticalTo(893.6f),
                        PathNode.QuadTo(1084.6f, 910.6f, 1076.1f, 917.6f),
                        PathNode.QuadTo(1067.6f, 924.6f, 1056.6f, 924.6f),
                        PathNode.HorizontalTo(891.6f),
                        PathNode.VerticalTo(839.6f),
                        PathNode.HorizontalTo(1056.6f),
                        PathNode.QuadTo(1068.6f, 839.6f, 1076.6f, 846.6f),
                        PathNode.QuadTo(1084.6f, 853.6f, 1084.6f, 870.6f),
                        PathNode.Close,
                        PathNode.MoveTo(624.6f, 924.6f),
                        PathNode.HorizontalTo(126.6f),
                        PathNode.QuadTo(115.6f, 924.6f, 107.1f, 917.6f),
                        PathNode.QuadTo(98.6f, 910.6f, 98.6f, 893.6f),
                        PathNode.VerticalTo(870.6f),
                        PathNode.QuadTo(98.6f, 853.6f, 106.6f, 846.6f),
                        PathNode.QuadTo(114.6f, 839.6f, 126.6f, 839.6f),
                        PathNode.HorizontalTo(624.6f),
                        PathNode.Close,
                        PathNode.MoveTo(941.6f, 881.6f),
                        PathNode.QuadTo(941.6f, 930.6f, 917.6f, 972.1f),
                        PathNode.QuadTo(893.6f, 1013.6f, 852.1f, 1037.6f),
                        PathNode.QuadTo(810.6f, 1061.6f, 761.6f, 1061.6f),
                        PathNode.QuadTo(712.6f, 1061.6f, 671.6f, 1037.6f),
                        PathNode.QuadTo(630.6f, 1013.6f, 606.1f, 972.1f),
                        PathNode.QuadTo(581.6f, 930.6f, 581.6f, 881.6f),
                        PathNode.QuadTo(581.6f, 832.6f, 606.1f, 791.6f),
                        PathNode.QuadTo(630.6f, 750.6f, 671.6f, 726.1f),
                        PathNode.QuadTo(712.6f, 701.6f, 761.6f, 701.6f),
                        PathNode.QuadTo(810.6f, 701.6f, 852.1f, 726.1f),
                        PathNode.QuadTo(893.6f, 750.6f, 917.6f, 791.6f),
                        PathNode.QuadTo(941.6f, 832.6f, 941.6f, 881.6f),
                        PathNode.Close,
                        PathNode.MoveTo(667.6f, 881.6f),
                        PathNode.QuadTo(667.6f, 920.6f, 695.1f, 948.6f),
                        PathNode.QuadTo(722.6f, 976.6f, 761.6f, 976.6f),
                        PathNode.QuadTo(801.6f, 976.6f, 829.1f, 948.6f),
                        PathNode.QuadTo(856.6f, 920.6f, 856.6f, 881.6f),
                        PathNode.QuadTo(856.6f, 842.6f, 829.1f, 814.6f),
                        PathNode.QuadTo(801.6f, 786.6f, 761.6f, 786.6f),
                        PathNode.QuadTo(722.6f, 786.6f, 695.1f, 814.6f),
                        PathNode.QuadTo(667.6f, 842.6f, 667.6f, 881.6f),
                        PathNode.Close,
                    ),
                    fill = SolidColor(Color.Black),
                    fillAlpha = 1f,
                    pathFillType = PathFillType.NonZero,
                )
            }
        }.build()
        return _tuneRegular!!
    }

private var _tuneRegular: ImageVector? = null
