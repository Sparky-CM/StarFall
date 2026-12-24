package dev.starfall.entity;

import dev.starfall.ModItems;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** Boss: slams everyone nearby every few seconds, faster below half health. */
public class SentinelEntity extends FoeEntity {
    private final ServerBossEvent bar = new ServerBossEvent(
            Mth.createInsecureUUID(), getDisplayName(), BossEvent.BossBarColor.PURPLE, BossEvent.BossBarOverlay.NOTCHED_10);
    private int slamTimer = 120;

    public SentinelEntity(EntityType<? extends SentinelEntity> type, Level level) {
        super(type, level);
        setPersistenceRequired();
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        bar.setProgress(getHealth() / getMaxHealth());
        if (--slamTimer > 0 || getTarget() == null) return;
        slamTimer = getHealth() < getMaxHealth() / 2 ? 70 : 120;
        level.sendParticles(ParticleTypes.EXPLOSION, getX(), getY() + 0.5, getZ(), 20, 3, 0.2, 3, 0);
        for (Player p : level.getEntitiesOfClass(Player.class, getBoundingBox().inflate(6))) {
            p.hurtServer(level, damageSources().mobAttack(this), 8);
            p.push(0, 0.6, 0);
            p.hurtMarked = true;
        }
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        bar.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        bar.removePlayer(player);
    }

    @Override
    protected void dropCustomDeathLoot(ServerLevel level, DamageSource source, boolean recentlyHit) {
        spawnAtLocation(level, new ItemStack(ModItems.WISH_STAR, 20));
    }
}
