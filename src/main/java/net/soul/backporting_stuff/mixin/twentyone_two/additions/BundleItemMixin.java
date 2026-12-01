package net.soul.backporting_stuff.mixin.twentyone_two.additions;

import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.BundleItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(BundleItem.class)
public class BundleItemMixin {
    @ModifyVariable(method = "overrideStackedOnOther", at = @At("HEAD"), argsOnly = true)
    private ClickAction flipStackedOnOtherClick(ClickAction action, ItemStack stack, Slot slot) {
        if (!slot.hasItem()) return action;
        return action == ClickAction.PRIMARY ? ClickAction.SECONDARY : ClickAction.PRIMARY;
    }

    @ModifyVariable(method = "overrideOtherStackedOnMe", at = @At("HEAD"), argsOnly = true)
    private ClickAction flipOtherStackedOnMeClick(ClickAction action, ItemStack stack, ItemStack other) {
        if (other.isEmpty()) return action;
        return action == ClickAction.PRIMARY ? ClickAction.SECONDARY : ClickAction.PRIMARY;
    }

    @Inject(method = "appendHoverText", at = @At("HEAD"), cancellable = true)
    private void hideLegacyFullnessText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag, CallbackInfo ci) {
        ci.cancel();
    }
}
