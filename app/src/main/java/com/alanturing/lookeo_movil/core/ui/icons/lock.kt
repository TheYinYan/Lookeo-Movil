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
public val lock: ImageVector
  get() {
    if (_lock != null) {
      return _lock!!
    }
    _lock =
      ImageVector.Builder(
          name = "lock",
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
            moveTo(6.39f, 21.3f)
            quadToRelative(-0.7f, 0f, -1.21f, -0.5f)
            reflectiveQuadTo(4.68f, 19.59f)
            verticalLineTo(10.33f)
            quadToRelative(0f, -0.7f, 0.5f, -1.21f)
            reflectiveQuadTo(6.39f, 8.62f)
            horizontalLineTo(7.64f)
            verticalLineTo(6.67f)
            quadToRelative(0f, -1.83f, 1.27f, -3.09f)
            reflectiveQuadTo(12f, 2.3f)
            reflectiveQuadToRelative(3.09f, 1.27f)
            reflectiveQuadToRelative(1.27f, 3.09f)
            verticalLineTo(8.62f)
            horizontalLineToRelative(1.25f)
            quadToRelative(0.7f, 0f, 1.21f, 0.5f)
            reflectiveQuadToRelative(0.5f, 1.21f)
            verticalLineToRelative(9.26f)
            quadToRelative(0f, 0.7f, -0.5f, 1.21f)
            reflectiveQuadToRelative(-1.21f, 0.5f)
            horizontalLineTo(6.39f)
            close()
            moveTo(13.2f, 16.16f)
            quadToRelative(0.49f, -0.49f, 0.49f, -1.2f)
            reflectiveQuadTo(13.2f, 13.76f)
            reflectiveQuadTo(12f, 13.27f)
            reflectiveQuadToRelative(-1.2f, 0.49f)
            reflectiveQuadToRelative(-0.49f, 1.2f)
            reflectiveQuadToRelative(0.49f, 1.2f)
            reflectiveQuadTo(12f, 16.65f)
            reflectiveQuadToRelative(1.2f, -0.49f)
            close()
            moveTo(9.04f, 8.62f)
            horizontalLineToRelative(5.92f)
            verticalLineTo(6.66f)
            quadToRelative(0f, -1.23f, -0.86f, -2.09f)
            reflectiveQuadTo(12f, 3.7f)
            reflectiveQuadTo(9.91f, 4.57f)
            reflectiveQuadTo(9.04f, 6.66f)
            verticalLineTo(8.62f)
            close()
          }
        }
        .build()
    return _lock!!
  }

private var _lock: ImageVector? = null
