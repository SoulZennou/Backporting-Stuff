package net.soul.backporting_stuff.mixin.twentyone_two.additions;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientBundleTooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BundleContents;
import org.apache.commons.lang3.math.Fraction;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(ClientBundleTooltip.class)
public abstract class ClientBundleTooltipMixin {
    @Shadow @Final private BundleContents contents;

    @Inject(method = "getHeight", at = @At("HEAD"), cancellable = true)
    private void bundleHeight1212(CallbackInfoReturnable<Integer> cir) {
        if (this.contents.isEmpty()) {
            Font font = Minecraft.getInstance().font;
            List<FormattedCharSequence> lines = font.split(Component.translatable("item.minecraft.bundle.empty.description"), 96);
            cir.setReturnValue(lines.size() * 9 + 21);
        } else {
            int visibleItems = Math.min(this.contents.size(), 12);
            int rows = Mth.positiveCeilDiv(visibleItems, 4);
            cir.setReturnValue(rows * 24 + 21);
        }
    }

    @Inject(method = "getWidth", at = @At("HEAD"), cancellable = true)
    private void bundleWidth1212(Font font, CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(96);
    }

    @Inject(method = "renderImage", at = @At("HEAD"), cancellable = true)
    private void renderBundle1212(Font font, int x, int y, GuiGraphics graphics, CallbackInfo ci) {
        int curY = y;
        if (this.contents.isEmpty()) {
            List<FormattedCharSequence> lines = font.split(Component.translatable("item.minecraft.bundle.empty.description"), 96);
            for (FormattedCharSequence line : lines) {
                graphics.drawString(font, line, x, curY, 0xAAAAAA);
                curY += 9;
            }
            curY += 4;
            bs$drawProgressBar(font, graphics, x, curY, 0.0F, Component.translatable("item.minecraft.bundle.empty"));
        } else {
            int visibleItems = Math.min(this.contents.size(), 12);
            int rows = Mth.positiveCeilDiv(visibleItems, 4);
            for (int row = 0; row < rows; row++) {
                int colsInRow = Math.min(4, visibleItems - row * 4);
                int startX = x + (96 - colsInRow * 24) / 2 + 4;
                for (int col = 0; col < colsInRow; col++) {
                    int idx = row * 4 + col;
                    ItemStack stack = this.contents.getItemUnsafe(idx);
                    int itemX = startX + col * 24;
                    int itemY = curY + row * 24 + 2;
                    graphics.renderItem(stack, itemX, itemY);
                    graphics.renderItemDecorations(font, stack, itemX, itemY);
                }
            }
            curY += rows * 24 + 4;
            Fraction weight = this.contents.weight();
            float fillRatio = Mth.clamp(weight.floatValue(), 0.0F, 1.0F);
            Component label = weight.compareTo(Fraction.ONE) >= 0 ? Component.translatable("item.minecraft.bundle.full") : null;
            bs$drawProgressBar(font, graphics, x, curY, fillRatio, label);
        }
        ci.cancel();
    }

    @Unique
    private static void bs$drawProgressBar(Font font, GuiGraphics graphics, int x, int y, float fillRatio, Component label) {
        int barWidth = 96;
        int barHeight = 13;
        // 1px border
        graphics.fill(x, y, x + barWidth, y + 1, 0xFF555555);
        graphics.fill(x, y + barHeight - 1, x + barWidth, y + barHeight, 0xFF555555);
        graphics.fill(x, y, x + 1, y + barHeight, 0xFF555555);
        graphics.fill(x + barWidth - 1, y, x + barWidth, y + barHeight, 0xFF555555);

        // Inner fill bar
        int fillPixels = Math.round((barWidth - 2) * fillRatio);
        if (fillPixels > 0) {
            int color = fillRatio >= 1.0F ? 0xFFFF5555 : 0xFF5555FF;
            graphics.fill(x + 1, y + 1, x + 1 + fillPixels, y + barHeight - 1, color);
        }
        if (label != null) graphics.drawCenteredString(font, label, x + barWidth / 2, y + 3, 0xFFFFFF);
    }
}
