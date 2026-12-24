package dev.starfall.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** Companion geometry; UVs match the 64x64 textures. */
public final class CompanionModels {
    public static LayerDefinition fox() {
        MeshDefinition m = new MeshDefinition();
        PartDefinition r = m.getRoot();
        PartDefinition headPart = r.addOrReplaceChild("head",
                CubeListBuilder.create().texOffs(0, 0).addBox(-4f, -4f, -5f, 8f, 7f, 6f), PartPose.offsetAndRotation(0f, 13f, -3f, 0f, 0f, 0f));
        PartDefinition muzzlePart = headPart.addOrReplaceChild("muzzle",
                CubeListBuilder.create().texOffs(28, 0).addBox(-2f, 0f, -8f, 4f, 3f, 3f), PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition nosePart = headPart.addOrReplaceChild("nose",
                CubeListBuilder.create().texOffs(42, 0).addBox(-1f, 0f, -9f, 2f, 1f, 1f), PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition cheeklPart = headPart.addOrReplaceChild("cheekl",
                CubeListBuilder.create().texOffs(48, 0).addBox(0f, 0f, -4f, 2f, 3f, 3f), PartPose.offsetAndRotation(3.5f, 0f, 0f, 0f, 0f, -0.35f));
        PartDefinition cheekrPart = headPart.addOrReplaceChild("cheekr",
                CubeListBuilder.create().texOffs(48, 0).addBox(-2f, 0f, -4f, 2f, 3f, 3f), PartPose.offsetAndRotation(-3.5f, 0f, 0f, 0f, 0f, 0.35f));
        PartDefinition earlPart = headPart.addOrReplaceChild("earl",
                CubeListBuilder.create().texOffs(58, 0).addBox(-3f, -6f, 0f, 6f, 6f, 1f), PartPose.offsetAndRotation(3f, -3f, -2f, 0f, 0f, 0.45f));
        PartDefinition earlmidPart = earlPart.addOrReplaceChild("earlmid",
                CubeListBuilder.create().texOffs(72, 0).addBox(-2f, -9f, 0f, 4f, 3f, 1f), PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition earltipPart = earlPart.addOrReplaceChild("earltip",
                CubeListBuilder.create().texOffs(82, 0).addBox(-1f, -11f, 0f, 2f, 2f, 1f), PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition earrPart = headPart.addOrReplaceChild("earr",
                CubeListBuilder.create().texOffs(58, 0).addBox(-3f, -6f, 0f, 6f, 6f, 1f), PartPose.offsetAndRotation(-3f, -3f, -2f, 0f, 0f, -0.45f));
        PartDefinition earrmidPart = earrPart.addOrReplaceChild("earrmid",
                CubeListBuilder.create().texOffs(72, 0).addBox(-2f, -9f, 0f, 4f, 3f, 1f), PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition earrtipPart = earrPart.addOrReplaceChild("earrtip",
                CubeListBuilder.create().texOffs(82, 0).addBox(-1f, -11f, 0f, 2f, 2f, 1f), PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition bodyPart = r.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(88, 0).addBox(-3f, -3f, -3f, 6f, 6f, 9f), PartPose.offsetAndRotation(0f, 16f, 0f, 0f, 0f, 0f));
        PartDefinition ruffPart = r.addOrReplaceChild("ruff",
                CubeListBuilder.create().texOffs(0, 15).addBox(-3.5f, -2f, -4f, 7f, 5f, 3f), PartPose.offsetAndRotation(0f, 16f, 0f, 0f, 0f, 0f));
        PartDefinition legflPart = r.addOrReplaceChild("legfl",
                CubeListBuilder.create().texOffs(20, 15).addBox(-1f, 0f, -1f, 2f, 5f, 2f), PartPose.offsetAndRotation(2f, 19f, -2f, 0f, 0f, 0f));
        PartDefinition legfrPart = r.addOrReplaceChild("legfr",
                CubeListBuilder.create().texOffs(20, 15).addBox(-1f, 0f, -1f, 2f, 5f, 2f), PartPose.offsetAndRotation(-2f, 19f, -2f, 0f, 0f, 0f));
        PartDefinition leghlPart = r.addOrReplaceChild("leghl",
                CubeListBuilder.create().texOffs(20, 15).addBox(-1f, 0f, -1f, 2f, 5f, 2f), PartPose.offsetAndRotation(2f, 19f, 5f, 0f, 0f, 0f));
        PartDefinition leghrPart = r.addOrReplaceChild("leghr",
                CubeListBuilder.create().texOffs(20, 15).addBox(-1f, 0f, -1f, 2f, 5f, 2f), PartPose.offsetAndRotation(-2f, 19f, 5f, 0f, 0f, 0f));
        PartDefinition pawlegflPart = legflPart.addOrReplaceChild("pawlegfl",
                CubeListBuilder.create().texOffs(28, 15).addBox(-1.5f, 4.1f, -2f, 3f, 1f, 3f), PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition pawlegfrPart = legfrPart.addOrReplaceChild("pawlegfr",
                CubeListBuilder.create().texOffs(28, 15).addBox(-1.5f, 4.1f, -2f, 3f, 1f, 3f), PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition pawleghlPart = leghlPart.addOrReplaceChild("pawleghl",
                CubeListBuilder.create().texOffs(28, 15).addBox(-1.5f, 4.1f, -2f, 3f, 1f, 3f), PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition pawleghrPart = leghrPart.addOrReplaceChild("pawleghr",
                CubeListBuilder.create().texOffs(28, 15).addBox(-1.5f, 4.1f, -2f, 3f, 1f, 3f), PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition tailPart = r.addOrReplaceChild("tail",
                CubeListBuilder.create().texOffs(40, 15).addBox(-1.5f, -1.5f, 0f, 3f, 3f, 4f), PartPose.offsetAndRotation(0f, 15f, 6f, -0.25f, 0f, 0f));
        PartDefinition tailmidPart = tailPart.addOrReplaceChild("tailmid",
                CubeListBuilder.create().texOffs(54, 15).addBox(-2.5f, -2.5f, 0f, 5f, 5f, 6f), PartPose.offsetAndRotation(0f, 0f, 3f, -0.2f, 0f, 0f));
        PartDefinition tailtipPart = tailmidPart.addOrReplaceChild("tailtip",
                CubeListBuilder.create().texOffs(76, 15).addBox(-1.5f, -1.5f, 0f, 3f, 3f, 3f), PartPose.offsetAndRotation(0f, 0f, 6f, 0f, 0f, 0f));
        return LayerDefinition.create(m, 128, 128);
    }

    public static LayerDefinition owl() {
        MeshDefinition m = new MeshDefinition();
        PartDefinition r = m.getRoot();
        PartDefinition headPart = r.addOrReplaceChild("head",
                CubeListBuilder.create().texOffs(0, 0).addBox(-6f, -9f, -4.5f, 12f, 9f, 8f), PartPose.offsetAndRotation(0f, 15f, 0f, 0f, 0f, 0f));
        PartDefinition browlPart = headPart.addOrReplaceChild("browl",
                CubeListBuilder.create().texOffs(40, 0).addBox(0f, -8f, -5.5f, 6f, 2f, 1f), PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, -0.0f));
        PartDefinition browrPart = headPart.addOrReplaceChild("browr",
                CubeListBuilder.create().texOffs(40, 0).addBox(-6f, -8f, -5.5f, 6f, 2f, 1f), PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition beakPart = headPart.addOrReplaceChild("beak",
                CubeListBuilder.create().texOffs(54, 0).addBox(-1f, -4f, -6f, 2f, 2f, 2f), PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition hookPart = headPart.addOrReplaceChild("hook",
                CubeListBuilder.create().texOffs(62, 0).addBox(-0.5f, -2f, -6f, 1f, 1f, 1f), PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition tuftlPart = headPart.addOrReplaceChild("tuftl",
                CubeListBuilder.create().texOffs(66, 0).addBox(-1.5f, -3f, -1f, 3f, 3f, 2f), PartPose.offsetAndRotation(4.8f, -8.5f, -3f, 0f, 0f, 0.55f));
        PartDefinition tuftltipPart = tuftlPart.addOrReplaceChild("tuftltip",
                CubeListBuilder.create().texOffs(76, 0).addBox(-0.5f, -5.5f, -0.5f, 1f, 3f, 1f), PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition tuftrPart = headPart.addOrReplaceChild("tuftr",
                CubeListBuilder.create().texOffs(66, 0).addBox(-1.5f, -3f, -1f, 3f, 3f, 2f), PartPose.offsetAndRotation(-4.8f, -8.5f, -3f, 0f, 0f, -0.55f));
        PartDefinition tuftrtipPart = tuftrPart.addOrReplaceChild("tuftrtip",
                CubeListBuilder.create().texOffs(76, 0).addBox(-0.5f, -5.5f, -0.5f, 1f, 3f, 1f), PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition bodyPart = r.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(80, 0).addBox(-4.5f, 0f, -3.5f, 9f, 8f, 7f), PartPose.offsetAndRotation(0f, 15f, 0f, 0f, 0f, 0f));
        PartDefinition tailfPart = r.addOrReplaceChild("tailf",
                CubeListBuilder.create().texOffs(112, 0).addBox(-3f, 0f, 0f, 6f, 6f, 1f), PartPose.offsetAndRotation(0f, 19f, 3f, 0.6f, 0f, 0f));
        PartDefinition winglPart = r.addOrReplaceChild("wingl",
                CubeListBuilder.create().texOffs(0, 17).addBox(0f, 0f, -2.5f, 2f, 7f, 6f), PartPose.offsetAndRotation(4.5f, 15f, 0f, 0f, 0f, -0.12f));
        PartDefinition wingltipPart = winglPart.addOrReplaceChild("wingltip",
                CubeListBuilder.create().texOffs(16, 17).addBox(0.5f, 7f, -0.5f, 1f, 3f, 4f), PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition footlPart = r.addOrReplaceChild("footl",
                CubeListBuilder.create().texOffs(26, 17).addBox(-1.5f, 0f, -2f, 3f, 1f, 2f), PartPose.offsetAndRotation(2.3f, 23f, -1f, 0f, 0f, 0f));
        PartDefinition toel0Part = footlPart.addOrReplaceChild("toel0",
                CubeListBuilder.create().texOffs(36, 17).addBox(-1.5f, 0f, -4f, 1f, 1f, 2f), PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition toel2Part = footlPart.addOrReplaceChild("toel2",
                CubeListBuilder.create().texOffs(36, 17).addBox(0.5f, 0f, -4f, 1f, 1f, 2f), PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition wingrPart = r.addOrReplaceChild("wingr",
                CubeListBuilder.create().texOffs(0, 17).addBox(-2f, 0f, -2.5f, 2f, 7f, 6f), PartPose.offsetAndRotation(-4.5f, 15f, 0f, 0f, 0f, 0.12f));
        PartDefinition wingrtipPart = wingrPart.addOrReplaceChild("wingrtip",
                CubeListBuilder.create().texOffs(16, 17).addBox(-1.5f, 7f, -0.5f, 1f, 3f, 4f), PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition footrPart = r.addOrReplaceChild("footr",
                CubeListBuilder.create().texOffs(26, 17).addBox(-1.5f, 0f, -2f, 3f, 1f, 2f), PartPose.offsetAndRotation(-2.3f, 23f, -1f, 0f, 0f, 0f));
        PartDefinition toer0Part = footrPart.addOrReplaceChild("toer0",
                CubeListBuilder.create().texOffs(36, 17).addBox(-1.5f, 0f, -4f, 1f, 1f, 2f), PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition toer2Part = footrPart.addOrReplaceChild("toer2",
                CubeListBuilder.create().texOffs(36, 17).addBox(0.5f, 0f, -4f, 1f, 1f, 2f), PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(m, 128, 128);
    }

    public static LayerDefinition sprite() {
        MeshDefinition m = new MeshDefinition();
        PartDefinition r = m.getRoot();
        PartDefinition corePart = r.addOrReplaceChild("core",
                CubeListBuilder.create().texOffs(0, 0).addBox(-4f, -3.5f, -3.5f, 8f, 7f, 7f), PartPose.offsetAndRotation(0f, 18f, 0f, 0f, 0f, 0f));
        PartDefinition shellPart = r.addOrReplaceChild("shell",
                CubeListBuilder.create().texOffs(30, 0).addBox(-5f, -4.5f, -4.5f, 10f, 9f, 9f), PartPose.offsetAndRotation(0f, 18f, 0f, 0f, 0f, 0f));
        PartDefinition flameaPart = r.addOrReplaceChild("flamea",
                CubeListBuilder.create().texOffs(68, 0).addBox(-4.0f, -11f, 0f, 8f, 11f, 0f), PartPose.offsetAndRotation(0f, 14f, 0f, 0f, 0f, 0f));
        PartDefinition flameaxPart = flameaPart.addOrReplaceChild("flameax",
                CubeListBuilder.create().texOffs(84, 0).addBox(0f, -11f, -4.0f, 0f, 11f, 8f), PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition flamebPart = r.addOrReplaceChild("flameb",
                CubeListBuilder.create().texOffs(100, 0).addBox(-2.5f, -7f, 0f, 5f, 7f, 0f), PartPose.offsetAndRotation(-3.5f, 14f, 1.5f, 0f, 0f, 0f));
        PartDefinition flamebxPart = flamebPart.addOrReplaceChild("flamebx",
                CubeListBuilder.create().texOffs(110, 0).addBox(0f, -7f, -2.5f, 0f, 7f, 5f), PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition flamecPart = r.addOrReplaceChild("flamec",
                CubeListBuilder.create().texOffs(0, 19).addBox(-2.5f, -6f, 0f, 5f, 6f, 0f), PartPose.offsetAndRotation(3.5f, 14f, -1.5f, 0f, 0f, 0f));
        PartDefinition flamecxPart = flamecPart.addOrReplaceChild("flamecx",
                CubeListBuilder.create().texOffs(10, 19).addBox(0f, -6f, -2.5f, 0f, 6f, 5f), PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition flamedPart = r.addOrReplaceChild("flamed",
                CubeListBuilder.create().texOffs(20, 19).addBox(-1f, -1f, -1f, 2f, 2f, 2f), PartPose.offsetAndRotation(3f, 3f, 1f, 0f, 0.6f, 0.6f));
        PartDefinition sidelPart = r.addOrReplaceChild("sidel",
                CubeListBuilder.create().texOffs(28, 19).addBox(-2.0f, -6f, 0f, 4f, 6f, 0f), PartPose.offsetAndRotation(6f, 22f, 0f, 0f, 0f, 0f));
        PartDefinition sidelxPart = sidelPart.addOrReplaceChild("sidelx",
                CubeListBuilder.create().texOffs(36, 19).addBox(0f, -6f, -2.0f, 0f, 6f, 4f), PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition siderPart = r.addOrReplaceChild("sider",
                CubeListBuilder.create().texOffs(28, 19).addBox(-2.0f, -6f, 0f, 4f, 6f, 0f), PartPose.offsetAndRotation(-6f, 22f, 0f, 0f, 0f, 0f));
        PartDefinition siderxPart = siderPart.addOrReplaceChild("siderx",
                CubeListBuilder.create().texOffs(36, 19).addBox(0f, -6f, -2.0f, 0f, 6f, 4f), PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(m, 128, 128);
    }
}
