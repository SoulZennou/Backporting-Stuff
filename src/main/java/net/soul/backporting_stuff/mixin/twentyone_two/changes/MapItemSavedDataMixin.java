package net.soul.backporting_stuff.mixin.twentyone_two.changes;

import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.saveddata.maps.MapDecorationType;
import net.minecraft.world.level.saveddata.maps.MapDecorationTypes;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(MapItemSavedData.class)
public abstract class MapItemSavedDataMixin {
    @Shadow public abstract void removeDecoration(String id);

    @Redirect(method = "tickCarriedBy",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/saveddata/maps/MapItemSavedData;addDecoration(Lnet/minecraft/core/Holder;Lnet/minecraft/world/level/LevelAccessor;Ljava/lang/String;DDDLnet/minecraft/network/chat/Component;)V"))
    private void hideMapIconWithPumpkin(MapItemSavedData instance, Holder<MapDecorationType> type, LevelAccessor level, String id,
            double x, double z, double rotation, Component name, Player player) {
        if (type.is(MapDecorationTypes.PLAYER) && player.getItemBySlot(EquipmentSlot.HEAD).is(Items.CARVED_PUMPKIN)) {
            this.removeDecoration(id);
            return;
        }
        ((MapItemSavedDataInvoker) instance).invokeAddDecoration(type, level, id, x, z, rotation, name);
    }
}