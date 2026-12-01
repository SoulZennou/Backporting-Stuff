package net.soul.backporting_stuff.mixin.twentyone_two.changes;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.TicketType;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.entity.projectile.ThrownEnderpearl;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.soul.backporting_stuff.client.Config;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Comparator;

@Mixin(ThrownEnderpearl.class)
public abstract class ThrownEnderpearlMixin extends ThrowableItemProjectile {
    @Unique private static final TicketType<ChunkPos> ENDER_PEARL_TICKET = TicketType.create("ender_pearl", Comparator.comparingLong(ChunkPos::toLong), 2);

    public ThrownEnderpearlMixin(EntityType<? extends ThrowableItemProjectile> type, Level level) {
        super(type, level);
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void loadPearlChunks(CallbackInfo ci) {
        if (!Config.enderPearlChunkLoading) return;
        if (this.level() instanceof ServerLevel serverLevel && this.isAlive()) {
            ChunkPos currentChunk = this.chunkPosition();
            serverLevel.getChunkSource().addRegionTicket(ENDER_PEARL_TICKET, currentChunk, 2, currentChunk);

            Vec3 nextPos = this.position().add(this.getDeltaMovement());
            ChunkPos nextChunk = new ChunkPos(BlockPos.containing(nextPos));
            if (!nextChunk.equals(currentChunk)) serverLevel.getChunkSource().addRegionTicket(ENDER_PEARL_TICKET, nextChunk, 2, nextChunk);
        }
    }
}
