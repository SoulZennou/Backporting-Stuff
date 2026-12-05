package net.soul.backporting_stuff.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.soul.backporting_stuff.client.Config;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelRenderer.class)
public abstract class LevelRendererOutlineMixin {
    @Shadow
    private static void renderShape(PoseStack poseStack, VertexConsumer consumer, VoxelShape shape,
                                    double x, double y, double z, float red, float green, float blue, float alpha) {}

    @Inject(method = "renderHitOutline", at = @At("HEAD"), cancellable = true)
    private void highContrastOutline(PoseStack poseStack, VertexConsumer consumer, Entity entity,
                                     double camX, double camY, double camZ, BlockPos pos,
                                     BlockState state, CallbackInfo ci) {
        if (!Config.highContrastBlockOutlines) return;

        VoxelShape shape = state.getShape(entity.level(), pos);
        double x = pos.getX() - camX;
        double y = pos.getY() - camY;
        double z = pos.getZ() - camZ;

        // High-contrast cyan outline matching 1.21.2 accessibility option
        renderShape(poseStack, consumer, shape, x, y, z, 0.34F, 1.0F, 0.88F, 1.0F);
        ci.cancel();
    }
}
