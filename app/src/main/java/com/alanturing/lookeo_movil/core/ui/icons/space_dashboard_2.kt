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
public val space_dashboard_2: ImageVector
  get() {
    if (_space_dashboard_2 != null) {
      return _space_dashboard_2!!
    }
    _space_dashboard_2 =
      ImageVector.Builder(
          name = "space_dashboard_2",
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
            moveTo(5.39f, 20.32f)
            quadToRelative(-0.71f, 0f, -1.21f, -0.5f)
            reflectiveQuadTo(3.68f, 18.61f)
            verticalLineTo(5.39f)
            quadToRelative(0f, -0.71f, 0.5f, -1.21f)
            reflectiveQuadTo(5.39f, 3.68f)
            horizontalLineTo(18.61f)
            quadToRelative(0.71f, 0f, 1.21f, 0.5f)
            reflectiveQuadToRelative(0.5f, 1.21f)
            verticalLineTo(18.61f)
            quadToRelative(0f, 0.71f, -0.5f, 1.21f)
            reflectiveQuadToRelative(-1.21f, 0.5f)
            horizontalLineTo(5.39f)
            close()
            moveToRelative(0f, -1.4f)
            horizontalLineTo(13.3f)
            verticalLineTo(5.08f)
            horizontalLineTo(5.39f)
            quadToRelative(-0.12f, 0f, -0.21f, 0.1f)
            reflectiveQuadTo(5.08f, 5.39f)
            verticalLineTo(18.61f)
            quadToRelative(0f, 0.12f, 0.1f, 0.21f)
            reflectiveQuadToRelative(0.21f, 0.1f)
            close()
            moveToRelative(9.31f, 0f)
            horizontalLineToRelative(3.91f)
            quadToRelative(0.12f, 0f, 0.21f, -0.1f)
            reflectiveQuadToRelative(0.1f, -0.21f)
            verticalLineTo(12.7f)
            horizontalLineTo(14.7f)
            verticalLineToRelative(6.22f)
            close()
            moveToRelative(0f, -7.62f)
            horizontalLineToRelative(4.22f)
            verticalLineTo(5.39f)
            quadToRelative(0f, -0.12f, -0.1f, -0.21f)
            reflectiveQuadTo(18.61f, 5.08f)
            horizontalLineTo(14.7f)
            verticalLineTo(11.3f)
            close()
          }
        }
        .build()
    return _space_dashboard_2!!
  }

private var _space_dashboard_2: ImageVector? = null
