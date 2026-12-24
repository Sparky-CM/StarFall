package dev.starfall.entity;

import net.minecraft.core.particles.ColorParticleOption;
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

/** Dawn Pounce: leap at the target and land in a burst of light. */
public class PounceGoal extends Goal {
    private final SpiritEntity fox;
    private int ticks;
    private long readyAt;
    private boolean landed;

    public PounceGoal(SpiritEntity fox) {
        this.fox = fox;
        setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        LivingEntity target = fox.getTarget();
        if (target == null || !target.isAlive() || !fox.onGround()) return false;
        double d = fox.distanceToSqr(target);
        return fox.level().getGameTime() >= readyAt && d > 6 && d < 64 && fox.hasLineOfSight(target);
    }

    @Override
    public boolean canContinueToUse() {
        return !landed && ticks < 25 && fox.getTarget() != null;
    }

    @Override public boolean requiresUpdateEveryTick() { return true; }

    @Override
    public void start() {
        ticks = 0;
        landed = false;
        LivingEntity target = fox.getTarget();
        Vec3 flat = new Vec3(target.getX() - fox.getX(), 0, target.getZ() - fox.getZ()).normalize();
        fox.getNavigation().stop();
        fox.setDeltaMovement(flat.x * 0.9, 0.45, flat.z * 0.9);
        fox.setAttacking(true);
        fox.playSound(SoundEvents.FOX_AGGRO, 1.0f, 1.3f);
    }

    @Override
    public void tick() {
        ticks++;
        LivingEntity target = fox.getTarget();
        if (target == null) return;
        ServerLevel level = (ServerLevel) fox.level();
        level.sendParticles(ParticleTypes.END_ROD, fox.getX(), fox.getY() + 0.4, fox.getZ(), 2, 0.1, 0.1, 0.1, 0.01);
        if (fox.distanceToSqr(target) < 4.5 || (ticks > 6 && fox.onGround())) {
            landed = true;
            level.sendParticles(ColorParticleOption.create(ParticleTypes.FLASH, 0xFFFFFFFF), fox.getX(), fox.getY() + 0.5, fox.getZ(), 1, 0, 0, 0, 0);
            level.sendParticles(ParticleTypes.END_ROD, fox.getX(), fox.getY() + 0.5, fox.getZ(), 40, 0.3, 0.2, 0.3, 0.15);
            for (Monster m : level.getEntitiesOfClass(Monster.class, fox.getBoundingBox().inflate(2.5))) {
                m.hurtServer(level, fox.damageSources().mobAttack(fox), 9);
                m.addEffect(new MobEffectInstance(MobEffects.GLOWING, 80, 0));
            }
        }
    }

    @Override
    public void stop() {
        fox.setAttacking(false);
        readyAt = fox.level().getGameTime() + 100;
    }
}
