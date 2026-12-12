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

val LegacyMiuixVectors.Back: ImageVector
    get() {
        if (_backRegular != null) return _backRegular!!
        _backRegular = ImageVector.Builder(
            name = "Back.Regular",
            defaultWidth = 24.0f.dp,
            defaultHeight = 24.0f.dp,
            viewportWidth = 1330.8f,
            viewportHeight = 1330.8f,
        ).apply {
            group(scaleY = -1.0f, translationY = 1330.8f) {
                addPath(
                    pathData = listOf(
                        PathNode.MoveTo(255.9f, 622.4f),
                        PathNode.HorizontalTo(1187.9f),
                        PathNode.QuadTo(1203.9f, 622.4f, 1211.9f, 630.4f),
                        PathNode.QuadTo(1219.9f, 638.4f, 1219.9f, 653.4f),
                        PathNode.VerticalTo(680.4f),
                        PathNode.QuadTo(1219.9f, 693.4f, 1211.4f, 700.9f),
                        PathNode.QuadTo(1202.9f, 708.4f, 1187.9f, 708.4f),
                        PathNode.HorizontalTo(255.9f),
                        PathNode.LineTo(539.9f, 992.4f),
                        PathNode.QuadTo(549.9f, 1002.4f, 549.9f, 1012.4f),
                        PathNode.QuadTo(549.9f, 1022.4f, 537.9f, 1034.4f),
                        PathNode.LineTo(520.9f, 1051.4f),
                        PathNode.QuadTo(508.9f, 1063.4f, 498.9f, 1063.4f),
                        PathNode.QuadTo(488.9f, 1063.4f, 476.9f, 1051.4f),
                        PathNode.LineTo(129.9f, 703.4f),
                        PathNode.QuadTo(111.9f, 685.4f, 111.4f, 665.9f),
                        PathNode.QuadTo(110.9f, 646.4f, 130.9f, 626.4f),
                        PathNode.LineTo(476.9f, 280.4f),
                        PathNode.QuadTo(488.9f, 268.4f, 498.4f, 267.9f),
                        PathNode.QuadTo(507.9f, 267.4f, 520.9f, 280.4f),
                        PathNode.LineTo(539.9f, 299.4f),
                        PathNode.QuadTo(550.9f, 310.4f, 550.9f, 318.9f),
                        PathNode.QuadTo(550.9f, 327.4f, 538.9f, 339.4f),
                        PathNode.Close,
                    ),
                    fill = SolidColor(Color.Black),
                    fillAlpha = 1f,
                    pathFillType = PathFillType.NonZero,
                )
            }
        }.build()
        return _backRegular!!
    }

private var _backRegular: ImageVector? = null
