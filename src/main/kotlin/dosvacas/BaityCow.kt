package dosvacas

import dosvacas.domain.BaityCows
import net.minecraft.core.particles.ParticleOptions
import net.minecraft.core.particles.ParticleTypes
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.server.level.ServerLevel
import net.minecraft.sounds.SoundSource
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.EntityType

/** Adapter: translates what happens to animals (from `AnimalMixin`) into [BaityCows] rules. */
object BaityCow {
    fun typeId(type: EntityType<*>): String = BuiltInRegistries.ENTITY_TYPE.getKey(type).toString()

    /** The particle an animal shows when vanilla would show [particle]: «baitys» instead of hearts on cows. */
    @JvmStatic
    fun particleFor(animal: Entity, particle: ParticleOptions): ParticleOptions =
        if (particle === ParticleTypes.HEART && BaityCows.replacesHearts(typeId(animal.type))) ModContent.BAITY else particle

    /** A calf was just bred from [parent]: «Imagina que tienes 2 vacas» for everyone nearby. */
    @JvmStatic
    fun onBirth(level: ServerLevel, parent: Entity) {
        if (!BaityCows.playsAudioOnBirth(typeId(parent.type))) return
        level.playSound(null, parent.x, parent.y, parent.z, ModContent.IMAGINA, SoundSource.NEUTRAL, 1.0f, 1.0f)
    }
}
