package dosvacas

//? if neoforge {
/*import net.minecraft.core.registries.Registries
import net.neoforged.fml.common.Mod
import net.neoforged.fml.loading.FMLEnvironment
import net.neoforged.neoforge.registries.RegisterEvent
import thedarkcolour.kotlinforforge.neoforge.forge.MOD_BUS

@Mod(DosVacas.MOD_ID)
object DosVacasNeoForge {
    init {
        DosVacas.init()

        MOD_BUS.addListener<RegisterEvent> { event ->
            when (event.registryKey) {
                Registries.SOUND_EVENT -> ModContent.registerSounds { id, sound ->
                    event.register(Registries.SOUND_EVENT, id) { sound }
                }
                Registries.PARTICLE_TYPE -> ModContent.registerParticles { id, particle ->
                    event.register(Registries.PARTICLE_TYPE, id) { particle }
                }
            }
        }
        if (FMLEnvironment.getDist().isClient) DosVacasNeoForgeClient.init()
    }
}
*///?}
