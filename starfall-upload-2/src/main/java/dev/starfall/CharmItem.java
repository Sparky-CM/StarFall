package dev.starfall;

import dev.starfall.entity.ModEntities;
import dev.starfall.entity.SpiritEntity;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** Right-click to call a spirit companion; right-click again to dismiss it. */
public class CharmItem extends Item {
    private final int variant;

    public CharmItem(int variant, Item.Properties properties) {
        super(properties);
        this.variant = variant;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide()) {
            var mine = level.getEntitiesOfClass(SpiritEntity.class, player.getBoundingBox().inflate(64),
                    s -> s.isOwnedBy(player) && s.getVariant() == variant);
            if (!mine.isEmpty()) {
                mine.forEach(SpiritEntity::discard);
            } else {
                EntityType<? extends SpiritEntity> type = variant == 0 ? ModEntities.SPIRIT : ModEntities.FLYING_SPIRIT;
                SpiritEntity spirit = type.create(level, EntitySpawnReason.MOB_SUMMONED);
                if (spirit != null) {
                    spirit.snapTo(player.getX() + 1, player.getY(), player.getZ(), player.getYRot(), 0);
                    spirit.setVariant(variant);
                    spirit.tame(player);
                    level.addFreshEntity(spirit);
                }
            }
            player.getCooldowns().addCooldown(stack, 40);
        }
        return InteractionResult.SUCCESS;
    }
}
