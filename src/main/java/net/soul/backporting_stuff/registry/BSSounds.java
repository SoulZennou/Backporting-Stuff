package net.soul.backporting_stuff.registry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class BSSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, "minecraft");

    public static final DeferredHolder<SoundEvent, SoundEvent> SPAWNER_BREAK = register("block.spawner.break");
    public static final DeferredHolder<SoundEvent, SoundEvent> SPAWNER_FALL = register("block.spawner.fall");
    public static final DeferredHolder<SoundEvent, SoundEvent> SPAWNER_HIT = register("block.spawner.hit");
    public static final DeferredHolder<SoundEvent, SoundEvent> SPAWNER_PLACE = register("block.spawner.place");
    public static final DeferredHolder<SoundEvent, SoundEvent> SPAWNER_STEP = register("block.spawner.step");
    public static final DeferredHolder<SoundEvent, SoundEvent> HUD_BUBBLE_POP = register("ui.hud.bubble_pop");

    private static DeferredHolder<SoundEvent, SoundEvent> register(String name) {
        return SOUNDS.register(name, () -> SoundEvent.createVariableRangeEvent(ResourceLocation.withDefaultNamespace(name)));
    }

    public static void register(IEventBus bus) {
        SOUNDS.register(bus);
    }
}
