package dosvacas

//? if fabric {
import net.fabricmc.api.ModInitializer
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries

object DosVacasFabric : ModInitializer {
    override fun onInitialize() {
        DosVacas.init()
        ModContent.registerSounds { id, sound -> Registry.register(BuiltInRegistries.SOUND_EVENT, id, sound) }
        ModContent.registerParticles { id, particle -> Registry.register(BuiltInRegistries.PARTICLE_TYPE, id, particle) }
    }
}
//?}
