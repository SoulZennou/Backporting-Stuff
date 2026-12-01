package net.soul.backporting_stuff.mixin.twentyone_two.additions;

import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.animal.Dolphin;
import net.minecraft.world.entity.animal.Salmon;
import net.minecraft.world.entity.animal.Squid;
import net.minecraft.world.level.ServerLevelAccessor;
import net.soul.backporting_stuff.client.Config;
import net.soul.backporting_stuff.util.AquaticAgeAccess;
import net.soul.backporting_stuff.util.SalmonSizeAccess;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Mob.class)
public class BackportMobMixin {
    @Inject(method = "finalizeSpawn", at = @At("RETURN"))
    private void applyNaturalVariants(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason, SpawnGroupData spawnData, CallbackInfoReturnable<SpawnGroupData> cir) {
        float roll = level.getRandom().nextFloat();
        if ((Object) this instanceof Salmon && Config.salmonSizeVariants) {
            String chosen = "large";
            if (roll <= 0.315F) {
                chosen = "small";
            } else if (roll <= 0.842F) chosen = "medium";
            ((SalmonSizeAccess) this).bs$setSalmonSize(chosen);
        } else if (((Object) this instanceof Squid || (Object) this instanceof Dolphin) && Config.aquaticBabies)
            if (roll <= 0.05F) ((AquaticAgeAccess) this).bs$setAquaticAge(-24000);
    }

    @Inject(method = "setBaby", at = @At("HEAD"), cancellable = true)
    private void applyAquaticBaby(boolean baby, CallbackInfo ci) {
        if ((Object) this instanceof Squid || (Object) this instanceof Dolphin) {
            ((AquaticAgeAccess) this).bs$setAquaticAge(baby ? -24000 : 0);
            ci.cancel();
        }
    }
}
