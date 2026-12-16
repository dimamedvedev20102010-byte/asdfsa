package com.slaycommands.mod.event;

import com.slaycommands.mod.network.SlayCmdNetwork;
import com.slaycommands.mod.network.TsunamiPacket;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import org.joml.Vector3f;

public class TsunamiManager {
    private static final DustParticleOptions WATER_BLUE =
            new DustParticleOptions(new Vector3f(0.10F, 0.55F, 0.95F), 1.8F);
    private static final DustParticleOptions FOAM_CYAN =
            new DustParticleOptions(new Vector3f(0.55F, 0.90F, 1.0F), 1.4F);

    private static int ticksRemaining = 0;

    public static void start(MinecraftServer server) {
        ticksRemaining = 100; // 5 seconds
        SlayCmdNetwork.sendToAll(new TsunamiPacket(100));

        for (ServerPlayer p : server.getPlayerList().getPlayers()) {
            p.serverLevel().playSound(null, p.getX(), p.getY(), p.getZ(),
                    SoundEvents.AMBIENT_UNDERWATER_ENTER, SoundSource.WEATHER, 1.4F, 0.9F);
            p.serverLevel().playSound(null, p.getX(), p.getY(), p.getZ(),
                    SoundEvents.GENERIC_SPLASH, SoundSource.WEATHER, 1.3F, 0.75F);
            p.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 100, 0, false, false, true));
        }
    }

    public static void tick(MinecraftServer server) {
        if (ticksRemaining <= 0) return;
        ticksRemaining--;

        for (ServerPlayer p : server.getPlayerList().getPlayers()) {
            ServerLevel level = p.serverLevel();
            // Lots of bubbles, splashes, and water particles without any real water blocks!
            if (ticksRemaining % 2 == 0) {
                for (int i = 0; i < 10; i++) {
                    double rx = p.getX() + (level.random.nextDouble() - 0.5D) * 7.0D;
                    double ry = p.getY() + level.random.nextDouble() * 3.8D;
                    double rz = p.getZ() + (level.random.nextDouble() - 0.5D) * 7.0D;
                    level.sendParticles(ParticleTypes.BUBBLE_POP, rx, ry, rz, 2, 0.2D, 0.25D, 0.2D, 0.05D);
                    level.sendParticles(ParticleTypes.SPLASH, rx, ry, rz, 3, 0.3D, 0.3D, 0.3D, 0.1D);
                    level.sendParticles(i % 2 == 0 ? WATER_BLUE : FOAM_CYAN, rx, ry, rz, 1, 0.25D, 0.25D, 0.25D, 0.04D);
                }
                level.sendParticles(ParticleTypes.FALLING_WATER,
                        p.getX(), p.getY() + 3.2D, p.getZ(),
                        12, 3.0D, 0.5D, 3.0D, 0.1D);
            }

            if (ticksRemaining % 20 == 0 && ticksRemaining > 0) {
                level.playSound(null, p.getX(), p.getY(), p.getZ(),
                        SoundEvents.BUBBLE_COLUMN_UPWARDS_AMBIENT, SoundSource.WEATHER, 1.2F, 1.0F);
                level.playSound(null, p.getX(), p.getY(), p.getZ(),
                        SoundEvents.GENERIC_SPLASH, SoundSource.WEATHER, 0.85F, 0.85F + level.random.nextFloat() * 0.3F);
            }

            if (ticksRemaining == 0) {
                level.playSound(null, p.getX(), p.getY(), p.getZ(),
                        SoundEvents.AMBIENT_UNDERWATER_EXIT, SoundSource.WEATHER, 1.2F, 1.0F);
            }
        }
    }
}
