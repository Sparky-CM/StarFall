package dev.starfall.client;

import dev.starfall.StarfallMod;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

import java.util.function.Function;

/** Monster models use 64x64 textures. Ground level is y = 24. */
public final class Models {
    public static final ModelLayerLocation BLOB = layer("mossblob");
    public static final ModelLayerLocation WISP = layer("cinderwisp");
    public static final ModelLayerLocation SENTINEL = layer("hollow_sentinel");
    public static final ModelLayerLocation FOX = layer("fox");
    public static final ModelLayerLocation OWL = layer("owl");
    public static final ModelLayerLocation SPRITE = layer("sprite");

    private static ModelLayerLocation layer(String name) {
        return new ModelLayerLocation(StarfallMod.id(name), "main");
    }

    public static LayerDefinition blob() {
        MeshDefinition m = new MeshDefinition();
        PartDefinition r = m.getRoot();
        PartDefinition bodyPart = r.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(0, 0).addBox(-7.0f, -10.0f, -6.0f, 14.0f, 9.0f, 12.0f), PartPose.offsetAndRotation(0.0f, 24.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition basePart = bodyPart.addOrReplaceChild("base",
                CubeListBuilder.create().texOffs(52, 0).addBox(-8.0f, -3.0f, -7.0f, 16.0f, 3.0f, 14.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition capPart = bodyPart.addOrReplaceChild("cap",
                CubeListBuilder.create().texOffs(0, 21).addBox(-6.0f, -12.0f, -5.0f, 12.0f, 2.0f, 10.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition crownPart = bodyPart.addOrReplaceChild("crown",
                CubeListBuilder.create().texOffs(72, 21).addBox(-4.0f, -13.0f, -3.0f, 8.0f, 1.0f, 6.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition rock0Part = bodyPart.addOrReplaceChild("rock0",
                CubeListBuilder.create().texOffs(44, 21).addBox(0.0f, 0.0f, 0.0f, 2.0f, 4.0f, 5.0f), PartPose.offsetAndRotation(-8.5f, -6.0f, -3.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition rock1Part = bodyPart.addOrReplaceChild("rock1",
                CubeListBuilder.create().texOffs(58, 21).addBox(0.0f, 0.0f, 0.0f, 2.0f, 4.0f, 5.0f), PartPose.offsetAndRotation(6.5f, -6.0f, -1.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition pebble0Part = bodyPart.addOrReplaceChild("pebble0",
                CubeListBuilder.create().texOffs(52, 33).addBox(-1.0f, -1.0f, -1.0f, 3.0f, 2.0f, 2.0f), PartPose.offsetAndRotation(-7.0f, -1.0f, -7.0f, 0.0f, 0.3f, 0.3f));
        PartDefinition pebble1Part = bodyPart.addOrReplaceChild("pebble1",
                CubeListBuilder.create().texOffs(62, 33).addBox(-1.0f, -1.0f, -1.0f, 3.0f, 2.0f, 2.0f), PartPose.offsetAndRotation(-2.0f, -1.0f, -7.5f, 0.0f, -0.2f, -0.2f));
        PartDefinition pebble2Part = bodyPart.addOrReplaceChild("pebble2",
                CubeListBuilder.create().texOffs(72, 33).addBox(-1.0f, -1.0f, -1.0f, 3.0f, 2.0f, 2.0f), PartPose.offsetAndRotation(3.0f, -1.0f, -7.0f, 0.0f, 0.25f, 0.25f));
        PartDefinition pebble3Part = bodyPart.addOrReplaceChild("pebble3",
                CubeListBuilder.create().texOffs(82, 33).addBox(-1.0f, -1.0f, -1.0f, 3.0f, 2.0f, 2.0f), PartPose.offsetAndRotation(6.0f, -1.0f, 4.0f, 0.0f, -0.3f, -0.3f));
        PartDefinition pebble4Part = bodyPart.addOrReplaceChild("pebble4",
                CubeListBuilder.create().texOffs(92, 33).addBox(-1.0f, -1.0f, -1.0f, 3.0f, 2.0f, 2.0f), PartPose.offsetAndRotation(-6.0f, -1.0f, 5.0f, 0.0f, 0.2f, 0.2f));
        PartDefinition vine0Part = bodyPart.addOrReplaceChild("vine0",
                CubeListBuilder.create().texOffs(102, 33).addBox(0.0f, 0.0f, 0.0f, 1.0f, 3.0f, 1.0f), PartPose.offsetAndRotation(-6.0f, -10.0f, -5.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition vine1Part = bodyPart.addOrReplaceChild("vine1",
                CubeListBuilder.create().texOffs(104, 21).addBox(0.0f, 0.0f, 0.0f, 1.0f, 5.0f, 1.0f), PartPose.offsetAndRotation(-3.0f, -10.0f, -6.6f, 0.0f, 0.0f, 0.0f));
        PartDefinition vine2Part = bodyPart.addOrReplaceChild("vine2",
                CubeListBuilder.create().texOffs(106, 33).addBox(0.0f, 0.0f, 0.0f, 1.0f, 3.0f, 1.0f), PartPose.offsetAndRotation(4.0f, -10.0f, -6.6f, 0.0f, 0.0f, 0.0f));
        PartDefinition vine3Part = bodyPart.addOrReplaceChild("vine3",
                CubeListBuilder.create().texOffs(108, 21).addBox(0.0f, 0.0f, 0.0f, 1.0f, 5.0f, 1.0f), PartPose.offsetAndRotation(6.6f, -10.0f, 2.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition sproutPart = r.addOrReplaceChild("sprout",
                CubeListBuilder.create().texOffs(100, 21).addBox(-0.5f, -6.0f, -0.5f, 1.0f, 6.0f, 1.0f), PartPose.offsetAndRotation(0.0f, 11.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition leaflPart = sproutPart.addOrReplaceChild("leafl",
                CubeListBuilder.create().texOffs(16, 33).addBox(0.0f, -1.0f, -2.0f, 5.0f, 1.0f, 4.0f), PartPose.offsetAndRotation(0.0f, -5.0f, 0.0f, 0.0f, 0.0f, -0.45f));
        PartDefinition leafrPart = sproutPart.addOrReplaceChild("leafr",
                CubeListBuilder.create().texOffs(34, 33).addBox(-5.0f, -1.0f, -2.0f, 5.0f, 1.0f, 4.0f), PartPose.offsetAndRotation(0.0f, -5.0f, 0.0f, 0.0f, 0.0f, 0.45f));
        PartDefinition budPart = sproutPart.addOrReplaceChild("bud",
                CubeListBuilder.create().texOffs(110, 33).addBox(-1.0f, -2.0f, -1.0f, 2.0f, 2.0f, 2.0f), PartPose.offsetAndRotation(0.0f, -6.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition stem0Part = bodyPart.addOrReplaceChild("stem0",
                CubeListBuilder.create().texOffs(118, 33).addBox(-0.5f, -3.0f, -0.5f, 1.0f, 3.0f, 1.0f), PartPose.offsetAndRotation(-4.0f, -12.0f, 2.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition shroom0Part = bodyPart.addOrReplaceChild("shroom0",
                CubeListBuilder.create().texOffs(112, 21).addBox(-2.0f, -5.0f, -2.0f, 4.0f, 2.0f, 4.0f), PartPose.offsetAndRotation(-4.0f, -12.0f, 2.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition stem1Part = bodyPart.addOrReplaceChild("stem1",
                CubeListBuilder.create().texOffs(122, 33).addBox(-0.5f, -3.0f, -0.5f, 1.0f, 3.0f, 1.0f), PartPose.offsetAndRotation(4.0f, -12.0f, -2.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition shroom1Part = bodyPart.addOrReplaceChild("shroom1",
                CubeListBuilder.create().texOffs(0, 33).addBox(-2.0f, -5.0f, -2.0f, 4.0f, 2.0f, 4.0f), PartPose.offsetAndRotation(4.0f, -12.0f, -2.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition flower0Part = bodyPart.addOrReplaceChild("flower0",
                CubeListBuilder.create().texOffs(0, 39).addBox(-1.0f, -1.0f, -1.0f, 2.0f, 1.0f, 2.0f), PartPose.offsetAndRotation(2.0f, -12.2f, 3.0f, 0.0f, 0.6f, 0.0f));
        PartDefinition flower1Part = bodyPart.addOrReplaceChild("flower1",
                CubeListBuilder.create().texOffs(8, 39).addBox(-1.0f, -1.0f, -1.0f, 2.0f, 1.0f, 2.0f), PartPose.offsetAndRotation(-3.0f, -12.2f, -3.0f, 0.0f, 0.6f, 0.0f));
        PartDefinition flower2Part = bodyPart.addOrReplaceChild("flower2",
                CubeListBuilder.create().texOffs(16, 39).addBox(-1.0f, -1.0f, -1.0f, 2.0f, 1.0f, 2.0f), PartPose.offsetAndRotation(5.0f, -12.2f, 3.0f, 0.0f, 0.6f, 0.0f));
        return LayerDefinition.create(m, 128, 128);
    }

    public static LayerDefinition wisp() {
        MeshDefinition m = new MeshDefinition();
        PartDefinition r = m.getRoot();
        PartDefinition bodyPart = r.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(0, 0).addBox(-4.0f, -4.0f, -4.0f, 8.0f, 8.0f, 8.0f), PartPose.offsetAndRotation(0.0f, 10.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition browPart = bodyPart.addOrReplaceChild("brow",
                CubeListBuilder.create().texOffs(100, 16).addBox(-4.5f, -4.0f, -5.0f, 9.0f, 2.0f, 2.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition jawPart = bodyPart.addOrReplaceChild("jaw",
                CubeListBuilder.create().texOffs(0, 22).addBox(-3.0f, 2.0f, -5.0f, 6.0f, 2.0f, 2.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition hornlPart = bodyPart.addOrReplaceChild("hornl",
                CubeListBuilder.create().texOffs(100, 0).addBox(-1.0f, -4.0f, -1.0f, 2.0f, 4.0f, 2.0f), PartPose.offsetAndRotation(3.0f, -4.0f, 0.0f, 0.0f, 0.0f, 0.5f));
        PartDefinition tiplPart = bodyPart.addOrReplaceChild("tipl",
                CubeListBuilder.create().texOffs(16, 22).addBox(-0.5f, -7.0f, -0.5f, 1.0f, 3.0f, 1.0f), PartPose.offsetAndRotation(3.0f, -4.0f, 0.0f, 0.0f, 0.0f, 0.75f));
        PartDefinition cheeklPart = bodyPart.addOrReplaceChild("cheekl",
                CubeListBuilder.create().texOffs(32, 0).addBox(-1.0f, -2.0f, -2.0f, 2.0f, 4.0f, 4.0f), PartPose.offsetAndRotation(4.5f, 0.0f, 0.0f, 0.0f, 0.0f, -0.2f));
        PartDefinition hornrPart = bodyPart.addOrReplaceChild("hornr",
                CubeListBuilder.create().texOffs(108, 0).addBox(-1.0f, -4.0f, -1.0f, 2.0f, 4.0f, 2.0f), PartPose.offsetAndRotation(-3.0f, -4.0f, 0.0f, 0.0f, 0.0f, -0.5f));
        PartDefinition tiprPart = bodyPart.addOrReplaceChild("tipr",
                CubeListBuilder.create().texOffs(20, 22).addBox(-0.5f, -7.0f, -0.5f, 1.0f, 3.0f, 1.0f), PartPose.offsetAndRotation(-3.0f, -4.0f, 0.0f, 0.0f, 0.0f, -0.75f));
        PartDefinition cheekrPart = bodyPart.addOrReplaceChild("cheekr",
                CubeListBuilder.create().texOffs(44, 0).addBox(-1.0f, -2.0f, -2.0f, 2.0f, 4.0f, 4.0f), PartPose.offsetAndRotation(-4.5f, 0.0f, 0.0f, 0.0f, 0.0f, 0.2f));
        PartDefinition fire0Part = bodyPart.addOrReplaceChild("fire0",
                CubeListBuilder.create().texOffs(56, 0).addBox(-1.0f, -6.0f, -1.0f, 2.0f, 6.0f, 2.0f), PartPose.offsetAndRotation(0.0f, -4.0f, 0.0f, 0.15f, 0.0f, 0.0f));
        PartDefinition fire1Part = bodyPart.addOrReplaceChild("fire1",
                CubeListBuilder.create().texOffs(116, 0).addBox(-1.0f, -4.0f, -1.0f, 2.0f, 4.0f, 2.0f), PartPose.offsetAndRotation(-2.0f, -4.0f, 1.0f, -0.2f, 0.0f, -0.24f));
        PartDefinition fire2Part = bodyPart.addOrReplaceChild("fire2",
                CubeListBuilder.create().texOffs(0, 16).addBox(-1.0f, -4.0f, -1.0f, 2.0f, 4.0f, 2.0f), PartPose.offsetAndRotation(2.0f, -4.0f, 1.0f, -0.2f, 0.0f, 0.24f));
        PartDefinition fire3Part = bodyPart.addOrReplaceChild("fire3",
                CubeListBuilder.create().texOffs(76, 16).addBox(-1.0f, -3.0f, -1.0f, 2.0f, 3.0f, 2.0f), PartPose.offsetAndRotation(0.0f, -4.0f, 3.0f, -0.2f, 0.0f, 0.0f));
        PartDefinition fire4Part = bodyPart.addOrReplaceChild("fire4",
                CubeListBuilder.create().texOffs(84, 16).addBox(-1.0f, -3.0f, -1.0f, 2.0f, 3.0f, 2.0f), PartPose.offsetAndRotation(0.0f, -4.0f, -2.0f, 0.15f, 0.0f, 0.0f));
        PartDefinition tailPart = r.addOrReplaceChild("tail",
                CubeListBuilder.create().texOffs(64, 0).addBox(-2.5f, 0.0f, -2.5f, 5.0f, 3.0f, 5.0f), PartPose.offsetAndRotation(0.0f, 14.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition tail2Part = tailPart.addOrReplaceChild("tail2",
                CubeListBuilder.create().texOffs(8, 16).addBox(-1.5f, 0.0f, -1.5f, 3.0f, 3.0f, 3.0f), PartPose.offsetAndRotation(0.0f, 3.0f, 0.0f, 0.25f, 0.7f, 0.0f));
        PartDefinition tail3Part = tail2Part.addOrReplaceChild("tail3",
                CubeListBuilder.create().texOffs(92, 16).addBox(-1.0f, 0.0f, -1.0f, 2.0f, 3.0f, 2.0f), PartPose.offsetAndRotation(0.0f, 3.0f, 0.0f, 0.25f, 0.3f, 0.0f));
        PartDefinition leftPart = r.addOrReplaceChild("left",
                CubeListBuilder.create().texOffs(84, 0).addBox(-1.0f, -3.0f, -1.0f, 2.0f, 5.0f, 2.0f), PartPose.offsetAndRotation(7.0f, 12.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition leftpadPart = leftPart.addOrReplaceChild("leftpad",
                CubeListBuilder.create().texOffs(20, 16).addBox(-2.0f, -4.0f, -2.0f, 4.0f, 2.0f, 4.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition lefthandPart = leftPart.addOrReplaceChild("lefthand",
                CubeListBuilder.create().texOffs(36, 16).addBox(-1.5f, 2.0f, -1.5f, 3.0f, 3.0f, 3.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition leftclaw0Part = leftPart.addOrReplaceChild("leftclaw0",
                CubeListBuilder.create().texOffs(24, 22).addBox(-1.5f, 5.0f, -1.5f, 1.0f, 2.0f, 1.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition leftclaw1Part = leftPart.addOrReplaceChild("leftclaw1",
                CubeListBuilder.create().texOffs(28, 22).addBox(0.0f, 5.0f, -1.5f, 1.0f, 2.0f, 1.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition leftclaw2Part = leftPart.addOrReplaceChild("leftclaw2",
                CubeListBuilder.create().texOffs(32, 22).addBox(1.0f, 5.0f, -1.5f, 1.0f, 2.0f, 1.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition rightPart = r.addOrReplaceChild("right",
                CubeListBuilder.create().texOffs(92, 0).addBox(-1.0f, -3.0f, -1.0f, 2.0f, 5.0f, 2.0f), PartPose.offsetAndRotation(-7.0f, 12.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition rightpadPart = rightPart.addOrReplaceChild("rightpad",
                CubeListBuilder.create().texOffs(48, 16).addBox(-2.0f, -4.0f, -2.0f, 4.0f, 2.0f, 4.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition righthandPart = rightPart.addOrReplaceChild("righthand",
                CubeListBuilder.create().texOffs(64, 16).addBox(-1.5f, 2.0f, -1.5f, 3.0f, 3.0f, 3.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition rightclaw0Part = rightPart.addOrReplaceChild("rightclaw0",
                CubeListBuilder.create().texOffs(36, 22).addBox(-1.5f, 5.0f, -1.5f, 1.0f, 2.0f, 1.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition rightclaw1Part = rightPart.addOrReplaceChild("rightclaw1",
                CubeListBuilder.create().texOffs(40, 22).addBox(0.0f, 5.0f, -1.5f, 1.0f, 2.0f, 1.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition rightclaw2Part = rightPart.addOrReplaceChild("rightclaw2",
                CubeListBuilder.create().texOffs(44, 22).addBox(1.0f, 5.0f, -1.5f, 1.0f, 2.0f, 1.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition spark0Part = r.addOrReplaceChild("spark0",
                CubeListBuilder.create().texOffs(48, 22).addBox(-0.5f, -0.5f, -0.5f, 1.0f, 1.0f, 1.0f), PartPose.offsetAndRotation(-6.0f, 4.0f, 3.0f, 0.6f, 0.6f, 0.0f));
        PartDefinition spark1Part = r.addOrReplaceChild("spark1",
                CubeListBuilder.create().texOffs(52, 22).addBox(-0.5f, -0.5f, -0.5f, 1.0f, 1.0f, 1.0f), PartPose.offsetAndRotation(5.0f, 2.0f, 5.0f, 0.6f, 0.6f, 0.0f));
        PartDefinition spark2Part = r.addOrReplaceChild("spark2",
                CubeListBuilder.create().texOffs(56, 22).addBox(-0.5f, -0.5f, -0.5f, 1.0f, 1.0f, 1.0f), PartPose.offsetAndRotation(3.0f, 18.0f, -4.0f, 0.6f, 0.6f, 0.0f));
        return LayerDefinition.create(m, 128, 128);
    }

    public static LayerDefinition sentinel() {
        MeshDefinition m = new MeshDefinition();
        PartDefinition r = m.getRoot();
        PartDefinition bodyPart = r.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(0, 0).addBox(-8.0f, -10.0f, -5.0f, 16.0f, 18.0f, 10.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition collarPart = bodyPart.addOrReplaceChild("collar",
                CubeListBuilder.create().texOffs(0, 28).addBox(-9.0f, -11.0f, -6.0f, 18.0f, 3.0f, 12.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition beltPart = bodyPart.addOrReplaceChild("belt",
                CubeListBuilder.create().texOffs(60, 28).addBox(-8.5f, 5.0f, -5.5f, 17.0f, 3.0f, 11.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition bucklePart = bodyPart.addOrReplaceChild("buckle",
                CubeListBuilder.create().texOffs(158, 55).addBox(-2.0f, 4.0f, -6.5f, 4.0f, 5.0f, 1.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition flapPart = bodyPart.addOrReplaceChild("flap",
                CubeListBuilder.create().texOffs(92, 55).addBox(-4.0f, 8.0f, -6.0f, 8.0f, 7.0f, 1.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition capePart = bodyPart.addOrReplaceChild("cape",
                CubeListBuilder.create().texOffs(52, 0).addBox(-8.0f, 0.0f, 0.0f, 16.0f, 22.0f, 1.0f), PartPose.offsetAndRotation(0.0f, -9.0f, 6.0f, 0.18f, 0.0f, 0.0f));
        PartDefinition spine0Part = bodyPart.addOrReplaceChild("spine0",
                CubeListBuilder.create().texOffs(110, 55).addBox(-1.0f, -6.0f, -1.0f, 2.0f, 6.0f, 2.0f), PartPose.offsetAndRotation(-6.0f, -8.0f, 5.0f, -0.6f, 0.0f, -0.24f));
        PartDefinition spine1Part = bodyPart.addOrReplaceChild("spine1",
                CubeListBuilder.create().texOffs(112, 43).addBox(-1.0f, -9.0f, -1.0f, 2.0f, 9.0f, 2.0f), PartPose.offsetAndRotation(-2.0f, -8.0f, 5.0f, -0.6f, 0.0f, -0.08f));
        PartDefinition spine2Part = bodyPart.addOrReplaceChild("spine2",
                CubeListBuilder.create().texOffs(200, 43).addBox(-1.0f, -7.0f, -1.0f, 2.0f, 7.0f, 2.0f), PartPose.offsetAndRotation(2.0f, -8.0f, 5.0f, -0.6f, 0.0f, 0.08f));
        PartDefinition spine3Part = bodyPart.addOrReplaceChild("spine3",
                CubeListBuilder.create().texOffs(118, 55).addBox(-1.0f, -5.0f, -1.0f, 2.0f, 5.0f, 2.0f), PartPose.offsetAndRotation(6.0f, -8.0f, 5.0f, -0.6f, 0.0f, 0.24f));
        PartDefinition headPart = r.addOrReplaceChild("head",
                CubeListBuilder.create().texOffs(182, 0).addBox(-4.0f, -8.0f, -4.0f, 8.0f, 8.0f, 8.0f), PartPose.offsetAndRotation(0.0f, -11.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition helmPart = headPart.addOrReplaceChild("helm",
                CubeListBuilder.create().texOffs(0, 43).addBox(-4.5f, -9.5f, -4.5f, 9.0f, 3.0f, 9.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition visorPart = headPart.addOrReplaceChild("visor",
                CubeListBuilder.create().texOffs(30, 64).addBox(-5.0f, -7.0f, -5.0f, 10.0f, 1.0f, 1.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition gemPart = headPart.addOrReplaceChild("gem",
                CubeListBuilder.create().texOffs(228, 55).addBox(-1.0f, -9.0f, -5.5f, 2.0f, 2.0f, 1.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition crestPart = headPart.addOrReplaceChild("crest",
                CubeListBuilder.create().texOffs(36, 43).addBox(-0.5f, -14.0f, -3.0f, 1.0f, 5.0f, 7.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition hornlPart = headPart.addOrReplaceChild("hornl",
                CubeListBuilder.create().texOffs(204, 55).addBox(-1.0f, -2.0f, -1.0f, 2.0f, 2.0f, 2.0f), PartPose.offsetAndRotation(5.0f, -6.0f, 0.0f, 0.0f, 0.0f, 0.2f));
        PartDefinition hornblPart = headPart.addOrReplaceChild("hornbl",
                CubeListBuilder.create().texOffs(126, 55).addBox(-1.0f, -6.0f, -1.0f, 2.0f, 5.0f, 2.0f), PartPose.offsetAndRotation(7.0f, -6.0f, 0.0f, 0.0f, 0.0f, 0.45f));
        PartDefinition hornclPart = headPart.addOrReplaceChild("horncl",
                CubeListBuilder.create().texOffs(212, 55).addBox(-0.5f, -9.0f, -0.5f, 1.0f, 3.0f, 1.0f), PartPose.offsetAndRotation(7.0f, -6.0f, 0.0f, 0.0f, 0.0f, 0.7f));
        PartDefinition hornrPart = headPart.addOrReplaceChild("hornr",
                CubeListBuilder.create().texOffs(216, 55).addBox(-1.0f, -2.0f, -1.0f, 2.0f, 2.0f, 2.0f), PartPose.offsetAndRotation(-5.0f, -6.0f, 0.0f, 0.0f, 0.0f, -0.2f));
        PartDefinition hornbrPart = headPart.addOrReplaceChild("hornbr",
                CubeListBuilder.create().texOffs(134, 55).addBox(-1.0f, -6.0f, -1.0f, 2.0f, 5.0f, 2.0f), PartPose.offsetAndRotation(-7.0f, -6.0f, 0.0f, 0.0f, 0.0f, -0.45f));
        PartDefinition horncrPart = headPart.addOrReplaceChild("horncr",
                CubeListBuilder.create().texOffs(224, 55).addBox(-0.5f, -9.0f, -0.5f, 1.0f, 3.0f, 1.0f), PartPose.offsetAndRotation(-7.0f, -6.0f, 0.0f, 0.0f, 0.0f, -0.7f));
        PartDefinition leftPart = r.addOrReplaceChild("left",
                CubeListBuilder.create().texOffs(134, 0).addBox(-3.0f, -2.0f, -3.0f, 6.0f, 13.0f, 6.0f), PartPose.offsetAndRotation(11.0f, -7.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition leftpauldronPart = leftPart.addOrReplaceChild("leftpauldron",
                CubeListBuilder.create().texOffs(116, 28).addBox(-4.5f, -5.0f, -4.5f, 9.0f, 5.0f, 9.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition lefttrimPart = leftPart.addOrReplaceChild("lefttrim",
                CubeListBuilder.create().texOffs(120, 43).addBox(-5.0f, -1.0f, -5.0f, 10.0f, 1.0f, 10.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition leftspikePart = leftPart.addOrReplaceChild("leftspike",
                CubeListBuilder.create().texOffs(142, 55).addBox(-1.0f, -10.0f, -1.0f, 2.0f, 5.0f, 2.0f), PartPose.offsetAndRotation(1.5f, 0.0f, 0.0f, 0.0f, 0.0f, 0.35f));
        PartDefinition leftcuffPart = leftPart.addOrReplaceChild("leftcuff",
                CubeListBuilder.create().texOffs(208, 43).addBox(-3.5f, 7.0f, -3.5f, 7.0f, 2.0f, 7.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition leftfistPart = leftPart.addOrReplaceChild("leftfist",
                CubeListBuilder.create().texOffs(152, 28).addBox(-4.0f, 11.0f, -4.0f, 8.0f, 6.0f, 8.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition leftknuckle0Part = leftPart.addOrReplaceChild("leftknuckle0",
                CubeListBuilder.create().texOffs(234, 55).addBox(-3.5f, 13.0f, -5.0f, 2.0f, 2.0f, 1.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition leftknuckle1Part = leftPart.addOrReplaceChild("leftknuckle1",
                CubeListBuilder.create().texOffs(240, 55).addBox(-1.0f, 13.0f, -5.0f, 2.0f, 2.0f, 1.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition leftknuckle2Part = leftPart.addOrReplaceChild("leftknuckle2",
                CubeListBuilder.create().texOffs(246, 55).addBox(1.5f, 13.0f, -5.0f, 2.0f, 2.0f, 1.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition rightPart = r.addOrReplaceChild("right",
                CubeListBuilder.create().texOffs(158, 0).addBox(-3.0f, -2.0f, -3.0f, 6.0f, 13.0f, 6.0f), PartPose.offsetAndRotation(-11.0f, -7.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition rightpauldronPart = rightPart.addOrReplaceChild("rightpauldron",
                CubeListBuilder.create().texOffs(184, 28).addBox(-4.5f, -5.0f, -4.5f, 9.0f, 5.0f, 9.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition righttrimPart = rightPart.addOrReplaceChild("righttrim",
                CubeListBuilder.create().texOffs(160, 43).addBox(-5.0f, -1.0f, -5.0f, 10.0f, 1.0f, 10.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition rightspikePart = rightPart.addOrReplaceChild("rightspike",
                CubeListBuilder.create().texOffs(150, 55).addBox(-1.0f, -10.0f, -1.0f, 2.0f, 5.0f, 2.0f), PartPose.offsetAndRotation(-1.5f, 0.0f, 0.0f, 0.0f, 0.0f, -0.35f));
        PartDefinition rightcuffPart = rightPart.addOrReplaceChild("rightcuff",
                CubeListBuilder.create().texOffs(0, 55).addBox(-3.5f, 7.0f, -3.5f, 7.0f, 2.0f, 7.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition rightfistPart = rightPart.addOrReplaceChild("rightfist",
                CubeListBuilder.create().texOffs(220, 28).addBox(-4.0f, 11.0f, -4.0f, 8.0f, 6.0f, 8.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition rightknuckle0Part = rightPart.addOrReplaceChild("rightknuckle0",
                CubeListBuilder.create().texOffs(0, 64).addBox(-3.5f, 13.0f, -5.0f, 2.0f, 2.0f, 1.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition rightknuckle1Part = rightPart.addOrReplaceChild("rightknuckle1",
                CubeListBuilder.create().texOffs(6, 64).addBox(-1.0f, 13.0f, -5.0f, 2.0f, 2.0f, 1.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition rightknuckle2Part = rightPart.addOrReplaceChild("rightknuckle2",
                CubeListBuilder.create().texOffs(12, 64).addBox(1.5f, 13.0f, -5.0f, 2.0f, 2.0f, 1.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition leglPart = r.addOrReplaceChild("legl",
                CubeListBuilder.create().texOffs(86, 0).addBox(-3.0f, 0.0f, -3.0f, 6.0f, 16.0f, 6.0f), PartPose.offsetAndRotation(4.0f, 8.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition leglkneePart = leglPart.addOrReplaceChild("leglknee",
                CubeListBuilder.create().texOffs(168, 55).addBox(-3.5f, 5.0f, -4.0f, 7.0f, 4.0f, 2.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition leglkneegemPart = leglPart.addOrReplaceChild("leglkneegem",
                CubeListBuilder.create().texOffs(18, 64).addBox(-1.0f, 6.0f, -4.6f, 2.0f, 2.0f, 1.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition leglbootPart = leglPart.addOrReplaceChild("leglboot",
                CubeListBuilder.create().texOffs(52, 43).addBox(-3.5f, 12.0f, -4.5f, 7.0f, 4.0f, 8.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition leglboottrimPart = leglPart.addOrReplaceChild("leglboottrim",
                CubeListBuilder.create().texOffs(28, 55).addBox(-4.0f, 11.0f, -4.0f, 8.0f, 1.0f, 8.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition legrPart = r.addOrReplaceChild("legr",
                CubeListBuilder.create().texOffs(110, 0).addBox(-3.0f, 0.0f, -3.0f, 6.0f, 16.0f, 6.0f), PartPose.offsetAndRotation(-4.0f, 8.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition legrkneePart = legrPart.addOrReplaceChild("legrknee",
                CubeListBuilder.create().texOffs(186, 55).addBox(-3.5f, 5.0f, -4.0f, 7.0f, 4.0f, 2.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition legrkneegemPart = legrPart.addOrReplaceChild("legrkneegem",
                CubeListBuilder.create().texOffs(24, 64).addBox(-1.0f, 6.0f, -4.6f, 2.0f, 2.0f, 1.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition legrbootPart = legrPart.addOrReplaceChild("legrboot",
                CubeListBuilder.create().texOffs(82, 43).addBox(-3.5f, 12.0f, -4.5f, 7.0f, 4.0f, 8.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        PartDefinition legrboottrimPart = legrPart.addOrReplaceChild("legrboottrim",
                CubeListBuilder.create().texOffs(60, 55).addBox(-4.0f, 11.0f, -4.0f, 8.0f, 1.0f, 8.0f), PartPose.offsetAndRotation(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        return LayerDefinition.create(m, 256, 128);
    }

    public static class State extends LivingEntityRenderState {
        public int variant;
        public boolean attacking;
        public boolean onGround;
    }

    /** Shared animation: legs/arms swing, floating parts bob. */
    public static class Generic extends EntityModel<State> {
        public Generic(ModelPart root) { super(root); }

        /** For models with see-through pixels, such as the flame sprite. */
        public Generic(ModelPart root, Function<Identifier, RenderType> renderType) {
            super(root, renderType);
        }

        @Override
        public void setupAnim(State state) {
            super.setupAnim(state); // resets every part to its default pose
            float swing = state.walkAnimationPos, amount = state.walkAnimationSpeed, age = state.ageInTicks;
            boolean attacking = state.attacking;
            if (root.hasChild("legfl")) fox(state, swing, amount, age, state.yRot, state.xRot, attacking);
            else if (root.hasChild("wingl")) owl(state, swing, amount, age, state.yRot, state.xRot, attacking);
            else if (root.hasChild("core")) sprite(amount, age, attacking);
            else monster(swing, amount, age);
        }

        private void look(float headYaw, float headPitch) {
            ModelPart head = root.getChild("head");
            head.yRot = headYaw * Mth.DEG_TO_RAD;
            head.xRot = headPitch * Mth.DEG_TO_RAD;
        }

        private void fox(State state, float swing, float amount, float age,
                         float headYaw, float headPitch, boolean attacking) {
            look(headYaw, headPitch);
            float s = Mth.cos(swing * 0.9f) * amount * 1.2f;
            ModelPart head = root.getChild("head");
            float twitch = Math.max(0, Mth.sin(age * 0.07f) - 0.9f) * 2;
            head.getChild("earl").zRot += twitch;
            head.getChild("earr").zRot -= twitch;
            root.getChild("tail").yRot = Mth.sin(age * 0.15f + swing) * (0.3f + amount * 0.3f);
            if (attacking || !state.onGround) { // pounce: stretch out
                root.getChild("legfl").xRot = root.getChild("legfr").xRot = -1.1f;
                root.getChild("leghl").xRot = root.getChild("leghr").xRot = 1.1f;
                root.getChild("tail").xRot += 0.6f;
                head.xRot += 0.3f;
            } else {
                root.getChild("legfl").xRot = s;
                root.getChild("leghr").xRot = s;
                root.getChild("legfr").xRot = -s;
                root.getChild("leghl").xRot = -s;
                root.y -= Math.abs(Mth.sin(swing * 0.9f)) * amount * 1.5f;
            }
        }

        private void owl(State state, float swing, float amount, float age,
                         float headYaw, float headPitch, boolean attacking) {
            look(headYaw, headPitch);
            ModelPart left = root.getChild("wingl"), right = root.getChild("wingr");
            ModelPart footL = root.getChild("footl"), footR = root.getChild("footr");
            if (attacking) { // wings thrown wide
                float open = 1.9f + Mth.sin(age * 1.8f) * 0.25f;
                left.zRot = -open;
                right.zRot = open;
                root.getChild("head").xRot += 0.25f;
            } else if (!state.onGround) { // flying: flap, tuck feet
                float flap = 1.2f + Mth.sin(age * 0.9f) * 0.8f;
                left.zRot = -flap;
                right.zRot = flap;
                footL.xRot = footR.xRot = 0.9f;
                root.getChild("tailf").xRot += 0.4f;
                root.y += Mth.sin(age * 0.9f) * 0.8f;
            } else { // walking: waddle
                float step = Mth.sin(swing * 1.2f) * amount;
                footL.xRot = step;
                footR.xRot = -step;
                root.zRot = step * 0.12f;
                left.zRot = -0.12f - Math.abs(step) * 0.2f;
                right.zRot = 0.12f + Math.abs(step) * 0.2f;
            }
        }

        private void sprite(float amount, float age, boolean attacking) {
            root.y += Mth.sin(age * 0.15f) * 1.2f - 1.0f;
            float squash = Mth.sin(age * 0.3f) * 0.05f;
            float charge = attacking ? 1.25f + Mth.sin(age * 2.0f) * 0.12f : 1.0f;
            for (String name : new String[]{"core", "shell"}) {
                ModelPart part = root.getChild(name);
                part.xRot = amount * 0.5f; // lean into the flight
                part.xScale = part.zScale = charge - squash;
                part.yScale = charge + squash;
            }
            for (String name : new String[]{"flamea", "flameb", "flamec", "sidel", "sider"}) {
                ModelPart flame = root.getChild(name);
                flame.xRot = amount * 0.9f; // flames trail behind
                flame.yScale = (attacking ? 1.6f : 1.0f) + Mth.sin(age * 0.7f + flame.x) * 0.25f;
                flame.zRot = Mth.sin(age * 0.4f + flame.x) * 0.12f;
            }
            ModelPart spark = root.getChild("flamed"); // orbiting spark
            float turn = age * (attacking ? 0.6f : 0.15f);
            spark.x = Mth.cos(turn) * 8;
            spark.z = Mth.sin(turn) * 8;
            spark.y += Mth.sin(age * 0.25f) * 2;
        }

        private void monster(float swing, float amount, float age) {
            float s = Mth.cos(swing * 0.66f) * amount;
            if (root.hasChild("legl")) {
                root.getChild("legl").xRot = s;
                root.getChild("legr").xRot = -s;
                root.getChild("left").xRot = -s;
                root.getChild("right").xRot = s;
            } else if (root.hasChild("sprout")) {
                root.y += -Math.abs(Mth.sin(swing * 0.66f)) * amount * 4;
                root.getChild("sprout").zRot = Mth.sin(age * 0.15f) * 0.2f;
            } else {
                root.y += Mth.sin(age * 0.12f) * 1.2f;
                if (root.hasChild("tail")) root.getChild("tail").zRot = Mth.sin(age * 0.2f) * 0.25f;
            }
        }
    }
}
