package net.soul.backporting_stuff.cmd;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.arguments.coordinates.Coordinates;
import net.minecraft.commands.arguments.coordinates.RotationArgument;
import net.minecraft.commands.arguments.coordinates.Vec3Argument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public class RotateCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("rotate")
                .requires(src -> src.hasPermission(2))
                .then(Commands.argument("target", EntityArgument.entity())
                        .then(Commands.argument("rotation", RotationArgument.rotation())
                                .executes(ctx ->
                                        rotate(ctx.getSource(), EntityArgument.getEntity(ctx, "target"),
                                                RotationArgument.getRotation(ctx, "rotation"))
                                )
                        )
                        .then(Commands.literal("facing")
                                .then(Commands.argument("facingLocation", Vec3Argument.vec3())
                                        .executes(ctx ->
                                                rotateFacingPos(ctx.getSource(), EntityArgument.getEntity(ctx, "target"),
                                                        Vec3Argument.getVec3(ctx, "facingLocation"))
                                        )
                                )
                                .then(Commands.literal("entity")
                                        .then(Commands.argument("facingEntity", EntityArgument.entity())
                                                .executes(ctx ->
                                                        rotateFacingEntity(ctx.getSource(), EntityArgument.getEntity(ctx, "target"),
                                                                EntityArgument.getEntity(ctx, "facingEntity"))
                                                )
                                        )
                                )
                        )
                )
        );
    }

    private static int rotate(CommandSourceStack src, Entity target, Coordinates rot) {
        Vec2 vec = rot.getRotation(src);
        applyRotation(target, vec.y, vec.x);
        src.sendSuccess(() -> Component.literal("Rotated " + target.getDisplayName().getString()), true);

        return 1;
    }
    private static int rotateFacingPos(CommandSourceStack src, Entity target, Vec3 pos) {
        Vec3 eye = target.getEyePosition();
        double dx = pos.x - eye.x;
        double dy = pos.y - eye.y;
        double dz = pos.z - eye.z;
        double dist = Math.sqrt(dx * dx + dz * dz);
        float pitch = Mth.wrapDegrees((float) (-(Mth.atan2(dy, dist) * (180.0 / Math.PI))));
        float yaw = Mth.wrapDegrees((float) (Mth.atan2(dz, dx) * (180.0 / Math.PI)) - 90.0F);

        applyRotation(target, yaw, pitch);
        src.sendSuccess(() -> Component.literal("Rotated " + target.getDisplayName().getString()), true);

        return 1;
    }
    private static int rotateFacingEntity(CommandSourceStack src, Entity target, Entity facing) {
        return rotateFacingPos(src, target, facing.getEyePosition());
    }
    private static void applyRotation(Entity target, float yaw, float pitch) {
        target.setYRot(yaw);
        target.setXRot(pitch);
        target.setYHeadRot(yaw);
        target.setYBodyRot(yaw);

        if (target instanceof ServerPlayer player)
            player.connection.teleport(player.getX(), player.getY(), player.getZ(), yaw, pitch);
    }
}
