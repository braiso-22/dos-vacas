package dosvacas.domain

//? if fabric {
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNull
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
    fun calvesWearTheAvatarFace() {
        assertEquals(BaityFace.CALF, BaityCows.faceFor("minecraft:cow", isBaby = true, inLove = false))
        assertEquals(BaityFace.CALF, BaityCows.faceFor("minecraft:mooshroom", isBaby = true, inLove = false))
    }

    @Test
    fun adultsInLoveWearTheHappyFace() {
        assertEquals(BaityFace.HAPPY, BaityCows.faceFor("minecraft:cow", isBaby = false, inLove = true))
        assertNull(BaityCows.faceFor("minecraft:cow", isBaby = false, inLove = false))
    }

    @Test
    fun otherAnimalsKeepTheirFace() {
        assertNull(BaityCows.faceFor("minecraft:pig", isBaby = true, inLove = false))
        assertNull(BaityCows.faceFor("minecraft:pig", isBaby = false, inLove = true))
    }
}
//?}
