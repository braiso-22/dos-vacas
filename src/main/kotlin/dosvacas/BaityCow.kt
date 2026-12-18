package dosvacas

import dosvacas.domain.BaityCows
import net.minecraft.core.particles.ParticleOptions
import net.minecraft.core.particles.ParticleTypes
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.server.level.ServerLevel
import net.minecraft.sounds.SoundSource
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.EntityType
import net.minecraft.world.entity.animal.Animal

/** Adapter: translates what happens to animals (from `AnimalMixin`) into [BaityCows] rules. */
object BaityCow {
    /**
     * Where a cow keeps «in love» for the client (vanilla keeps it on the server only): a synced
     * attachment, set by each loader. NeoForge does not allow synced entity data on vanilla entities.
     */
    interface LoveStore {
        fun isInLove(cow: Entity): Boolean
        fun setInLove(cow: Entity, inLove: Boolean)
    }

    lateinit var loveStore: LoveStore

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

    /** Server side, every tick: tells the client whether [animal], if a cow, is in love. */
    @JvmStatic
    fun syncInLove(animal: Animal) {
        if (!BaityCows.isCow(typeId(animal.type))) return
        val inLove = animal.isInLove
        if (loveStore.isInLove(animal) != inLove) loveStore.setInLove(animal, inLove)
    }

    /** Whether [entity] is a cow in love; works on the client. */
    @JvmStatic
    fun isInLove(entity: Entity): Boolean = BaityCows.isCow(typeId(entity.type)) && loveStore.isInLove(entity)
}
