package com.slaycommands.mod.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.slaycommands.mod.SlayCommandsMod;
import com.slaycommands.mod.entity.HomelanderEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

public class HomelanderRenderer extends EntityRenderer<HomelanderEntity> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(SlayCommandsMod.MOD_ID, "textures/entity/homelander.png");

    private final HomelanderModel model;

    public HomelanderRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new HomelanderModel(context.bakeLayer(HomelanderModel.LAYER_LOCATION));
        this.shadowRadius = 1.2F;
    }

    @Override
    public void render(HomelanderEntity entity, float entityYaw, float partialTick,
                       PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - entityYaw));
        // Большой размер (2.4x от обычного игрока!)
        poseStack.scale(-2.4F, -2.4F, 2.4F);
        poseStack.translate(0.0F, -1.501F, 0.0F);

        this.model.setupAnim(entity, 0.0F, 0.0F, entity.tickCount + partialTick, 0.0F, 0.0F);
        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));
        this.model.renderToBuffer(poseStack, consumer, 15728880, OverlayTexture.NO_OVERLAY,
                1.0F, 1.0F, 1.0F, 1.0F);

        poseStack.popPose();
        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(HomelanderEntity entity) {
        return TEXTURE;
    }
}
