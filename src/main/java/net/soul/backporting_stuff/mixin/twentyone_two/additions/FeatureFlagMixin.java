package net.soul.backporting_stuff.mixin.twentyone_two.additions;

import net.minecraft.world.flag.FeatureFlag;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FeatureFlagSet.class)
public class FeatureFlagMixin {
    @Inject(method = "contains", at = @At("HEAD"), cancellable = true)
    private void unlockBundleFeatureFlag(FeatureFlag flag, CallbackInfoReturnable<Boolean> cir) {
        if (flag == FeatureFlags.BUNDLE) cir.setReturnValue(true);
    }
}
