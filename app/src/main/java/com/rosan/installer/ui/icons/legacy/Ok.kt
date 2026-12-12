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

val LegacyMiuixVectors.Ok: ImageVector
    get() {
        if (_okRegular != null) return _okRegular!!
        _okRegular = ImageVector.Builder(
            name = "Ok.Regular",
            defaultWidth = 24.0f.dp,
            defaultHeight = 24.0f.dp,
            viewportWidth = 1282.8f,
            viewportHeight = 1282.8f,
        ).apply {
            group(scaleY = -1.0f, translationY = 1282.8f) {
                addPath(
                    pathData = listOf(
                        PathNode.MoveTo(441.9f, 201.4f),
                        PathNode.LineTo(112.9f, 686.4f),
                        PathNode.QuadTo(106.9f, 695.4f, 108.9f, 705.9f),
                        PathNode.QuadTo(110.9f, 716.4f, 119.9f, 722.4f),
                        PathNode.LineTo(149.9f, 744.4f),
                        PathNode.QuadTo(158.9f, 750.4f, 169.9f, 748.4f),
                        PathNode.QuadTo(180.9f, 746.4f, 186.9f, 737.4f),
                        PathNode.LineTo(474.9f, 307.4f),
                        PathNode.QuadTo(477.9f, 303.4f, 482.9f, 302.9f),
                        PathNode.QuadTo(487.9f, 302.4f, 490.9f, 306.4f),
                        PathNode.LineTo(1097.9f, 1092.4f),
                        PathNode.QuadTo(1104.9f, 1101.4f, 1115.9f, 1102.9f),
                        PathNode.QuadTo(1126.9f, 1104.4f, 1135.9f, 1097.4f),
                        PathNode.LineTo(1163.9f, 1074.4f),
                        PathNode.QuadTo(1172.9f, 1067.4f, 1174.4f, 1056.4f),
                        PathNode.QuadTo(1175.9f, 1045.4f, 1168.9f, 1036.4f),
                        PathNode.LineTo(518.9f, 198.4f),
                        PathNode.QuadTo(508.9f, 186.4f, 494.4f, 182.4f),
                        PathNode.QuadTo(479.9f, 178.4f, 465.4f, 183.4f),
                        PathNode.QuadTo(450.9f, 188.4f, 441.9f, 201.4f),
                        PathNode.Close,
                    ),
                    fill = SolidColor(Color.Black),
                    fillAlpha = 1f,
                    pathFillType = PathFillType.NonZero,
                )
            }
        }.build()
        return _okRegular!!
    }

private var _okRegular: ImageVector? = null
