package dev.starfall;

import dev.starfall.entity.ModEntities;
import dev.starfall.entity.SpiritEntity;
import dev.starfall.wish.WishData;
import dev.starfall.wish.WishLogic;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class StarfallMod implements ModInitializer {
    public static final String MOD_ID = "starfall";
    private static final Random RANDOM = new Random();

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        ModEntities.register();
        ModItems.register();
        ChestRewards.register();

        PayloadTypeRegistry.serverboundPlay().register(Net.Wish.TYPE, Net.Wish.CODEC);
        PayloadTypeRegistry.clientboundPlay().register(Net.State.TYPE, Net.State.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(Net.Wish.TYPE,
                (payload, context) -> wish(context.player(), payload.count()));

        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            ServerPlayer player = handler.getPlayer();
            WishData.Entry e = WishData.of(server).get(player.getUUID());
            long today = LocalDate.now().toEpochDay();
            if (e.lastGiftDay != today) {
                int amount = e.lastGiftDay < 0 ? 20 : 3;
                e.lastGiftDay = today;
                give(player, new ItemStack(ModItems.WISH_STAR, amount));
                player.sendSystemMessage(Component.literal(
                        "Starfall gift: " + amount + " Wish Stars! Press G to make a wish."));
            }
        });
    }

    private static int countStars(ServerPlayer player, int remove) {
        return player.getInventory().clearOrCountMatchingItems(
                s -> s.is(ModItems.WISH_STAR), remove, player.inventoryMenu.getCraftSlots());
    }

    private static void wish(ServerPlayer player, int count) {
        if (count != 0 && count != 1 && count != 10) return;
        WishData.Entry e = WishData.of(player.level().getServer()).get(player.getUUID());
        List<Integer> results = new ArrayList<>();
        if (count > 0 && countStars(player, 0) >= count) {
            countStars(player, count);
            for (int i = 0; i < count; i++) {
                WishLogic.Reward reward = WishLogic.pull(e.pity, RANDOM);
                grant(player, reward);
                e.remember(reward.ordinal());
                results.add(reward.ordinal());
            }
            player.inventoryMenu.broadcastChanges();
        }
        List<Integer> history = new ArrayList<>();
        for (int h : e.history) history.add(h);
        ServerPlayNetworking.send(player,
                new Net.State(countStars(player, 0), e.pity.since5, e.pity.guaranteed, results, history));
    }

    private static void grant(ServerPlayer player, WishLogic.Reward reward) {
        ItemStack stack = switch (reward) {
            case DAWN_FOX -> new ItemStack(ModItems.DAWN_CHARM);
            case VESPER_OWL -> new ItemStack(ModItems.VESPER_CHARM);
            case EMBER_SPRITE -> new ItemStack(ModItems.EMBER_CHARM);
            case COMET_BLADE -> new ItemStack(ModItems.COMET_BLADE);
            case TIDE_EDGE -> new ItemStack(ModItems.TIDE_EDGE);
            case GALE_FANG -> new ItemStack(ModItems.GALE_FANG);
            case HONEY_TART -> new ItemStack(ModItems.HONEY_TART, 3);
            case IRON_CACHE -> new ItemStack(Items.IRON_INGOT, 4);
            case XP_PHIAL -> new ItemStack(Items.EXPERIENCE_BOTTLE, 3);
        };
        give(player, stack);
    }

    private static void give(ServerPlayer player, ItemStack stack) {
        if (!player.getInventory().add(stack)) player.drop(stack, false);
    }
}
