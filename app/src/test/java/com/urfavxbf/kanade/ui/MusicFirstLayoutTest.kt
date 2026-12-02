package com.urfavxbf.kanade.ui

import org.junit.Assert.assertEquals
import org.junit.Test

class MusicFirstLayoutTest {
    @Test fun homeFeatureLeavesRoomForShelves() {
        assertEquals(196f, homeHeroHeightDp(320f), 0.01f)
        assertEquals(296.4f, homeHeroHeightDp(760f), 0.01f)
        assertEquals(340f, homeHeroHeightDp(1200f), 0.01f)
    }

    @Test fun playerArtworkAdaptsWithoutSqueezingControls() {
        assertEquals(92f, playerCoverSizeDp(300f, wide = false), 0.01f)
        assertEquals(100f, playerCoverSizeDp(420f, wide = true), 0.01f)
        assertEquals(188.6f, playerCoverSizeDp(820f, wide = false), 0.01f)
        assertEquals(208f, playerCoverSizeDp(1200f, wide = false), 0.01f)
    }
}
