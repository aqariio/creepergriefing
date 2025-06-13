package aqario.creepergriefing.mixin;

import aqario.creepergriefing.CreeperGriefing;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.GameRules;
import net.minecraft.world.explosion.Explosion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ServerWorld.class)
public abstract class ServerWorldMixin {
    @Shadow
    public abstract GameRules getGameRules();

    @ModifyVariable(method = "createExplosion", at = @At("STORE"), ordinal = 0)
    private Explosion.DestructionType creepergriefing$shouldExplosionGrief(Explosion.DestructionType destructionType, Entity entity) {
        if (entity instanceof CreeperEntity) {
            if (!this.getGameRules().get(CreeperGriefing.DO_CREEPER_GRIEFING).get()) {
                return Explosion.DestructionType.KEEP;
            }
        }
        return destructionType;
    }
}
