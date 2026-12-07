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
public val personbold: ImageVector
  get() {
    if (_person != null) {
      return _person!!
    }
    _person =
      ImageVector.Builder(
          name = "person",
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
            moveTo(9.59f, 10.72f)
            quadTo(8.6f, 9.73f, 8.6f, 8.31f)
            reflectiveQuadTo(9.59f, 5.91f)
            reflectiveQuadTo(12f, 4.91f)
            reflectiveQuadToRelative(2.41f, 0.99f)
            reflectiveQuadTo(15.4f, 8.31f)
            reflectiveQuadToRelative(-0.99f, 2.41f)
            reflectiveQuadTo(12f, 11.71f)
            reflectiveQuadTo(9.59f, 10.72f)
            close()
            moveTo(4.68f, 19.05f)
            verticalLineToRelative(-2.1f)
            quadToRelative(0f, -0.72f, 0.38f, -1.32f)
            reflectiveQuadTo(6.11f, 14.7f)
            quadTo(7.57f, 13.99f, 9.04f, 13.63f)
            reflectiveQuadTo(12f, 13.28f)
            reflectiveQuadToRelative(2.96f, 0.36f)
            reflectiveQuadTo(17.9f, 14.7f)
            quadToRelative(0.66f, 0.33f, 1.04f, 0.93f)
            reflectiveQuadToRelative(0.38f, 1.32f)
            verticalLineToRelative(2.1f)
            horizontalLineTo(4.68f)
            close()
          }
        }
        .build()
    return _person!!
  }

private var _person: ImageVector? = null
