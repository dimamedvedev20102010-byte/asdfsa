package com.slaycommands.mod.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.slaycommands.mod.SlayCommandsMod;
import com.slaycommands.mod.block.MinionChestBlock;
import com.slaycommands.mod.block.MinionChestBlockEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.BlockState;

public class MinionChestRenderer implements BlockEntityRenderer<MinionChestBlockEntity> {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation(SlayCommandsMod.MOD_ID, "textures/entity/minion_chest.png");

    private final MinionChestModel model;

    public MinionChestRenderer(BlockEntityRendererProvider.Context context) {
        this.model = new MinionChestModel(context.bakeLayer(MinionChestModel.LAYER_LOCATION));
    }

    @Override
    public void render(MinionChestBlockEntity blockEntity, float partialTick, PoseStack poseStack,
                       MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        BlockState state = blockEntity.getBlockState();
        Direction facing = state.hasProperty(MinionChestBlock.FACING)
                ? state.getValue(MinionChestBlock.FACING)
                : Direction.NORTH;

        poseStack.pushPose();
        poseStack.translate(0.5D, 1.5D, 0.5D);
        poseStack.mulPose(Axis.YP.rotationDegrees(-facing.toYRot() + 180.0F));
        poseStack.scale(-1.0F, -1.0F, 1.0F);

        // Плавная анимация открытия крышки (кубическая интерполяция как у сундука)
        float open = blockEntity.getOpenNess(partialTick);
        open = 1.0F - open;
        open = 1.0F - open * open * open;
        this.model.lid.xRot = -(open * ((float) Math.PI / 2.0F));

        VertexConsumer consumer = bufferSource.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));
        this.model.renderToBuffer(poseStack, consumer, packedLight, packedOverlay,
                1.0F, 1.0F, 1.0F, 1.0F);

        poseStack.popPose();
    }
}
