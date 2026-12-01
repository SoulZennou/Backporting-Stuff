package net.soul.backporting_stuff.registry;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.BannerPatternItem;
import net.minecraft.world.item.BundleItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.BundleContents;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.Map;

public class BSItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems("minecraft");

    public static final Map<DyeColor, DeferredItem<Item>> DYED_BUNDLES = new EnumMap<>(DyeColor.class);

    static {
        for (DyeColor color : DyeColor.values()) {
            DYED_BUNDLES.put(color, ITEMS.register(color.getName() + "_bundle",
                    () -> new BundleItem(new Item.Properties()
                            .stacksTo(1)
                            .component(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY))));
        }
    }

    // Banner pattern tags for the 2 patterns added in 1.21.2
    public static final TagKey<BannerPattern> PATTERN_ITEM_FIELD_MASONED =
            TagKey.create(Registries.BANNER_PATTERN, ResourceLocation.withDefaultNamespace("pattern_item/field_masoned"));
    public static final TagKey<BannerPattern> PATTERN_ITEM_BORDURE_INDENTED =
            TagKey.create(Registries.BANNER_PATTERN, ResourceLocation.withDefaultNamespace("pattern_item/bordure_indented"));

    public static final DeferredItem<Item> FIELD_MASONED_BANNER_PATTERN = ITEMS.register("field_masoned_banner_pattern",
                    () -> new BannerPatternItem(PATTERN_ITEM_FIELD_MASONED, new Item.Properties().stacksTo(1)));

    public static final DeferredItem<Item> BORDURE_INDENTED_BANNER_PATTERN = ITEMS.register("bordure_indented_banner_pattern",
            () -> new BannerPatternItem(PATTERN_ITEM_BORDURE_INDENTED, new Item.Properties().stacksTo(1)));

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
