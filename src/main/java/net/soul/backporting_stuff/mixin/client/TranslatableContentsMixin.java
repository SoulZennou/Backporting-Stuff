package net.soul.backporting_stuff.mixin.client;

import net.minecraft.client.resources.language.I18n;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.soul.backporting_stuff.util.ModConfigBuilderExt;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(TranslatableContents.class)
public class TranslatableContentsMixin {
    @ModifyVariable(method = "<init>(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V", at = @At("HEAD"), argsOnly = true, ordinal = 1)
    private static String translateConfigFallbackComment(String fallback) {
        if (fallback != null) {
            String trimmed = fallback.trim();
            if (ModConfigBuilderExt.COMMENT_KEYS.contains(trimmed) && I18n.exists(trimmed)) return fallback.replace(trimmed, I18n.get(trimmed));
        }
        return fallback;
    }
}
