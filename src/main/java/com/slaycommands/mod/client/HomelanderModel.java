package com.slaycommands.mod.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.slaycommands.mod.SlayCommandsMod;
import com.slaycommands.mod.entity.HomelanderEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class HomelanderModel extends EntityModel<HomelanderEntity> {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(new ResourceLocation(SlayCommandsMod.MOD_ID, "homelander"), "main");

    private final ModelPart root;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart cape;

    public HomelanderModel(ModelPart root) {
        this.root = root;
        this.rightArm = root.getChild("right_arm");
        this.leftArm = root.getChild("left_arm");
        this.cape = root.getChild("cape");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition part = mesh.getRoot();

        part.addOrReplaceChild("head",
                CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F),
                PartPose.ZERO);

        part.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(0, 16).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F),
                PartPose.ZERO);

        part.addOrReplaceChild("right_arm",
                CubeListBuilder.create().texOffs(24, 16).addBox(-4.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F),
                PartPose.offset(-4.0F, 2.0F, 0.0F));

        part.addOrReplaceChild("left_arm",
                CubeListBuilder.create().texOffs(40, 16).addBox(0.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F),
                PartPose.offset(4.0F, 2.0F, 0.0F));

        part.addOrReplaceChild("right_leg",
                CubeListBuilder.create().texOffs(0, 34).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F),
                PartPose.offset(-2.0F, 12.0F, 0.0F));

        part.addOrReplaceChild("left_leg",
                CubeListBuilder.create().texOffs(16, 34).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F),
                PartPose.offset(2.0F, 12.0F, 0.0F));

        part.addOrReplaceChild("cape",
                CubeListBuilder.create().texOffs(32, 34).addBox(-6.0F, 0.0F, 0.0F, 12.0F, 22.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 0.5F, 2.2F, 0.35F, 0.0F, 0.0F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(HomelanderEntity entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
        // Пафосная парящая поза с развивающимся плащом
        this.cape.xRot = 0.35F + Mth.sin(ageInTicks * 0.25F) * 0.18F;
        this.rightArm.zRot = 0.25F + Mth.cos(ageInTicks * 0.12F) * 0.08F;
        this.leftArm.zRot = -0.25F - Mth.cos(ageInTicks * 0.12F) * 0.08F;
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight,
                               int packedOverlay, float red, float green, float blue, float alpha) {
        this.root.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
