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
public val visibility: ImageVector
  get() {
    if (_visibility != null) {
      return _visibility!!
    }
    _visibility =
      ImageVector.Builder(
          name = "visibility",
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
            moveTo(14.8f, 14.3f)
            quadToRelative(1.15f, -1.16f, 1.15f, -2.8f)
            reflectiveQuadTo(14.8f, 8.7f)
            reflectiveQuadTo(12f, 7.54f)
            reflectiveQuadTo(9.2f, 8.7f)
            reflectiveQuadTo(8.04f, 11.5f)
            reflectiveQuadTo(9.2f, 14.3f)
            reflectiveQuadTo(12f, 15.46f)
            reflectiveQuadTo(14.8f, 14.3f)
            close()
            moveTo(10.12f, 13.38f)
            quadTo(9.34f, 12.6f, 9.34f, 11.5f)
            reflectiveQuadTo(10.12f, 9.62f)
            reflectiveQuadTo(12f, 8.84f)
            reflectiveQuadToRelative(1.88f, 0.78f)
            reflectiveQuadToRelative(0.78f, 1.88f)
            reflectiveQuadToRelative(-0.78f, 1.88f)
            reflectiveQuadTo(12f, 14.16f)
            reflectiveQuadTo(10.12f, 13.38f)
            close()
            moveTo(5.86f, 16.47f)
            quadTo(3.09f, 14.61f, 1.76f, 11.5f)
            quadTo(3.09f, 8.39f, 5.86f, 6.53f)
            reflectiveQuadTo(12f, 4.66f)
            reflectiveQuadToRelative(6.14f, 1.87f)
            reflectiveQuadToRelative(4.1f, 4.97f)
            quadToRelative(-1.33f, 3.11f, -4.09f, 4.97f)
            reflectiveQuadTo(12f, 18.34f)
            reflectiveQuadTo(5.86f, 16.47f)
            close()
          }
        }
        .build()
    return _visibility!!
  }

private var _visibility: ImageVector? = null
