package dosvacas.mixin;

import dosvacas.BaityCow;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.animal.Animal;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Vanilla shows hearts while an animal is in love (aiStep) and when it breeds (entity event 18,
 * handleEntityEvent), and finishes every breeding in finalizeSpawnChildFromBreeding. «In love»
 * stays on the server: cows send it to the client here, for Baity's happy face.
 */
@Mixin(Animal.class)
public abstract class AnimalMixin {
    @ModifyArg(
        method = {"aiStep", "handleEntityEvent"},
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/level/Level;addParticle(Lnet/minecraft/core/particles/ParticleOptions;DDDDDD)V"
        ),
        index = 0
    )
    private ParticleOptions dosVacas$baityInsteadOfHearts(ParticleOptions particle) {
        return BaityCow.particleFor((Animal) (Object) this, particle);
    }

    @Inject(method = "finalizeSpawnChildFromBreeding", at = @At("TAIL"))
    private void dosVacas$imagina(ServerLevel level, Animal partner, @Nullable AgeableMob offspring, CallbackInfo ci) {
        BaityCow.onBirth(level, (Animal) (Object) this);
    }

    @Inject(method = "aiStep", at = @At("TAIL"))
    private void dosVacas$syncInLove(CallbackInfo ci) {
        Animal self = (Animal) (Object) this;
        if (!self.level().isClientSide()) BaityCow.syncInLove(self);
    }
}
