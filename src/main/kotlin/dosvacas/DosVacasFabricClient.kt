package dosvacas

//? if fabric {
import dosvacas.client.BaityFaceLayer
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityRenderLayerRegistrationCallback
import net.minecraft.client.model.EntityModel
import net.minecraft.client.particle.HeartParticle
import net.minecraft.client.renderer.entity.CowRenderer
import net.minecraft.client.renderer.entity.MushroomCowRenderer
import net.minecraft.client.renderer.entity.layers.RenderLayer
import net.minecraft.client.renderer.entity.state.EntityRenderState

object DosVacasFabricClient : ClientModInitializer {
    override fun onInitializeClient() {
        // «Baitys» behave exactly like hearts: only the texture changes
        ParticleProviderRegistry.getInstance().register(ModContent.BAITY) { sprites -> HeartParticle.Provider(sprites) }
        LivingEntityRenderLayerRegistrationCallback.EVENT.register { type, renderer, helper, _ ->
            val id = BaityCow.typeId(type)
            when (renderer) {
                is CowRenderer -> helper.register(loose(BaityFaceLayer(renderer, id)))
                is MushroomCowRenderer -> helper.register(loose(BaityFaceLayer(renderer, id)))
            }
        }
    }

    /**
     * Fabric asks for a layer whose model is an EntityModel of exactly its render state; cow models
     * are EntityModel<LivingEntityRenderState>, which vanilla accepts (EntityModel<? super S>).
     */
    @Suppress("UNCHECKED_CAST")
    private fun loose(layer: RenderLayer<*, *>) = layer as RenderLayer<EntityRenderState, EntityModel<EntityRenderState>>
}
//?}
