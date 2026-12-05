package net.soul.backporting_stuff.mixin.twentyone_two.changes;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class EntityPortalCooldownMixin {
    @Inject(method = "getDimensionChangingDelay", at = @At("HEAD"), cancellable = true)
    private void shortNonPlayerPortalCooldown(CallbackInfoReturnable<Integer> cir) {
        if (!((Object) this instanceof Player)) cir.setReturnValue(10);
    }
}
