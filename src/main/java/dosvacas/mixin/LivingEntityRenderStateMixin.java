package dosvacas.mixin;

import dosvacas.client.InLoveRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

/** Room in the render state for «in love», filled by LivingEntityRendererMixin. */
@Mixin(LivingEntityRenderState.class)
public abstract class LivingEntityRenderStateMixin implements InLoveRenderState {
    @Unique
    private boolean dosVacas$inLove;

    @Override
    public boolean dosVacasInLove() {
        return dosVacas$inLove;
    }

    @Override
    public void dosVacasSetInLove(boolean inLove) {
        dosVacas$inLove = inLove;
    }
}
