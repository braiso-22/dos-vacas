package dosvacas

import net.minecraft.core.particles.SimpleParticleType
import net.minecraft.resources.Identifier
import net.minecraft.sounds.SoundEvent

/**
 * Everything the mod registers. Each loader calls the `register*` functions at the right
 * moment with its own way of registering.
 */
object ModContent {
    val IMAGINA_ID: Identifier = DosVacas.id("imagina")
    val BAITY_ID: Identifier = DosVacas.id("baity")
    /** Attachment with a cow's «in love», synced to the client (BaityCow.LoveStore). */
    val IN_LOVE_ID: Identifier = DosVacas.id("in_love")

    /** «Imagina que tienes 2 vacas». Variable range: 16 blocks at volume 1. */
    val IMAGINA: SoundEvent = SoundEvent.createVariableRangeEvent(IMAGINA_ID)

    /** The «baity» particle, used instead of hearts around cows. */
    val BAITY: SimpleParticleType = object : SimpleParticleType(false) {}

    fun registerSounds(register: (Identifier, SoundEvent) -> Unit) {
        register(IMAGINA_ID, IMAGINA)
    }

    fun registerParticles(register: (Identifier, SimpleParticleType) -> Unit) {
        register(BAITY_ID, BAITY)
    }
}
