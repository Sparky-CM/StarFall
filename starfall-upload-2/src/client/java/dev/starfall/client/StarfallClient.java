package dev.starfall.client;

import com.mojang.blaze3d.platform.InputConstants;
import dev.starfall.Net;
import dev.starfall.StarfallMod;
import dev.starfall.entity.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.TitleScreen;
import org.lwjgl.glfw.GLFW;

public class StarfallClient implements ClientModInitializer {
    /** Set when the player picks "Classic Menu". */
    public static boolean classicMenu = false;

    @Override
    public void onInitializeClient() {
        ModelLayerRegistry.registerModelLayer(Models.BLOB, Models::blob);
        ModelLayerRegistry.registerModelLayer(Models.WISP, Models::wisp);
        ModelLayerRegistry.registerModelLayer(Models.SENTINEL, Models::sentinel);
        ModelLayerRegistry.registerModelLayer(Models.FOX, CompanionModels::fox);
        ModelLayerRegistry.registerModelLayer(Models.OWL, CompanionModels::owl);
        ModelLayerRegistry.registerModelLayer(Models.SPRITE, CompanionModels::sprite);

        EntityRendererRegistry.register(ModEntities.MOSSBLOB,
                c -> new Renderers.Foe<>(c, Models.BLOB, "mossblob", 0.4f));
        EntityRendererRegistry.register(ModEntities.CINDERWISP,
                c -> new Renderers.Foe<>(c, Models.WISP, "cinderwisp", 0.3f));
        EntityRendererRegistry.register(ModEntities.SENTINEL,
                c -> new Renderers.Foe<>(c, Models.SENTINEL, "hollow_sentinel", 1.0f));
        EntityRendererRegistry.register(ModEntities.SPIRIT, Renderers.Spirit::new);
        EntityRendererRegistry.register(ModEntities.FLYING_SPIRIT, Renderers.Spirit::new);

        KeyMapping key = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.starfall.wish", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_G, KeyMapping.Category.register(StarfallMod.id("keys"))));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (key.consumeClick()) {
                if (client.player != null && client.gui.screen() == null) {
                    client.gui.setScreen(new WishScreen());
                    ClientPlayNetworking.send(new Net.Wish(0));
                }
            }
            if (!classicMenu && client.gui.screen() != null && client.gui.screen().getClass() == TitleScreen.class) {
                client.gui.setScreen(new StarTitleScreen());
            }
        });

        ClientPlayNetworking.registerGlobalReceiver(Net.State.TYPE, (state, context) -> {
            if (context.client().gui.screen() instanceof WishScreen screen) screen.accept(state);
        });
    }
}
