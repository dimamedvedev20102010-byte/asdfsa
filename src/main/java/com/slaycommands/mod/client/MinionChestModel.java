package com.slaycommands.mod.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.slaycommands.mod.SlayCommandsMod;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;

public class MinionChestModel extends Model {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(new ResourceLocation(SlayCommandsMod.MOD_ID, "minion_chest"), "main");

    public final ModelPart bottom;
    public final ModelPart lid;

    public MinionChestModel(ModelPart root) {
        super(RenderType::entityCutout);
        this.bottom = root.getChild("bottom");
        this.lid = root.getChild("lid");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition part = mesh.getRoot();

        // Нижняя часть Миньона (комбинезон + улыбка)
        part.addOrReplaceChild("bottom",
                CubeListBuilder.create()
                        .texOffs(0, 24)
                        .addBox(-7.0F, 14.0F, -7.0F, 14.0F, 10.0F, 14.0F),
                PartPose.ZERO);

        // Крышка-голова Миньона (с очками, глазами и застёжкой — открывается на шарнире!)
        part.addOrReplaceChild("lid",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-7.0F, -5.0F, -14.0F, 14.0F, 5.0F, 14.0F)
                        .texOffs(0, 50)
                        .addBox(-2.0F, -1.5F, -14.7F, 4.0F, 2.0F, 1.0F),
                PartPose.offset(0.0F, 14.0F, 7.0F));

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight,
                               int packedOverlay, float red, float green, float blue, float alpha) {
        this.bottom.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
        this.lid.render(poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}
