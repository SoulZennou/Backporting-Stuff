package net.soul.backporting_stuff.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.soul.backporting_stuff.registry.BSSounds;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class GuiOxygenMixin {
    @Shadow @Final private Minecraft minecraft;
    @Shadow @Final private RandomSource random;
    @Shadow private int rightHeight;

    @Unique private static final ResourceLocation AIR_SPRITE = ResourceLocation.withDefaultNamespace("hud/air");
    @Unique private static final ResourceLocation AIR_BURSTING_SPRITE = ResourceLocation.withDefaultNamespace("hud/air_bursting");
    @Unique private static final ResourceLocation AIR_EMPTY_SPRITE = ResourceLocation.fromNamespaceAndPath("backporting_stuff", "hud/air_empty");
    @Unique private int bs$lastAirBubbles = 10;

    @Inject(method = "renderAirLevel", at = @At("HEAD"), cancellable = true)
    private void renderAirLevel(GuiGraphics guiGraphics, CallbackInfo ci) {
        Player player = this.minecraft.getCameraEntity() instanceof Player p ? p : null;
        if (player == null) return;

        int maxAir = player.getMaxAirSupply();
        int air = Math.clamp(player.getAirSupply(), 0, maxAir);
        boolean submerged = player.isEyeInFluid(FluidTags.WATER);

        if (!submerged && air >= maxAir) {
            this.bs$lastAirBubbles = 10;
            return;
        }

        int fullBubbles = Mth.ceil((double) (air - 2) * 10.0 / (double) maxAir);
        int poppingBubbles = Mth.ceil((double) air * 10.0 / (double) maxAir) - fullBubbles;

        // Play popping sound when bubble count decreases, pitch rises as oxygen drops
        if (fullBubbles < this.bs$lastAirBubbles && this.minecraft.level != null) {
            float pitch = 0.5F + (1.0F - (Math.max(0, fullBubbles) / 10.0F)) * 0.5F;
            this.minecraft.level.playLocalSound(
                    player.getX(), player.getY(), player.getZ(),
                    BSSounds.HUD_BUBBLE_POP.get(), SoundSource.PLAYERS,
                    0.5F, pitch, false
            );
        }
        this.bs$lastAirBubbles = fullBubbles;

        int xRight = guiGraphics.guiWidth() / 2 + 91;
        int yBase = guiGraphics.guiHeight() - this.rightHeight;
        boolean drowningWobble = air <= 0 && submerged;

        for (int i = 0; i < 10; i++) {
            int x = xRight - i * 8 - 9;
            int y = yBase + (drowningWobble ? this.random.nextInt(2) - 1 : 0);

            if (i < fullBubbles) {
                guiGraphics.blitSprite(AIR_SPRITE, x, y, 9, 9);
            } else if (i < fullBubbles + poppingBubbles) {
                guiGraphics.blitSprite(AIR_BURSTING_SPRITE, x, y, 9, 9);
            } else
                guiGraphics.blitSprite(AIR_EMPTY_SPRITE, x, y, 9, 9);
        }

        this.rightHeight += 10;
        ci.cancel();
    }
}
