package dev.starfall;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.RandomizableContainer;
import net.minecraft.world.entity.vehicle.ContainerEntity;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BooleanSupplier;

/**
 * Wish Stars for opening naturally generated containers. Those still carry a loot table until
 * first opened, so a container only pays out once and player-placed chests never do.
 */
public final class ChestRewards {
    public static final int STARS_PER_CHEST = 2;

    private record Pending(ServerPlayer player, BooleanSupplier opened) { }
    private static final List<Pending> PENDING = new ArrayList<>();

    public static void register() {
        UseBlockCallback.EVENT.register((player, level, hand, hit) -> {
            if (player instanceof ServerPlayer server && !player.isSpectator()
                    && level.getBlockEntity(hit.getBlockPos()) instanceof RandomizableContainer box
                    && box.getLootTable() != null) {
                PENDING.add(new Pending(server, () -> box.getLootTable() == null));
            }
            return InteractionResult.PASS;
        });
        UseEntityCallback.EVENT.register((player, level, hand, entity, hit) -> {
            if (player instanceof ServerPlayer server && !player.isSpectator()
                    && entity instanceof ContainerEntity box && box.getContainerLootTable() != null) {
                PENDING.add(new Pending(server, () -> box.getContainerLootTable() == null));
            }
            return InteractionResult.PASS;
        });
        // Check at the end of the tick that it really opened (it may be blocked or locked).
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            Set<ServerPlayer> paid = new HashSet<>();
            for (Pending p : PENDING) {
                if (!p.opened().getAsBoolean() || !paid.add(p.player())) continue;
                ItemStack stars = new ItemStack(ModItems.WISH_STAR, STARS_PER_CHEST);
                if (!p.player().getInventory().add(stars)) p.player().drop(stars, false);
                p.player().sendOverlayMessage(Component.literal("+" + STARS_PER_CHEST + " Wish Stars"));
            }
            PENDING.clear();
        });
    }
}
