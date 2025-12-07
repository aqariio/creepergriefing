package aqario.notenoughrules.mixin;

import aqario.notenoughrules.NotEnoughRules;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Level.class)
public abstract class ServerLevelMixin {
    @Shadow
    public abstract GameRules getGameRules();

    @ModifyVariable(
        method = "explode(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/damagesource/DamageSource;Lnet/minecraft/world/level/ExplosionDamageCalculator;DDDFZLnet/minecraft/world/level/Level$ExplosionInteraction;ZLnet/minecraft/core/particles/ParticleOptions;Lnet/minecraft/core/particles/ParticleOptions;Lnet/minecraft/core/Holder;)Lnet/minecraft/world/level/Explosion;",
        at = @At("STORE"),
        ordinal = 0
    )
    private Explosion.BlockInteraction notenoughrules$shouldExplosionGrief(Explosion.BlockInteraction interaction, Entity entity) {
        if (entity instanceof Creeper) {
            if (!this.getGameRules().getBoolean(NotEnoughRules.DO_CREEPER_GRIEFING)) {
                return Explosion.BlockInteraction.KEEP;
            }
        }
        return interaction;
    }
}
