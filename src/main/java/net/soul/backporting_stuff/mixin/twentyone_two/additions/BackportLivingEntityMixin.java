package net.soul.backporting_stuff.mixin.twentyone_two.additions;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Dolphin;
import net.minecraft.world.entity.animal.Salmon;
import net.minecraft.world.entity.animal.Squid;
import net.minecraft.world.level.Level;
import net.soul.backporting_stuff.client.Config;
import net.soul.backporting_stuff.util.AquaticAgeAccess;
import net.soul.backporting_stuff.util.SalmonSizeAccess;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class BackportLivingEntityMixin extends Entity {
    public BackportLivingEntityMixin(EntityType<?> type, Level level) {
        super(type, level);
    }

    @Inject(method = "isBaby", at = @At("HEAD"), cancellable = true)
    private void checkAquaticBaby(CallbackInfoReturnable<Boolean> cir) {
        if ((Object) this instanceof Squid || (Object) this instanceof Dolphin) cir.setReturnValue(((AquaticAgeAccess) this).bs$isAquaticBaby());
    }

    @Inject(method = "aiStep", at = @At("TAIL"))
    private void tickAquaticBabyGrowth(CallbackInfo ci) {
        if (!this.level().isClientSide && ((Object) this instanceof Squid || (Object) this instanceof Dolphin)) {
            AquaticAgeAccess access = (AquaticAgeAccess) this;
            int age = access.bs$getAquaticAge();
            if (age < 0) access.bs$setAquaticAge(age + 1);
        }
    }

    @Inject(method = "getScale", at = @At("HEAD"), cancellable = true)
    private void applyVariantScale(CallbackInfoReturnable<Float> cir) {
        if ((Object) this instanceof Salmon && Config.salmonSizeVariants) {
            String size = ((SalmonSizeAccess) this).bs$getSalmonSize();
            if ("small".equals(size)) {
                cir.setReturnValue(0.5F);
            } else if ("large".equals(size)) {
                cir.setReturnValue(1.5F);
            } else cir.setReturnValue(1.0F);
        } else if (((Object) this instanceof Squid || (Object) this instanceof Dolphin)
                && Config.aquaticBabies && ((AquaticAgeAccess) this).bs$isAquaticBaby())
            cir.setReturnValue(0.5F);
    }
}
