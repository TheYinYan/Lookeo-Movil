package com.alanturing.lookeo_movil.core.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

@Suppress("CheckReturnValue")
public val mail: ImageVector
  get() {
    if (_mail != null) {
      return _mail!!
    }
    _mail =
      ImageVector.Builder(
          name = "mail",
          defaultWidth = 24.dp,
          defaultHeight = 24.dp,
          viewportWidth = 24f,
          viewportHeight = 24f,
        )
        .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.Companion.NonZero,
          ) {
            moveTo(4.41f, 19.32f)
            quadToRelative(-0.71f, 0f, -1.21f, -0.5f)
            reflectiveQuadTo(2.7f, 17.61f)
            verticalLineTo(6.39f)
            quadTo(2.7f, 5.68f, 3.2f, 5.18f)
            reflectiveQuadTo(4.41f, 4.68f)
            horizontalLineTo(19.59f)
            quadToRelative(0.71f, 0f, 1.21f, 0.5f)
            reflectiveQuadToRelative(0.5f, 1.21f)
            verticalLineTo(17.61f)
            quadToRelative(0f, 0.71f, -0.5f, 1.21f)
            reflectiveQuadToRelative(-1.21f, 0.5f)
            horizontalLineTo(4.41f)
            close()
            moveTo(12f, 12.48f)
            lineTo(19.9f, 7.42f)
            lineTo(19.75f, 6.08f)
            lineTo(12f, 11.02f)
            lineTo(4.25f, 6.08f)
            lineTo(4.1f, 7.42f)
            lineTo(12f, 12.48f)
            close()
          }
        }
        .build()
    return _mail!!
  }

private var _mail: ImageVector? = null
