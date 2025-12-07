package aqario.notenoughrules;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleFactory;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleRegistry;
import net.minecraft.world.level.GameRules;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NotEnoughRules implements ModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("notenoughrules");

    public static GameRules.Key<GameRules.BooleanValue> DO_CREEPER_GRIEFING;
    public static GameRules.Key<GameRules.BooleanValue> SPAWN_MONSTERS;

    @Override
    public void onInitialize() {
        LOGGER.info("Loading Not Enough Rules");

        DO_CREEPER_GRIEFING = GameRuleRegistry.register(
            "creeperGriefing",
            GameRules.Category.MOBS,
            GameRuleFactory.createBooleanRule(true)
        );
        SPAWN_MONSTERS = GameRuleRegistry.register(
            "spawnMonsters",
            GameRules.Category.SPAWNING,
            GameRuleFactory.createBooleanRule(true)
        );
    }
}
