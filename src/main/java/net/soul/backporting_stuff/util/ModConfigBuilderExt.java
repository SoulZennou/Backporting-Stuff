package net.soul.backporting_stuff.util;

import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.HashSet;
import java.util.Set;

public interface ModConfigBuilderExt {
    Set<String> COMMENT_KEYS = new HashSet<>();

    default ModConfigSpec.Builder commentKey(String translationKey) {
        COMMENT_KEYS.add(translationKey);
        return ((ModConfigSpec.Builder) (Object) this).comment(translationKey);
    }
}
