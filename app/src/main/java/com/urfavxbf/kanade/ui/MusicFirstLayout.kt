package com.urfavxbf.kanade.ui

internal fun homeHeroHeightDp(screenHeight: Float): Float =
    (screenHeight * 0.39f).coerceIn(196f, 340f)

internal fun playerCoverSizeDp(availableHeight: Float, wide: Boolean): Float =
    if (wide) 100f else (availableHeight * 0.23f).coerceIn(92f, 208f)

internal fun contentGutterDp(width: Int): Int = when {
    width < 360 -> 12
    width < 420 -> 16
    width < 600 -> 20
    else -> 24
}

internal fun paletteColumnCount(width: Int, fontScale: Float): Int = when {
    width < 360 || fontScale >= 1.3f -> 2
    width >= 600 -> 4
    else -> 3
}

internal fun compactPlayerWindow(height: Float, fontScale: Float): Boolean =
    height < 320f || (fontScale >= 1.4f && height < 520f)
