package dosvacas

//? if neoforge {
/*import net.minecraft.core.registries.Registries
import net.minecraft.network.codec.ByteBufCodecs
import net.minecraft.world.entity.Entity
import net.neoforged.neoforge.attachment.AttachmentType
import net.neoforged.neoforge.registries.NeoForgeRegistries
import net.neoforged.fml.common.Mod
import net.neoforged.fml.loading.FMLEnvironment
import net.neoforged.neoforge.registries.RegisterEvent
import thedarkcolour.kotlinforforge.neoforge.forge.MOD_BUS

@Mod(DosVacas.MOD_ID)
object DosVacasNeoForge {
    private val IN_LOVE: AttachmentType<Boolean> = AttachmentType.builder { -> false }.sync(ByteBufCodecs.BOOL).build()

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
                NeoForgeRegistries.Keys.ATTACHMENT_TYPES -> event.register(NeoForgeRegistries.Keys.ATTACHMENT_TYPES, ModContent.IN_LOVE_ID) { IN_LOVE }
            }
        }
        BaityCow.loveStore = object : BaityCow.LoveStore {
            override fun isInLove(cow: Entity): Boolean = cow.getData(IN_LOVE)

            override fun setInLove(cow: Entity, inLove: Boolean) {
                cow.setData(IN_LOVE, inLove)
            }
        }
        if (FMLEnvironment.getDist().isClient) DosVacasNeoForgeClient.init()
    }
}
*///?}
