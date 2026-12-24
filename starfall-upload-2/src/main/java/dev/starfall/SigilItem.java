package dev.starfall;

import dev.starfall.entity.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;

/** Use on a block to summon the boss. */
public class SigilItem extends Item {
    public SigilItem(Item.Properties properties) { super(properties); }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        if (context.getLevel() instanceof ServerLevel level) {
            BlockPos pos = context.getClickedPos().relative(context.getClickedFace());
            if (ModEntities.SENTINEL.spawn(level, pos, EntitySpawnReason.EVENT) != null) {
                context.getItemInHand().shrink(1);
            }
        }
        return InteractionResult.SUCCESS;
    }
}
