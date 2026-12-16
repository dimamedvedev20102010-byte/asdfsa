package com.slaycommands.mod.command;

import com.mojang.brigadier.CommandDispatcher;
import com.slaycommands.mod.entity.HomelanderEntity;
import com.slaycommands.mod.entity.ModEntities;
import com.slaycommands.mod.event.TsunamiManager;
import com.slaycommands.mod.item.ModItems;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitlesAnimationPacket;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;

public class ModCommands {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        // 1) /5opka — 3s title "Пятерка.Слэй.Победа." + Golden Poop Statuette to all players!
        dispatcher.register(Commands.literal("5opka")
                .requires(src -> src.hasPermission(2))
                .executes(ctx -> {
                    MinecraftServer server = ctx.getSource().getServer();
                    Component title = Component.literal("Пятерка.Слэй.Победа.")
                            .withStyle(ChatFormatting.GOLD, ChatFormatting.BOLD);
                    Component subtitle = Component.literal("★ Статуэтка золотой какашки выдана! ★")
                            .withStyle(ChatFormatting.YELLOW);

                    for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                        // 5 + 50 + 5 = 60 ticks = ровно 3 секунды!
                        player.connection.send(new ClientboundSetTitlesAnimationPacket(5, 50, 5));
                        player.connection.send(new ClientboundSetTitleTextPacket(title));
                        player.connection.send(new ClientboundSetSubtitleTextPacket(subtitle));

                        ItemStack reward = new ItemStack(ModItems.GOLDEN_POOP_STATUETTE.get());
                        if (!player.getInventory().add(reward)) {
                            player.drop(reward, false);
                        }

                        ServerLevel lvl = player.serverLevel();
                        lvl.playSound(null, player.getX(), player.getY(), player.getZ(),
                                SoundEvents.UI_TOAST_CHALLENGE_COMPLETE, SoundSource.MASTER, 1.0F, 1.1F);
                        lvl.sendParticles(ParticleTypes.TOTEM_OF_UNDYING,
                                player.getX(), player.getY() + 1.5D, player.getZ(),
                                35, 0.8D, 0.8D, 0.8D, 0.2D);
                    }
                    return 1;
                }));

        // 2) /tsunami — 5s fake flooding effect (bubbles, splashes, water tint) without real water!
        dispatcher.register(Commands.literal("tsunami")
                .requires(src -> src.hasPermission(2))
                .executes(ctx -> {
                    MinecraftServer server = ctx.getSource().getServer();
                    TsunamiManager.start(server);
                    server.getPlayerList().broadcastSystemMessage(
                            Component.literal("🌊 [ЦУНАМИ] Мир накрыла волна! (5 секунд)")
                                    .withStyle(ChatFormatting.AQUA, ChatFormatting.BOLD), false);
                    return 1;
                }));

        // 3) /homelander — Giant Homelander flies in for 5 seconds and disappears!
        dispatcher.register(Commands.literal("homelander")
                .requires(src -> src.hasPermission(2))
                .executes(ctx -> {
                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                    ServerLevel level = player.serverLevel();

                    float rad = player.getYRot() * ((float) Math.PI / 180.0F);
                    double fx = -Mth.sin(rad);
                    double fz = Mth.cos(rad);

                    double targetX = player.getX() + fx * 6.5D;
                    double targetY = player.getY() + 1.5D;
                    double targetZ = player.getZ() + fz * 6.5D;

                    HomelanderEntity homelander = ModEntities.HOMELANDER.get().create(level);
                    if (homelander != null) {
                        // Start high in the sky and swoop down facing the player!
                        float facePlayerYaw = Mth.wrapDegrees(player.getYRot() + 180.0F);
                        homelander.setPos(targetX, targetY + 14.0D, targetZ);
                        homelander.setHoverTarget(targetX, targetY, targetZ, facePlayerYaw);
                        level.addFreshEntity(homelander);

                        level.playSound(null, targetX, targetY, targetZ,
                                SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.HOSTILE, 1.5F, 0.9F);
                        level.getServer().getPlayerList().broadcastSystemMessage(
                                Component.literal("⚡ [HOMELANDER] Я могу делать всё, что захочу!")
                                        .withStyle(ChatFormatting.RED, ChatFormatting.BOLD), false);
                    }
                    return 1;
                }));
    }
}
