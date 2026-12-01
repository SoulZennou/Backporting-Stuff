package net.soul.backporting_stuff.mixin.twentyone_two.additions;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.Dolphin;
import net.minecraft.world.entity.animal.Salmon;
import net.minecraft.world.entity.animal.Squid;
import net.soul.backporting_stuff.util.AquaticAgeAccess;
import net.soul.backporting_stuff.util.SalmonSizeAccess;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class BackportEntityDataMixin implements SalmonSizeAccess, AquaticAgeAccess {
    @Shadow @Final protected SynchedEntityData entityData;
    @Shadow public abstract void refreshDimensions();
    @Shadow protected abstract void defineSynchedData(SynchedEntityData.Builder builder);

    @Unique private static final EntityDataAccessor<String> SALMON_TYPE = SynchedEntityData.defineId(Entity.class, EntityDataSerializers.STRING);
    @Unique private static final EntityDataAccessor<Boolean> AQUATIC_BABY = SynchedEntityData.defineId(Entity.class, EntityDataSerializers.BOOLEAN);
    @Unique private int bs$aquaticAge = 0;

    @Redirect(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;defineSynchedData(Lnet/minecraft/network/syncher/SynchedEntityData$Builder;)V"))
    private void initBackportData(Entity instance, SynchedEntityData.Builder builder) {
        this.defineSynchedData(builder);
        builder.define(SALMON_TYPE, "medium");
        builder.define(AQUATIC_BABY, false);
    }

    @Inject(method = "saveWithoutId(Lnet/minecraft/nbt/CompoundTag;)Lnet/minecraft/nbt/CompoundTag;", at = @At("TAIL"))
    private void saveBackportNbt(CompoundTag tag, CallbackInfoReturnable<CompoundTag> cir) {
        Entity self = (Entity) (Object) this;
        if (self instanceof Salmon) {
            tag.putString("type", this.bs$getSalmonSize());
        } else if (self instanceof Squid || self instanceof Dolphin)
            tag.putInt("Age", this.bs$aquaticAge);
    }

    @Inject(method = "load(Lnet/minecraft/nbt/CompoundTag;)V", at = @At("TAIL"))
    private void loadBackportNbt(CompoundTag tag, CallbackInfo ci) {
        Entity self = (Entity) (Object) this;
        if (self instanceof Salmon && tag.contains("type")) {
            String size = tag.getString("type");

            if (size.equals("small") || size.equals("medium") || size.equals("large")) this.bs$setSalmonSize(size);
        } else if ((self instanceof Squid || self instanceof Dolphin) && tag.contains("Age"))
            this.bs$setAquaticAge(tag.getInt("Age"));
    }

    @Inject(method = "onSyncedDataUpdated(Lnet/minecraft/network/syncher/EntityDataAccessor;)V", at = @At("TAIL"))
    private void onBackportDataUpdated(EntityDataAccessor<?> key, CallbackInfo ci) {
        if (SALMON_TYPE.equals(key) || AQUATIC_BABY.equals(key)) this.refreshDimensions();
    }

    @Override
    public String bs$getSalmonSize() {
        return this.entityData.get(SALMON_TYPE);
    }

    @Override
    public void bs$setSalmonSize(String size) {
        this.entityData.set(SALMON_TYPE, size);
        this.refreshDimensions();
    }

    @Override
    public boolean bs$isAquaticBaby() {
        return this.entityData.get(AQUATIC_BABY);
    }

    @Override
    public int bs$getAquaticAge() {
        return this.bs$aquaticAge;
    }

    @Override
    public void bs$setAquaticAge(int age) {
        this.bs$aquaticAge = age;
        this.entityData.set(AQUATIC_BABY, age < 0);
        this.refreshDimensions();
    }
}
