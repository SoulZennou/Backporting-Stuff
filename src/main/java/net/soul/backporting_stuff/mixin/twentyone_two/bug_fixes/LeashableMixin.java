package net.soul.backporting_stuff.mixin.twentyone_two.bug_fixes;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Leashable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Leashable.class)
public interface LeashableMixin {
    @Inject(method = "tickLeash", at = @At("HEAD"), cancellable = true)
    private static <E extends Entity & Leashable> void skipUnloadedHolderTick(E entity, CallbackInfo ci) {
        // MC-272971
        Entity holder = entity.getLeashHolder();
        if (holder != null && holder.level() == entity.level() && !holder.isAddedToLevel())
            ci.cancel();
    }
}
