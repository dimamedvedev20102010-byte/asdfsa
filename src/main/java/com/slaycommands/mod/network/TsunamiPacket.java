package com.slaycommands.mod.network;

import com.slaycommands.mod.client.ClientTsunamiState;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class TsunamiPacket {
    public final int durationTicks;

    public TsunamiPacket(int durationTicks) {
        this.durationTicks = durationTicks;
    }

    public static void encode(TsunamiPacket msg, FriendlyByteBuf buf) {
        buf.writeInt(msg.durationTicks);
    }

    public static TsunamiPacket decode(FriendlyByteBuf buf) {
        return new TsunamiPacket(buf.readInt());
    }

    public static void handle(TsunamiPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() ->
                DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> ClientTsunamiState.start(msg.durationTicks))
        );
        ctx.get().setPacketHandled(true);
    }
}
