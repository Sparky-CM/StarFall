package dev.starfall.entity;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

/** Ranged attacks: Moonfeather Volley (owl) and Flare Burst (sprite). */
public class CastGoal extends Goal {
    private static final int WINDUP = 14;
    private final SpiritEntity spirit;
    private int windup;
    private long readyAt;

    public CastGoal(SpiritEntity spirit) {
        this.spirit = spirit;
        setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        LivingEntity target = spirit.getTarget();
        return target != null && target.isAlive();
    }

    @Override public boolean requiresUpdateEveryTick() { return true; }

    @Override
    public void tick() {
        LivingEntity target = spirit.getTarget();
        if (target == null) return;
        spirit.getLookControl().setLookAt(target, 30, 30);
        boolean seen = spirit.hasLineOfSight(target);
        if (!seen || spirit.distanceToSqr(target) > 81) {
            spirit.getNavigation().moveTo(target.getX(), target.getY() + 2, target.getZ(), 1.1);
        } else {
            spirit.getNavigation().stop();
        }
        if (windup == 0) {
            if (seen && spirit.distanceToSqr(target) <= 100 && spirit.level().getGameTime() >= readyAt) {
                windup = WINDUP;
                spirit.setAttacking(true);
            }
        } else if (--windup == 0) {
            if (seen) fire(target);
            spirit.setAttacking(false);
            readyAt = spirit.level().getGameTime() + 50;
        }
    }

    private void fire(LivingEntity target) {
        ServerLevel level = (ServerLevel) spirit.level();
        if (spirit.getVariant() == 1) { // owl: three feathers in a fan, then slow
            for (int i = -1; i <= 1; i++) trail(level, target, ParticleTypes.END_ROD, i * 0.9);
            target.hurtServer(level, spirit.damageSources().mobAttack(spirit), 7);
            target.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 60, 1));
            spirit.playSound(SoundEvents.PHANTOM_FLAP, 1.0f, 1.6f);
        } else { // sprite: a fire bolt that splashes and ignites
            trail(level, target, ParticleTypes.FLAME, 0);
            level.sendParticles(ParticleTypes.LAVA, target.getX(), target.getY() + 0.5, target.getZ(), 12, 0.5, 0.3, 0.5, 0);
            for (Monster m : level.getEntitiesOfClass(Monster.class, target.getBoundingBox().inflate(2.5))) {
                m.hurtServer(level, spirit.damageSources().mobAttack(spirit), 5);
                m.igniteForSeconds(4);
            }
            spirit.playSound(SoundEvents.BLAZE_SHOOT, 0.8f, 1.4f);
        }
    }

    /** A curved line of particles from the companion to its target. */
    private void trail(ServerLevel level, LivingEntity target, ParticleOptions particle, double bend) {
        Vec3 from = spirit.position().add(0, 0.6, 0);
        Vec3 to = target.position().add(0, target.getBbHeight() * 0.6, 0);
        Vec3 step = to.subtract(from);
        Vec3 side = new Vec3(-step.z, 0, step.x).normalize();
        for (int i = 0; i <= 20; i++) {
            double t = i / 20.0;
            Vec3 p = from.add(step.scale(t)).add(side.scale(Math.sin(t * Math.PI) * bend));
            level.sendParticles(particle, p.x, p.y, p.z, 1, 0.02, 0.02, 0.02, 0);
        }
    }

    @Override
    public void stop() {
        windup = 0;
        spirit.setAttacking(false);
    }
}
