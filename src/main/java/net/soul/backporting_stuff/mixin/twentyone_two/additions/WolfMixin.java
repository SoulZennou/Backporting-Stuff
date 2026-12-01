package net.soul.backporting_stuff.mixin.twentyone_two.additions;

import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Wolf.class)
public class WolfMixin {
    @Inject(method = "isFood", at = @At("HEAD"), cancellable = true)
    private void allowFishAndRabbitStew(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (stack.is(Items.COD) || stack.is(Items.COOKED_COD) || stack.is(Items.SALMON) || stack.is(Items.COOKED_SALMON) ||
                stack.is(Items.TROPICAL_FISH) || stack.is(Items.PUFFERFISH) || stack.is(Items.RABBIT_STEW)) {
            cir.setReturnValue(true);
        }
    }
}
