package net.soul.backporting_stuff.client;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.soul.backporting_stuff.BackportingStuff;
import net.soul.backporting_stuff.util.ModConfigBuilderExt;

@EventBusSubscriber(modid = BackportingStuff.MOD_ID)
public class Config {
    private static final ModConfigSpec.Builder RAW_BUILDER = new ModConfigSpec.Builder();
    private static final ModConfigBuilderExt BUILDER = (ModConfigBuilderExt) RAW_BUILDER;

    // 1.21.2 - Bug Fixes
    public static final ModConfigSpec.BooleanValue PROT_UNDERWATER_DECO;
    public static final ModConfigSpec.BooleanValue PROT_MOB_GRIEFING_DECO;

    // 1.21.2 - Changes
    public static final ModConfigSpec.BooleanValue SNEAK_SLIME_BLOCK_NO_DAMAGE;
    public static final ModConfigSpec.BooleanValue ENDER_PEARL_CHUNK_LOADING;
    public static final ModConfigSpec.BooleanValue SALMON_SIZE_VARIANTS;
    public static final ModConfigSpec.BooleanValue AQUATIC_BABIES;

    // 1.21.2 - Additions
    public static final ModConfigSpec.BooleanValue BREEZE_POINT_BLANK_ATTACK;
    public static final ModConfigSpec.BooleanValue HIGH_CONTRAST_BLOCK_OUTLINES;
    static {
        // 1.21.2
        BUILDER.commentKey("backporting_stuff.configuration.category.v1212")
                .translation("backporting_stuff.configuration.category.v1212")
                .push("v1212");

        // Bug Fixes
        BUILDER.commentKey("backporting_stuff.configuration.category.v1212.bug_fixes")
                .translation("backporting_stuff.configuration.category.v1212.bug_fixes")
                .push("bug_fixes");

        PROT_UNDERWATER_DECO = BUILDER
                .commentKey("backporting_stuff.configuration.category.v1212.bug_fixes.mc_3697.tooltip")
                .translation("backporting_stuff.configuration.category.v1212.bug_fixes.mc_3697")
                .define("protUnderWaterDeco", true);
        PROT_MOB_GRIEFING_DECO = BUILDER
                .commentKey("backporting_stuff.configuration.category.v1212.bug_fixes.mc_1673.tooltip")
                .translation("backporting_stuff.configuration.category.v1212.bug_fixes.mc_1673")
                .define("protMobGriefingDeco", true);
        RAW_BUILDER.pop();

        // Changes
        BUILDER.commentKey("backporting_stuff.configuration.category.v1212.changes")
                .translation("backporting_stuff.configuration.category.v1212.changes")
                .push("changes");
        SNEAK_SLIME_BLOCK_NO_DAMAGE = BUILDER
                .commentKey("backporting_stuff.configuration.category.v1212.changes.ssbnd.tooltip")
                .translation("backporting_stuff.configuration.category.v1212.changes.ssbnd")
                .define("sneakSlimeBlockNoDamage", true);
        ENDER_PEARL_CHUNK_LOADING = BUILDER
                .commentKey("backporting_stuff.configuration.category.v1212.changes.epchl.tooltip")
                .translation("backporting_stuff.configuration.category.v1212.changes.epchl")
                .define("enderPearlChunkLoading", true);
        RAW_BUILDER.pop();

        // Additions
        BUILDER.commentKey("backporting_stuff.configuration.category.v1212.additions")
                .translation("backporting_stuff.configuration.category.v1212.additions")
                .push("additions");
        BREEZE_POINT_BLANK_ATTACK = BUILDER
                .commentKey("backporting_stuff.configuration.category.v1212.additions.bpba.tooltip")
                .translation("backporting_stuff.configuration.category.v1212.additions.bpba")
                .define("breezePointBlankAttack", true);
        SALMON_SIZE_VARIANTS = BUILDER
                .commentKey("backporting_stuff.configuration.category.v1212.additions.ssv.tooltip")
                .translation("backporting_stuff.configuration.category.v1212.additions.ssv")
                .define("salmonSizeVariants", true);
        AQUATIC_BABIES = BUILDER
                .commentKey("backporting_stuff.configuration.category.v1212.additions.ab.tooltip")
                .translation("backporting_stuff.configuration.category.v1212.additions.ab")
                .define("aquaticBabies", true);
        HIGH_CONTRAST_BLOCK_OUTLINES = BUILDER
                .commentKey("backporting_stuff.configuration.category.v1212.additions.hcbo.tooltip")
                .translation("backporting_stuff.configuration.category.v1212.additions.hcbo")
                .define("highContrastBlockOutlines", false);
        RAW_BUILDER.pop();

        RAW_BUILDER.pop();
    }

    public static final ModConfigSpec SPEC = RAW_BUILDER.build();

    // 1.21.2 - Bug Fixes
    public static boolean protUnderWaterDeco = true;
    public static boolean protMobGriefingDeco = true;

    // 1.21.2 - Changes
    public static boolean sneakSlimeBlockNoDamage = true;
    public static boolean enderPearlChunkLoading = true;
    public static boolean salmonSizeVariants = true;
    public static boolean aquaticBabies = true;

    // 1.21.2 - Additions
    public static boolean breezePointBlankAttack = true;
    public static boolean highContrastBlockOutlines = false;

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
        syncFromSpec();
    }

    public static void syncFromSpec() {
        protUnderWaterDeco = PROT_UNDERWATER_DECO.get();
        protMobGriefingDeco = PROT_MOB_GRIEFING_DECO.get();

        sneakSlimeBlockNoDamage = SNEAK_SLIME_BLOCK_NO_DAMAGE.get();
        enderPearlChunkLoading = ENDER_PEARL_CHUNK_LOADING.get();
        salmonSizeVariants = SALMON_SIZE_VARIANTS.get();
        aquaticBabies = AQUATIC_BABIES.get();

        breezePointBlankAttack = BREEZE_POINT_BLANK_ATTACK.get();
        highContrastBlockOutlines = HIGH_CONTRAST_BLOCK_OUTLINES.get();
    }
}
