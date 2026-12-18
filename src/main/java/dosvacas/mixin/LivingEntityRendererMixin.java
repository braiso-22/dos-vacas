package dosvacas.mixin;

import dosvacas.BaityCow;
import dosvacas.client.InLoveRenderState;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Copies a cow's «in love» into its render state, for BaityFaceLayer. */
@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin {
    // Full descriptor: the class also has a bridge method with the same name
    @Inject(
        method = "extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V",
        at = @At("TAIL")
    )
    private void dosVacas$extractInLove(LivingEntity entity, LivingEntityRenderState state, float partialTicks, CallbackInfo ci) {
        ((InLoveRenderState) state).dosVacasSetInLove(BaityCow.isInLove(entity));
    }
}
