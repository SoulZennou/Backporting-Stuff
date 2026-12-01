package net.soul.backporting_stuff.mixin.twentyone_two.additions;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ambient.Bat;
import net.minecraft.world.level.LevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Bat.class)
public class BatMixin {
    @Inject(method = "checkBatSpawnRules", at = @At("HEAD"), cancellable = true)
    private static void allowAnyHeightBatSpawn(EntityType<Bat> type, LevelAccessor level, MobSpawnType reason, BlockPos pos,
                                               RandomSource random, CallbackInfoReturnable<Boolean> cir) {
        if (pos.getY() >= level.getSeaLevel()) {
            int light = level.getMaxLocalRawBrightness(pos);
            if (light <= 3 && level.getBlockState(pos.below()).isSolidRender(level, pos.below())) cir.setReturnValue(true);
        }
    }
}
