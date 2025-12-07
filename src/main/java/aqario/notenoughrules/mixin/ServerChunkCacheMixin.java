package aqario.notenoughrules.mixin;

import aqario.notenoughrules.NotEnoughRules;
import net.minecraft.server.level.ServerChunkCache;
import net.minecraft.world.level.Level;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ServerChunkCache.class)
public abstract class ServerChunkCacheMixin {
    @Shadow
    public abstract Level getLevel();

    @Redirect(
        method = "tickChunks",
        at = @At(
            value = "FIELD",
            target = "Lnet/minecraft/server/level/ServerChunkCache;spawnEnemies:Z",
            opcode = Opcodes.GETFIELD,
            ordinal = 0
        )
    )
    private boolean notenoughrules$replaceWithGamerule1(ServerChunkCache instance) {
        return this.getLevel().getGameRules().getBoolean(NotEnoughRules.SPAWN_MONSTERS);
    }

    @Redirect(
        method = "tickChunks",
        at = @At(
            value = "FIELD",
            target = "Lnet/minecraft/server/level/ServerChunkCache;spawnEnemies:Z",
            opcode = Opcodes.GETFIELD,
            ordinal = 1
        )
    )
    private boolean notenoughrules$replaceWithGamerule2(ServerChunkCache instance) {
        return this.getLevel().getGameRules().getBoolean(NotEnoughRules.SPAWN_MONSTERS);
    }
}
