package com.urfavxbf.kanade.ui

internal fun homeHeroHeightDp(screenHeight: Float): Float =
    (screenHeight * 0.39f).coerceIn(196f, 340f)

internal fun playerCoverSizeDp(availableHeight: Float, wide: Boolean): Float =
    if (wide) 100f else (availableHeight * 0.23f).coerceIn(92f, 208f)
