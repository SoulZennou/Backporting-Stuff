package net.soul.backporting_stuff.mixin.twentyone_two.changes;

import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.saveddata.maps.MapDecorationType;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(MapItemSavedData.class)
public interface MapItemSavedDataInvoker {
    @Invoker("addDecoration")
    void invokeAddDecoration(Holder<MapDecorationType> type, LevelAccessor level, String id, double x, double z, double rotation, Component name);
}
