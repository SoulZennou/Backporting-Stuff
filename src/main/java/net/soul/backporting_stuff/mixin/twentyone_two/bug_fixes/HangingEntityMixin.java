package net.soul.backporting_stuff.mixin.twentyone_two.bug_fixes;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.decoration.HangingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.soul.backporting_stuff.client.Config;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class HangingEntityMixin {
    @Shadow public abstract boolean isInWater();
    @Shadow public abstract BlockPos blockPosition();
    @Shadow public abstract Level level();

    @Inject(method = "isInvulnerableTo(Lnet/minecraft/world/damagesource/DamageSource;)Z", at = @At("HEAD"), cancellable = true)
    private void makeDecorationsInvulnerable(DamageSource source, CallbackInfoReturnable<Boolean> cir) {
        if (!bs$isBuggedEntity((Entity) (Object) this)) return;

        // MC-3697
        if (Config.protUnderWaterDeco) {
            boolean submerged = this.isInWater() || this.level().getFluidState(this.blockPosition()).is(FluidTags.WATER);
            if (source.is(DamageTypeTags.IS_EXPLOSION) && submerged) {
                cir.setReturnValue(true);
                return;
            }
        }

        // MC-1673
        if (Config.protMobGriefingDeco) {
            Entity attacker = source.getEntity();
            if (attacker != null && !(attacker instanceof Player))
                if (!this.level().getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING))
                    cir.setReturnValue(true);
        }
    }

    @Unique
    private static boolean bs$isBuggedEntity(Entity self) {
        return self instanceof HangingEntity || self instanceof ArmorStand;
    }
}