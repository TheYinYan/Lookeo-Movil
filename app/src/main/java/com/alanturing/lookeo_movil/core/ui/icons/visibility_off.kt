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
public val visibility_off: ImageVector
  get() {
    if (_visibility_off != null) {
      return _visibility_off!!
    }
    _visibility_off =
      ImageVector.Builder(
          name = "visibility_off",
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
            moveTo(19.66f, 21.61f)
            lineTo(15.71f, 17.68f)
            quadToRelative(-0.74f, 0.29f, -1.68f, 0.47f)
            reflectiveQuadTo(12f, 18.34f)
            quadToRelative(-3.44f, 0f, -6.2f, -1.9f)
            reflectiveQuadTo(1.76f, 11.5f)
            quadTo(2.31f, 10.2f, 3.19f, 9.06f)
            reflectiveQuadTo(5.1f, 7.1f)
            lineTo(2.37f, 4.3f)
            lineTo(3.35f, 3.33f)
            lineTo(20.65f, 20.63f)
            lineToRelative(-0.99f, 0.97f)
            close()
            moveTo(12f, 15.46f)
            quadToRelative(0.31f, 0f, 0.67f, -0.06f)
            reflectiveQuadToRelative(0.61f, -0.17f)
            lineTo(8.27f, 10.24f)
            quadTo(8.16f, 10.52f, 8.1f, 10.86f)
            reflectiveQuadTo(8.04f, 11.5f)
            quadToRelative(0f, 1.66f, 1.15f, 2.81f)
            reflectiveQuadTo(12f, 15.46f)
            close()
            moveToRelative(6.75f, 0.56f)
            lineTo(15.7f, 12.97f)
            quadToRelative(0.12f, -0.31f, 0.19f, -0.69f)
            reflectiveQuadTo(15.96f, 11.5f)
            quadToRelative(0f, -1.66f, -1.15f, -2.81f)
            reflectiveQuadTo(12f, 7.54f)
            quadToRelative(-0.4f, 0f, -0.77f, 0.07f)
            reflectiveQuadTo(10.54f, 7.84f)
            lineTo(8.08f, 5.38f)
            quadTo(9f, 5.02f, 9.99f, 4.84f)
            reflectiveQuadTo(12f, 4.66f)
            quadToRelative(3.43f, 0f, 6.2f, 1.9f)
            reflectiveQuadToRelative(4.04f, 4.94f)
            quadToRelative(-0.56f, 1.3f, -1.42f, 2.45f)
            reflectiveQuadToRelative(-2.07f, 2.06f)
            close()
            moveTo(14.64f, 11.92f)
            lineTo(11.59f, 8.89f)
            quadToRelative(0.67f, -0.13f, 1.27f, 0.08f)
            reflectiveQuadToRelative(1.03f, 0.64f)
            quadToRelative(0.44f, 0.43f, 0.65f, 1.04f)
            reflectiveQuadToRelative(0.1f, 1.26f)
            close()
          }
        }
        .build()
    return _visibility_off!!
  }

private var _visibility_off: ImageVector? = null
