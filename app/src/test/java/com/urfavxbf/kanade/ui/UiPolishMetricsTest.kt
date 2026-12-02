package com.urfavxbf.kanade.ui

import org.junit.Assert.*
import org.junit.Test

class UiPolishMetricsTest {
    @Test fun contentSpacingGrowsWithoutCrowdingSmallPhones() {
        assertEquals(12, contentGutterDp(320))
        assertEquals(16, contentGutterDp(360))
        assertEquals(20, contentGutterDp(450))
        assertEquals(24, contentGutterDp(700))
    }

    @Test fun colorSwatchesStayReadableWithLargerFonts() {
        assertEquals(2, paletteColumnCount(320, 1f))
        assertEquals(3, paletteColumnCount(360, 1f))
        assertEquals(2, paletteColumnCount(360, 1.4f))
        assertEquals(4, paletteColumnCount(650, 1f))
    }

    @Test fun playerScrollsWhenHeightOrTextSizeRequiresIt() {
        assertTrue(compactPlayerWindow(300f, 1f))
        assertTrue(compactPlayerWindow(400f, 1.5f))
        assertFalse(compactPlayerWindow(480f, 1f))
        assertFalse(compactPlayerWindow(760f, 1.5f))
    }
}
