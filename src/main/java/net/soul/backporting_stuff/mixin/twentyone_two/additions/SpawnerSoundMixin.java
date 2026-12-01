package net.soul.backporting_stuff.mixin.twentyone_two.additions;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.util.DeferredSoundType;
import net.soul.backporting_stuff.registry.BSSounds;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockBehaviour.class)
public class SpawnerSoundMixin {
    @Unique
    private static final SoundType SPAWNER_SOUND = new DeferredSoundType(1.0F, 1.0F, BSSounds.SPAWNER_BREAK, BSSounds.SPAWNER_STEP,
            BSSounds.SPAWNER_PLACE, BSSounds.SPAWNER_HIT, BSSounds.SPAWNER_FALL);

    @Inject(method = "getSoundType", at = @At("HEAD"), cancellable = true)
    private void useSpawnerSounds(BlockState state, CallbackInfoReturnable<SoundType> cir) {
        if ((Object) this == Blocks.SPAWNER) cir.setReturnValue(SPAWNER_SOUND);
    }
}
