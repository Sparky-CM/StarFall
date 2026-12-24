package dev.starfall.client;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.starfall.StarfallMod;
import dev.starfall.entity.SpiritEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Mob;

import java.util.List;

public final class Renderers {
    public static class Foe<T extends Mob> extends MobRenderer<T, Models.State, Models.Generic> {
        private final Identifier texture;

        public Foe(EntityRendererProvider.Context c, ModelLayerLocation layer, String name, float shadow) {
            super(c, new Models.Generic(c.bakeLayer(layer)), shadow);
            texture = StarfallMod.id("textures/entity/" + name + ".png");
        }

        @Override public Models.State createRenderState() { return new Models.State(); }
        @Override public Identifier getTextureLocation(Models.State state) { return texture; }
    }

    public static class Spirit extends MobRenderer<SpiritEntity, Models.State, Models.Generic> {
        private static final String[] NAMES = {"fox", "owl", "sprite"};
        private final List<Models.Generic> models;

        public Spirit(EntityRendererProvider.Context c) {
            super(c, new Models.Generic(c.bakeLayer(Models.FOX)), 0.35f);
            models = List.of(model,
                    new Models.Generic(c.bakeLayer(Models.OWL)),
                    new Models.Generic(c.bakeLayer(Models.SPRITE), RenderTypes::entityTranslucent));
        }

        @Override public Models.State createRenderState() { return new Models.State(); }

        @Override
        public void extractRenderState(SpiritEntity e, Models.State state, float partialTick) {
            super.extractRenderState(e, state, partialTick);
            state.variant = Math.floorMod(e.getVariant(), 3);
            state.attacking = e.isAttacking();
            state.onGround = e.onGround();
        }

        @Override
        public void submit(Models.State state, PoseStack pose, SubmitNodeCollector nodes, CameraRenderState camera) {
            model = models.get(state.variant);
            super.submit(state, pose, nodes, camera);
        }

        /** The flame sprite glows in the dark. */
        @Override
        protected int getBlockLightLevel(SpiritEntity e, BlockPos pos) {
            return e.getVariant() == 2 ? 15 : super.getBlockLightLevel(e, pos);
        }

        @Override
        public Identifier getTextureLocation(Models.State state) {
            return StarfallMod.id("textures/entity/" + NAMES[state.variant] + ".png");
        }
    }
}
