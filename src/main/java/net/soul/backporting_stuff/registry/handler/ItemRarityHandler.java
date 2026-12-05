package net.soul.backporting_stuff.registry.handler;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.soul.backporting_stuff.BackportingStuff;

import java.util.List;

@EventBusSubscriber(modid = BackportingStuff.MOD_ID)
public class ItemRarityHandler {
    @SubscribeEvent
    public static void onModifyDefaultComponents(ModifyDefaultComponentsEvent event) {
        // Common
        setRarity(event, Rarity.COMMON,
                Items.END_CRYSTAL, Items.GOLDEN_APPLE
        );

        // Uncommon
        setRarity(event, Rarity.UNCOMMON,
                Items.SNIFFER_EGG, Items.CHAINMAIL_HELMET, Items.CHAINMAIL_CHESTPLATE,
                Items.CHAINMAIL_LEGGINGS, Items.CHAINMAIL_BOOTS,
                Items.RECOVERY_COMPASS, Items.DISC_FRAGMENT_5,
                Items.NAUTILUS_SHELL, Items.ECHO_SHARD,
                Items.GOAT_HORN, Items.OMINOUS_BOTTLE,
                Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE,
                Items.CREEPER_BANNER_PATTERN, Items.PIGLIN_BANNER_PATTERN,
                // Armor Trims
                Items.SENTRY_ARMOR_TRIM_SMITHING_TEMPLATE, Items.DUNE_ARMOR_TRIM_SMITHING_TEMPLATE,
                Items.COAST_ARMOR_TRIM_SMITHING_TEMPLATE, Items.WILD_ARMOR_TRIM_SMITHING_TEMPLATE,
                Items.TIDE_ARMOR_TRIM_SMITHING_TEMPLATE, Items.SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE,
                Items.RIB_ARMOR_TRIM_SMITHING_TEMPLATE, Items.WAYFINDER_ARMOR_TRIM_SMITHING_TEMPLATE,
                Items.SHAPER_ARMOR_TRIM_SMITHING_TEMPLATE, Items.RAISER_ARMOR_TRIM_SMITHING_TEMPLATE,
                Items.HOST_ARMOR_TRIM_SMITHING_TEMPLATE, Items.FLOW_ARMOR_TRIM_SMITHING_TEMPLATE,
                Items.BOLT_ARMOR_TRIM_SMITHING_TEMPLATE,
                // Music Discs
                Items.MUSIC_DISC_13, Items.MUSIC_DISC_CAT, Items.MUSIC_DISC_BLOCKS,
                Items.MUSIC_DISC_CHIRP, Items.MUSIC_DISC_CREATOR_MUSIC_BOX, Items.MUSIC_DISC_FAR,
                Items.MUSIC_DISC_MALL, Items.MUSIC_DISC_MELLOHI, Items.MUSIC_DISC_STAL,
                Items.MUSIC_DISC_STRAD, Items.MUSIC_DISC_WARD, Items.MUSIC_DISC_11,
                Items.MUSIC_DISC_WAIT, Items.MUSIC_DISC_RELIC, Items.MUSIC_DISC_5,
                Items.MUSIC_DISC_PRECIPICE,
                // Pottery Sherds
                Items.ANGLER_POTTERY_SHERD, Items.ARCHER_POTTERY_SHERD, Items.ARMS_UP_POTTERY_SHERD,
                Items.BLADE_POTTERY_SHERD, Items.BREWER_POTTERY_SHERD, Items.BURN_POTTERY_SHERD,
                Items.DANGER_POTTERY_SHERD, Items.EXPLORER_POTTERY_SHERD, Items.FLOW_POTTERY_SHERD,
                Items.FRIEND_POTTERY_SHERD, Items.GUSTER_POTTERY_SHERD, Items.HEART_POTTERY_SHERD,
                Items.HEARTBREAK_POTTERY_SHERD, Items.HOWL_POTTERY_SHERD, Items.MINER_POTTERY_SHERD,
                Items.MOURNER_POTTERY_SHERD, Items.PLENTY_POTTERY_SHERD, Items.PRIZE_POTTERY_SHERD,
                Items.SCRAPE_POTTERY_SHERD, Items.SHEAF_POTTERY_SHERD, Items.SHELTER_POTTERY_SHERD,
                Items.SKULL_POTTERY_SHERD, Items.SNORT_POTTERY_SHERD
        );

        // Rare
        setRarity(event, Rarity.RARE,
                Items.ENCHANTED_GOLDEN_APPLE,
                Items.NETHERITE_HELMET, Items.NETHERITE_CHESTPLATE,
                Items.NETHERITE_LEGGINGS, Items.NETHERITE_BOOTS,
                Items.WARD_ARMOR_TRIM_SMITHING_TEMPLATE, Items.EYE_ARMOR_TRIM_SMITHING_TEMPLATE,
                Items.VEX_ARMOR_TRIM_SMITHING_TEMPLATE, Items.SPIRE_ARMOR_TRIM_SMITHING_TEMPLATE,
                Items.WITHER_SKELETON_SKULL,
                Items.SKULL_BANNER_PATTERN, Items.FLOW_BANNER_PATTERN, Items.GUSTER_BANNER_PATTERN,
                Items.TRIDENT, Items.NETHER_STAR,
                Items.MUSIC_DISC_PIGSTEP, Items.MUSIC_DISC_OTHERSIDE, Items.MUSIC_DISC_CREATOR
        );

        // Epic
        setRarity(event, Rarity.EPIC,
                Items.ELYTRA, Items.DRAGON_HEAD,
                Items.SILENCE_ARMOR_TRIM_SMITHING_TEMPLATE,
                Items.HEAVY_CORE, Items.MACE, Items.MOJANG_BANNER_PATTERN
        );
    }

    private static void setRarity(ModifyDefaultComponentsEvent event, Rarity rarity, Item... items) {
        for (Item item : List.of(items))
            event.modify(item, builder -> builder.set(DataComponents.RARITY, rarity));
    }
}
