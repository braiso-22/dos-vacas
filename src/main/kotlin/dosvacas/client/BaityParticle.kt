package dosvacas.client

import dosvacas.domain.BaityAnimation
import net.minecraft.client.multiplayer.ClientLevel
import net.minecraft.client.particle.Particle
import net.minecraft.client.particle.ParticleProvider
import net.minecraft.client.particle.SingleQuadParticle
import net.minecraft.client.particle.SpriteSet
import net.minecraft.core.particles.SimpleParticleType
import net.minecraft.util.RandomSource

/**
 * Moves, grows and lives like vanilla's HeartParticle (whose constructor is private), and plays the
 * «baityBaitychiquito2» emote.
 */
class BaityParticle(level: ClientLevel, x: Double, y: Double, z: Double, private val frames: SpriteSet) :
    SingleQuadParticle(level, x, y, z, 0.0, 0.0, 0.0, frames.get(0, BaityAnimation.FRAMES - 1)) {

    init {
        // As HeartParticle
        speedUpWhenYMotionIsBlocked = true
        friction = 0.86f
        xd *= 0.01
        yd *= 0.01
        zd *= 0.01
        yd += 0.1
        quadSize *= 1.5f
        lifetime = 16
        hasPhysics = false
    }

    override fun getLayer(): Layer = Layer.OPAQUE

    override fun getQuadSize(a: Float): Float = quadSize * ((age + a) / lifetime * 32.0f).coerceIn(0.0f, 1.0f)

    override fun tick() {
        super.tick()
        if (!removed) setSprite(frames.get(BaityAnimation.frameAt(age), BaityAnimation.FRAMES - 1))
    }

    class Provider(private val frames: SpriteSet) : ParticleProvider<SimpleParticleType> {
        override fun createParticle(
            options: SimpleParticleType, level: ClientLevel, x: Double, y: Double, z: Double,
            xAux: Double, yAux: Double, zAux: Double, random: RandomSource,
        ): Particle = BaityParticle(level, x, y, z, frames)
    }
}
