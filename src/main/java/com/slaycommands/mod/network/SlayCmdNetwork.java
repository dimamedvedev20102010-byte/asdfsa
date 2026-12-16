package com.slaycommands.mod.network;

import com.slaycommands.mod.SlayCommandsMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

public class SlayCmdNetwork {
    private static final String PROTOCOL = "1";
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(SlayCommandsMod.MOD_ID, "main"),
            () -> PROTOCOL,
            PROTOCOL::equals,
            PROTOCOL::equals
    );

    public static void register() {
        CHANNEL.messageBuilder(TsunamiPacket.class, 0, NetworkDirection.PLAY_TO_CLIENT)
                .encoder(TsunamiPacket::encode)
                .decoder(TsunamiPacket::decode)
                .consumerMainThread(TsunamiPacket::handle)
                .add();
    }

    public static void sendToAll(TsunamiPacket packet) {
        CHANNEL.send(PacketDistributor.ALL.noArg(), packet);
    }
}
