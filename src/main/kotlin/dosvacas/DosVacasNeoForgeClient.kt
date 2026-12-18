package dosvacas

//? if neoforge {
/*import dosvacas.client.BaityFaceLayer
import net.minecraft.client.particle.HeartParticle
import net.minecraft.client.renderer.entity.CowRenderer
import net.minecraft.client.renderer.entity.EntityRenderer
import net.minecraft.client.renderer.entity.MushroomCowRenderer
import net.minecraft.world.entity.Entity
import net.neoforged.neoforge.client.event.EntityRenderersEvent
//? if >=26.4 {
/^import net.minecraft.client.core.registries.ClientRegistries
import net.minecraft.client.particle.ParticleProvider
import net.minecraft.client.particle.ParticleResources
import net.neoforged.neoforge.registries.RegisterEvent
^///?} else {
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent
//?}
import thedarkcolour.kotlinforforge.neoforge.forge.MOD_BUS

/** Client-only setup, kept apart so a server never loads client classes. */
object DosVacasNeoForgeClient {
    fun init() {
        // «Baitys» behave exactly like hearts: only the texture changes
        //? if >=26.4 {
        /^// Since 26.4 particle providers live in a client registry, under the id of their particle type
        MOD_BUS.addListener<RegisterEvent> { event ->
            if (event.registryKey == ClientRegistries.PARTICLE_PROVIDER) {
                event.register(ClientRegistries.PARTICLE_PROVIDER, ModContent.BAITY_ID) {
                    ParticleResources.instantiateSpriteParticleRegistration(ModContent.BAITY) { sprites -> HeartParticle.Provider(sprites) }
                        as ParticleProvider<*>
                }
            }
        }
        ^///?} else {
        MOD_BUS.addListener<RegisterParticleProvidersEvent> { event ->
            event.registerSpriteSet(ModContent.BAITY) { sprites -> HeartParticle.Provider(sprites) }
        }
        //?}
        MOD_BUS.addListener<EntityRenderersEvent.AddLayers> { event ->
            for (type in event.entityTypes) {
                val id = BaityCow.typeId(type)
                when (val renderer = event.getRenderer<Entity, EntityRenderer<Entity, *>>(type)) {
                    is CowRenderer -> renderer.addLayer(BaityFaceLayer(renderer, id))
                    is MushroomCowRenderer -> renderer.addLayer(BaityFaceLayer(renderer, id))
                }
            }
        }
    }
}
*///?}
