package net.soul.backporting_stuff.mixin.twentyone_two.additions;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MaceItem;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DamageSource.class)
public abstract class DamageSourceMaceMixin {
    @Shadow @Nullable public abstract Entity getEntity();
    @Shadow @Nullable public abstract Entity getDirectEntity();

    @Inject(method = "getLocalizedDeathMessage", at = @At("HEAD"), cancellable = true)
    private void backport$maceSmashDeathMessage(LivingEntity victim, CallbackInfoReturnable<Component> cir) {
        if (this.getDirectEntity() instanceof LivingEntity attacker) {
            ItemStack weapon = attacker.getMainHandItem();
            if (weapon.getItem() instanceof MaceItem && MaceItem.canSmashAttack(attacker)) {
                Entity killer = this.getEntity() != null ? this.getEntity() : attacker;
                if (weapon.has(DataComponents.CUSTOM_NAME)) {
                    cir.setReturnValue(Component.translatable("death.attack.mace_smash.item",
                            victim.getDisplayName(), killer.getDisplayName(), weapon.getDisplayName()));
                } else
                    cir.setReturnValue(Component.translatable("death.attack.mace_smash",
                            victim.getDisplayName(), killer.getDisplayName()));
            }
        }
    }
}
