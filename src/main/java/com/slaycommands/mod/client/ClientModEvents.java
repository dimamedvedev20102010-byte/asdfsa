package com.slaycommands.mod.client;

import com.slaycommands.mod.SlayCommandsMod;
import com.slaycommands.mod.block.ModBlockEntities;
import com.slaycommands.mod.entity.ModEntities;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = SlayCommandsMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModEvents {
    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(MinionChestModel.LAYER_LOCATION, MinionChestModel::createBodyLayer);
        event.registerLayerDefinition(HomelanderModel.LAYER_LOCATION, HomelanderModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ModBlockEntities.MINION_CHEST.get(), MinionChestRenderer::new);
        event.registerEntityRenderer(ModEntities.HOMELANDER.get(), HomelanderRenderer::new);
    }

    @SubscribeEvent
    public static void registerOverlays(RegisterGuiOverlaysEvent event) {
        event.registerAboveAll("tsunami_water_overlay", (gui, guiGraphics, partialTick, width, height) -> {
            if (ClientTsunamiState.ticksRemaining <= 0) return;

            // Полупрозрачный водный эффект затопления экрана без настоящей воды
            float fade = Math.min(1.0F, ClientTsunamiState.ticksRemaining / 20.0F);
            int alpha = (int) (0x66 * fade);
            int waterColor = (alpha << 24) | 0x0A5EC8;
            guiGraphics.fill(0, 0, width, height, waterColor);

            // Анимированная линия волны сверху
            int waveOffset = (int) (Math.sin(ClientTsunamiState.ticksRemaining * 0.25D) * 6.0D);
            int foamAlpha = (int) (0x99 * fade);
            guiGraphics.fill(0, Math.max(0, 8 + waveOffset), width, 14 + waveOffset, (foamAlpha << 24) | 0x8CE6FF);

            Font font = Minecraft.getInstance().font;
            guiGraphics.drawCenteredString(font, "🌊 ЦУНАМИ! 🌊", width / 2, 24, 0xA8F0FF);
        });
    }
}
