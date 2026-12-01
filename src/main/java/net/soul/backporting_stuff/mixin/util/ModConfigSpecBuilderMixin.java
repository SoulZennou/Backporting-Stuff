package net.soul.backporting_stuff.mixin.util;

import net.neoforged.neoforge.common.ModConfigSpec;
import net.soul.backporting_stuff.util.ModConfigBuilderExt;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = ModConfigSpec.Builder.class, remap = false)
public abstract class ModConfigSpecBuilderMixin implements ModConfigBuilderExt {
}
