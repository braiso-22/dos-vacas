package dosvacas

//? if fabric {
import net.fabricmc.api.ModInitializer
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate
import net.fabricmc.fabric.api.attachment.v1.AttachmentType
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.network.codec.ByteBufCodecs
import net.minecraft.world.entity.Entity

object DosVacasFabric : ModInitializer {
    private val IN_LOVE: AttachmentType<Boolean> = AttachmentRegistry.create(ModContent.IN_LOVE_ID) { builder ->
        builder.syncWith(ByteBufCodecs.BOOL, AttachmentSyncPredicate.all())
    }

    override fun onInitialize() {
        DosVacas.init()
        ModContent.registerSounds { id, sound -> Registry.register(BuiltInRegistries.SOUND_EVENT, id, sound) }
        ModContent.registerParticles { id, particle -> Registry.register(BuiltInRegistries.PARTICLE_TYPE, id, particle) }
        BaityCow.loveStore = object : BaityCow.LoveStore {
            override fun isInLove(cow: Entity): Boolean = cow.getAttachedOrElse(IN_LOVE, false)

            override fun setInLove(cow: Entity, inLove: Boolean) {
                if (inLove) cow.setAttached(IN_LOVE, true) else cow.removeAttached(IN_LOVE)
            }
        }
    }
}
//?}
