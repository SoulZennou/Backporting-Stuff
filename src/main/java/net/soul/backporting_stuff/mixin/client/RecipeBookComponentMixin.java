package net.soul.backporting_stuff.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.client.gui.screens.recipebook.RecipeBookPage;
import net.minecraft.world.inventory.RecipeBookMenu;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RecipeBookComponent.class)
public abstract class RecipeBookComponentMixin {
    @Shadow @Final private RecipeBookPage recipeBookPage;
    @Shadow protected Minecraft minecraft;
    @Shadow protected RecipeBookMenu<?, ?> menu;

    @Shadow public abstract boolean isVisible();

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void onKeyPressed(int keyCode, int scanCode, int modifiers, CallbackInfoReturnable<Boolean> cir) {
        if (!this.isVisible() || this.minecraft == null || this.minecraft.player == null) return;

        if (keyCode == GLFW.GLFW_KEY_SPACE) {
            RecipeHolder<?> lastRecipe = this.recipeBookPage.getLastClickedRecipe();
            if (lastRecipe != null && this.minecraft.gameMode != null) {
                this.minecraft.gameMode.handlePlaceRecipe(
                        this.menu.containerId,
                        lastRecipe,
                        Screen.hasShiftDown()
                );
                cir.setReturnValue(true);
            }
        }
    }
}
