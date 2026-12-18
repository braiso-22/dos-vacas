package dosvacas.domain

//? if fabric {
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class BaityCowsTest {
    @Test
    fun cowsAndMooshroomsAreCows() {
        assertTrue(BaityCows.isCow("minecraft:cow"))
        assertTrue(BaityCows.isCow("minecraft:mooshroom"))
        assertFalse(BaityCows.isCow("minecraft:pig"))
    }

    @Test
    fun onlyCowsGetBaitysAndTheAudio() {
        assertTrue(BaityCows.replacesHearts("minecraft:cow"))
        assertTrue(BaityCows.playsAudioOnBirth("minecraft:mooshroom"))
        assertFalse(BaityCows.replacesHearts("minecraft:wolf"))
        assertFalse(BaityCows.playsAudioOnBirth("minecraft:sheep"))
    }

    @Test
    fun theFaceLastsWhileTheCalfIsABaby() {
        assertTrue(BaityCows.showsFace("minecraft:cow", isBaby = true))
        assertFalse(BaityCows.showsFace("minecraft:cow", isBaby = false))
        assertFalse(BaityCows.showsFace("minecraft:pig", isBaby = true))
    }
}
//?}
