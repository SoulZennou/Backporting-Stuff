package net.soul.backporting_stuff.mixin.twentyone_two.bug_fixes;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.npc.AbstractVillager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerLevel.class)
public class ServerLevelMixin {
    @Inject(method = "shouldDiscardEntity(Lnet/minecraft/world/entity/Entity;)Z", at = @At("HEAD"), cancellable = true)
    private void keepExistingVillagers(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        // MC-379
        if (entity instanceof AbstractVillager)
            cir.setReturnValue(false);
    }
}
