package net.soul.backporting_stuff.world;

import net.minecraft.world.level.GameRules;

public class BSGameRules {
    public static GameRules.Key<GameRules.BooleanValue> DISABLE_PLAYER_MOVEMENT_CHECK;

    public static void register() {
        DISABLE_PLAYER_MOVEMENT_CHECK = GameRules.register("disablePlayerMovementCheck", GameRules.Category.PLAYER, GameRules.BooleanValue.create(false));
    }
}
