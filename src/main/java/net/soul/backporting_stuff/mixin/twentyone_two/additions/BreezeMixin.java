package net.soul.backporting_stuff.mixin.twentyone_two.additions;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.breeze.Breeze;
import net.minecraft.world.entity.monster.breeze.Shoot;
import net.soul.backporting_stuff.client.Config;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Shoot.class)
public class BreezeMixin {
    @Inject(method = "isTargetWithinRange", at = @At("HEAD"), cancellable = true)
    private static void allowPointBlankBreezeShot(Breeze breeze, LivingEntity target, CallbackInfoReturnable<Boolean> cir) {
        if (!Config.breezePointBlankAttack) return;
        double distSq = breeze.distanceToSqr(target);
        cir.setReturnValue(distSq <= 24.0 * 24.0);
    }
}
