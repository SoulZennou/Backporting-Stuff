package net.soul.backporting_stuff.mixin.twentyone_two.changes;

import net.minecraft.network.Connection;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.server.network.ServerCommonPacketListenerImpl;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.soul.backporting_stuff.world.BSGameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerGamePacketListenerImpl.class)
public abstract class ServerGamePacketListenerMixin extends ServerCommonPacketListenerImpl {
    @Shadow public ServerPlayer player;

    @Unique private int bs$creativeDropCooldown = 0;

    public ServerGamePacketListenerMixin(MinecraftServer server, Connection connection, CommonListenerCookie cookie) {
        super(server, connection, cookie);
    }

    @Redirect(method = "handleMovePlayer", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/network/ServerGamePacketListenerImpl;isSingleplayerOwner()Z"))
    private boolean bypassSpeedCheck(ServerGamePacketListenerImpl instance) {
        if (BSGameRules.DISABLE_PLAYER_MOVEMENT_CHECK != null && player.serverLevel().getGameRules().getBoolean(BSGameRules.DISABLE_PLAYER_MOVEMENT_CHECK))
            return true;
        return this.isSingleplayerOwner();
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void tickDropCooldown(CallbackInfo ci) {
        if (this.bs$creativeDropCooldown > 0) this.bs$creativeDropCooldown--;
    }

    @Inject(method = "handlePlayerAction", at = @At("HEAD"), cancellable = true)
    private void throttleCreativeDrop(ServerboundPlayerActionPacket packet, CallbackInfo ci) {
        ServerboundPlayerActionPacket.Action action = packet.getAction();
        if ((action == ServerboundPlayerActionPacket.Action.DROP_ITEM || action == ServerboundPlayerActionPacket.Action.DROP_ALL_ITEMS)
                && this.player.isCreative()) {
            if (this.bs$creativeDropCooldown > 0) {
                ci.cancel();
                return;
            }
            this.bs$creativeDropCooldown = 2; // Throttle rapid drop spam
        }
    }
}
