package dosvacas.domain

//? if fabric {
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class BaityAnimationTest {
    @Test
    fun startsAtTheFirstFrame() {
        assertEquals(0, BaityAnimation.frameAt(0))
    }

    @Test
    fun keepsTheEmoteSpeed() {
        // 4 ticks = 200 ms = 5 frames of 40 ms
        assertEquals(5, BaityAnimation.frameAt(4))
    }

    @Test
    fun loops() {
        // 54 frames × 40 ms = 2160 ms; 44 ticks = 2200 ms → frame 55 → 1
        assertEquals(1, BaityAnimation.frameAt(44))
    }
}
//?}
