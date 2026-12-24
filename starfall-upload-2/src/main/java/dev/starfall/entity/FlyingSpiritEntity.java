package dev.starfall.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/** Owl and sprite: fly, hover a little above the ground and attack from range. */
public class FlyingSpiritEntity extends SpiritEntity {
    public FlyingSpiritEntity(EntityType<? extends FlyingSpiritEntity> type, Level level) {
        super(type, level);
        moveControl = new FlyingMoveControl(this, 20, true);
        setNoGravity(true);
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        FlyingPathNavigation navigation = new FlyingPathNavigation(this, level);
        navigation.setCanFloat(true);
        return navigation;
    }

    @Override
    protected void addAttackGoals() {
        goalSelector.addGoal(2, new CastGoal(this));
    }

    @Override
    protected void customServerAiStep(ServerLevel level) {
        super.customServerAiStep(level);
        if (!getNavigation().isDone()) return;
        // Drift so that we hover about one block above whatever is below.
        double y = getDeltaMovement().y * 0.8;
        BlockPos pos = blockPosition();
        if (!level().getBlockState(pos.below()).isAir()) y += 0.02;
        else if (level().getBlockState(pos.below(2)).isAir()) y -= 0.02;
        Vec3 v = getDeltaMovement();
        setDeltaMovement(v.x, y, v.z);
    }

    @Override
    public boolean causeFallDamage(double distance, float multiplier, DamageSource source) { return false; }

    @Override
    protected void checkFallDamage(double y, boolean onGround, BlockState state, BlockPos pos) { }
}
