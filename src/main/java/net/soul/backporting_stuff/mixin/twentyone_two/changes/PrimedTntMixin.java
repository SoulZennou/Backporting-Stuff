package net.soul.backporting_stuff.mixin.twentyone_two.changes;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PrimedTnt.class)
public abstract class PrimedTntMixin extends Entity {
    @Unique private float bs$explosionPower = 4.0F;

    public PrimedTntMixin(EntityType<?> type, Level level) {
        super(type, level);
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void saveExplosionPower(CompoundTag tag, CallbackInfo ci) {
        if (this.bs$explosionPower != 4.0F) tag.putFloat("explosion_power", this.bs$explosionPower);
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void readExplosionPower(CompoundTag tag, CallbackInfo ci) {
        if (tag.contains("explosion_power", 99)) this.bs$explosionPower = Math.clamp(tag.getFloat("explosion_power"), 0.0F, 128.0F);
    }

    @ModifyArg(method = "explode",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;explode(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/damagesource/DamageSource;Lnet/minecraft/world/level/ExplosionDamageCalculator;DDDFZLnet/minecraft/world/level/Level$ExplosionInteraction;)Lnet/minecraft/world/level/Explosion;"), index = 6)
    private float modifyTntExplosionRadius(float originalRadius) {
        return this.bs$explosionPower;
    }
}
