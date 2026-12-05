package net.soul.backporting_stuff.client;

import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import me.shedaniel.clothconfig2.impl.builders.SubCategoryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ClothConfigScreen {
    public static Screen create(Screen parent) {
        ConfigBuilder builder = ConfigBuilder.create().setParentScreen(parent).setTitle(Component.translatable("backporting_stuff.configuration.mod_name"));
        ConfigEntryBuilder entryBuilder = builder.entryBuilder();
        ConfigCategory general = builder.getOrCreateCategory(Component.translatable("backporting_stuff.configuration.category.general"));

        // 1.21.2
        SubCategoryBuilder v1212 = entryBuilder
                .startSubCategory(Component.translatable("backporting_stuff.configuration.category.v1212")).setExpanded(false);

        // 1.21.2 - Bug Fixes
        SubCategoryBuilder v1212_bugFixes = entryBuilder
                .startSubCategory(Component.translatable("backporting_stuff.configuration.category.v1212.bug_fixes")).setExpanded(false);

        v1212_bugFixes.add(entryBuilder
                .startBooleanToggle(Component.translatable("backporting_stuff.configuration.category.v1212.bug_fixes.mc_3697"), Config.PROT_UNDERWATER_DECO.get())
                .setDefaultValue(true)
                .setTooltip(Component.translatable("backporting_stuff.configuration.category.v1212.bug_fixes.mc_3697.tooltip")).setSaveConsumer(Config.PROT_UNDERWATER_DECO::set)
                .build());

        v1212_bugFixes.add(entryBuilder
                .startBooleanToggle(Component.translatable("backporting_stuff.configuration.category.v1212.bug_fixes.mc_1673"), Config.PROT_MOB_GRIEFING_DECO.get())
                .setDefaultValue(true)
                .setTooltip(Component.translatable("backporting_stuff.configuration.category.v1212.bug_fixes.mc_1673.tooltip")).setSaveConsumer(Config.PROT_MOB_GRIEFING_DECO::set)
                .build());

        // 1.21.2 - Changes
        SubCategoryBuilder v1212_changes = entryBuilder
                .startSubCategory(Component.translatable("backporting_stuff.configuration.category.v1212.changes")).setExpanded(false);

        v1212_changes.add(entryBuilder
                .startBooleanToggle(Component.translatable("backporting_stuff.configuration.category.v1212.changes.ssbnd"), Config.SNEAK_SLIME_BLOCK_NO_DAMAGE.get())
                .setDefaultValue(true)
                .setTooltip(Component.translatable("backporting_stuff.configuration.category.v1212.changes.ssbnd.tooltip"))
                .setSaveConsumer(Config.SNEAK_SLIME_BLOCK_NO_DAMAGE::set)
                .build());

        v1212_changes.add(entryBuilder.startBooleanToggle(Component.translatable("backporting_stuff.configuration.category.v1212.changes.epchl"), Config.ENDER_PEARL_CHUNK_LOADING.get())
                .setDefaultValue(true)
                .setTooltip(Component.translatable("backporting_stuff.configuration.category.v1212.changes.epchl.tooltip"))
                .setSaveConsumer(Config.ENDER_PEARL_CHUNK_LOADING::set)
                .build());

        // 1.21.2 - Additions
        SubCategoryBuilder v1212_additions = entryBuilder
                .startSubCategory(Component.translatable("backporting_stuff.configuration.category.v1212.additions")).setExpanded(false);

        v1212_additions.add(entryBuilder
                .startBooleanToggle(Component.translatable("backporting_stuff.configuration.category.v1212.additions.bpba"), Config.BREEZE_POINT_BLANK_ATTACK.get())
                .setDefaultValue(true)
                .setTooltip(Component.translatable("backporting_stuff.configuration.category.v1212.additions.bpba.tooltip"))
                .setSaveConsumer(Config.BREEZE_POINT_BLANK_ATTACK::set)
                .build());

        v1212_additions.add(entryBuilder
                .startBooleanToggle(Component.translatable("backporting_stuff.configuration.category.v1212.additions.ssv"), Config.SALMON_SIZE_VARIANTS.get())
                .setDefaultValue(true)
                .setTooltip(Component.translatable("backporting_stuff.configuration.category.v1212.additions.ssv.tooltip"))
                .setSaveConsumer(Config.SALMON_SIZE_VARIANTS::set)
                .build());

        v1212_additions.add(entryBuilder
                .startBooleanToggle(Component.translatable("backporting_stuff.configuration.category.v1212.additions.ab"), Config.AQUATIC_BABIES.get())
                .setDefaultValue(true)
                .setTooltip(Component.translatable("backporting_stuff.configuration.category.v1212.additions.ab.tooltip"))
                .setSaveConsumer(Config.AQUATIC_BABIES::set)
                .build());

        v1212_additions.add(entryBuilder
                .startBooleanToggle(Component.translatable("backporting_stuff.configuration.category.v1212.additions.hcbo"), Config.HIGH_CONTRAST_BLOCK_OUTLINES.get())
                .setDefaultValue(false)
                .setTooltip(Component.translatable("backporting_stuff.configuration.category.v1212.additions.hcbo.tooltip"))
                .setSaveConsumer(Config.HIGH_CONTRAST_BLOCK_OUTLINES::set)
                .build());

        v1212.add(v1212_bugFixes.build());
        v1212.add(v1212_changes.build());
        v1212.add(v1212_additions.build());
        general.addEntry(v1212.build());

        // Next category

        builder.setSavingRunnable(() -> {
            Config.SPEC.save();
            Config.syncFromSpec();
        });
        return builder.build();
    }
}
