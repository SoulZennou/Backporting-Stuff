package net.soul.backporting_stuff;

import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.TerrainParticle;
import net.minecraft.world.item.*;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.soul.backporting_stuff.client.ClothConfigScreen;
import net.soul.backporting_stuff.client.Config;
import net.soul.backporting_stuff.cmd.RotateCommand;
import net.soul.backporting_stuff.registry.BSItems;
import net.soul.backporting_stuff.registry.BSParticles;
import net.soul.backporting_stuff.registry.BSSounds;
import net.soul.backporting_stuff.registry.particle.TrailParticle;
import net.soul.backporting_stuff.world.BSGameRules;
import org.slf4j.Logger;

@Mod(BackportingStuff.MOD_ID)
public class BackportingStuff {
    public static final String MOD_ID = "backporting_stuff";
    private static final Logger LOGGER = LogUtils.getLogger();

    public BackportingStuff(IEventBus bus, ModContainer mContainer) {
        bus.addListener(this::commonSetup);
        bus.addListener(this::addCreativeItems);

        BSItems.register(bus);
        BSParticles.register(bus);
        BSSounds.register(bus);

        NeoForge.EVENT_BUS.register(this);
        NeoForge.EVENT_BUS.addListener((RegisterCommandsEvent e) -> RotateCommand.register(e.getDispatcher()));

        mContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);

        if (FMLEnvironment.dist == Dist.CLIENT) {
            if (ModList.get().isLoaded("cloth_config")) {
                mContainer.registerExtensionPoint(IConfigScreenFactory.class, (container, parent) -> ClothConfigScreen.create(parent));
            } else mContainer.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        }
    }

    private static final DyeColor[] bundleColorOrder = {
            DyeColor.WHITE, DyeColor.LIGHT_GRAY, DyeColor.GRAY, DyeColor.BLACK,
            DyeColor.BROWN, DyeColor.RED, DyeColor.ORANGE, DyeColor.YELLOW,
            DyeColor.LIME, DyeColor.GREEN, DyeColor.CYAN, DyeColor.LIGHT_BLUE,
            DyeColor.BLUE, DyeColor.PURPLE, DyeColor.MAGENTA, DyeColor.PINK
    };

    private void addCreativeItems(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            ItemStack previous = Items.BUNDLE.getDefaultInstance();
            for (DyeColor color : bundleColorOrder) {
                DeferredItem<Item> bundle = BSItems.DYED_BUNDLES.get(color);
                if (bundle != null) {
                    ItemStack next = bundle.get().getDefaultInstance();
                    event.insertAfter(previous, next, CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
                    previous = next;
                }
            }
        } else if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(BSItems.FIELD_MASONED_BANNER_PATTERN.get());
            event.accept(BSItems.BORDURE_INDENTED_BANNER_PATTERN.get());
        }
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(BSGameRules::register);
        LOGGER.info("Backporting Stuff's common setup (Ender Pearl Chunk Loading: {}) completed", Config.enderPearlChunkLoading);
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting");
    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @EventBusSubscriber(modid = MOD_ID, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            LOGGER.info("HELLO FROM CLIENT SETUP");
            LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
        }

        @SubscribeEvent
        public static void registerParticles(RegisterParticleProvidersEvent event) {
            event.registerSpecial(BSParticles.BLOCK_CRUMBLE.get(), new TerrainParticle.Provider());
            event.registerSpriteSet(BSParticles.TRAIL.get(), TrailParticle.Provider::new);
        }
    }
}
