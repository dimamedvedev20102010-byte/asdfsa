package com.slaycommands.mod.entity;

import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkHooks;
import org.joml.Vector3f;

public class HomelanderEntity extends Entity {
    private static final DustParticleOptions LASER_RED =
            new DustParticleOptions(new Vector3f(1.0F, 0.08F, 0.08F), 1.6F);
    private static final DustParticleOptions GOLD_BURST =
            new DustParticleOptions(new Vector3f(1.0F, 0.82F, 0.16F), 1.5F);
    private static final DustParticleOptions BLUE_BURST =
            new DustParticleOptions(new Vector3f(0.12F, 0.30F, 0.85F), 1.5F);

    private double hoverX;
    private double hoverY;
    private double hoverZ;
    private int lifeTicks = 0;

    public HomelanderEntity(EntityType<? extends HomelanderEntity> type, Level level) {
        super(type, level);
        this.noPhysics = true;
        this.setNoGravity(true);
        if (!level.isClientSide) {
            this.setCustomName(Component.literal("⚡ HOMELANDER ⚡").withStyle(ChatFormatting.RED, ChatFormatting.BOLD));
            this.setCustomNameVisible(true);
        }
    }

    public void setHoverTarget(double x, double y, double z, float yaw) {
        this.hoverX = x;
        this.hoverY = y;
        this.hoverZ = z;
        this.setYRot(yaw);
        this.yRotO = yaw;
    }

    @Override
    protected void defineSynchedData() {
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        this.hoverX = tag.getDouble("HoverX");
        this.hoverY = tag.getDouble("HoverY");
        this.hoverZ = tag.getDouble("HoverZ");
        this.lifeTicks = tag.getInt("LifeTicks");
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.putDouble("HoverX", this.hoverX);
        tag.putDouble("HoverY", this.hoverY);
        tag.putDouble("HoverZ", this.hoverZ);
        tag.putInt("LifeTicks", this.lifeTicks);
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket(this);
    }

    @Override
    public void tick() {
        super.tick();
        lifeTicks++;

        if (this.level() instanceof ServerLevel serverLevel) {
            // 1. Swoop down fast during first 15 ticks
            if (lifeTicks <= 15) {
                double nx = Mth.lerp(0.25D, this.getX(), hoverX);
                double ny = Mth.lerp(0.25D, this.getY(), hoverY);
                double nz = Mth.lerp(0.25D, this.getZ(), hoverZ);
                this.setPos(nx, ny, nz);
                serverLevel.sendParticles(ParticleTypes.CLOUD, this.getX(), this.getY() + 1.0D, this.getZ(),
                        6, 0.7D, 0.5D, 0.7D, 0.08D);
            } else {
                // 2. Dramatic hover + red laser eyes beam!
                double bob = Math.sin(lifeTicks * 0.14D) * 0.2D;
                this.setPos(hoverX, hoverY + bob, hoverZ);

                if (lifeTicks == 20 || lifeTicks == 55) {
                    serverLevel.playSound(null, this.getX(), this.getY(), this.getZ(),
                            SoundEvents.BEACON_ACTIVATE, SoundSource.HOSTILE, 1.5F, 0.75F);
                }

                // Sweep glowing red laser beams from his eyes!
                if (lifeTicks >= 20 && lifeTicks <= 88 && lifeTicks % 2 == 0) {
                    float rad = this.getYRot() * ((float) Math.PI / 180.0F);
                    double fx = -Mth.sin(rad);
                    double fz = Mth.cos(rad);
                    Vec3 eyeBase = new Vec3(this.getX(), this.getY() + 3.85D, this.getZ());
                    double sweep = Math.sin(lifeTicks * 0.18D) * 0.25D;
                    Vec3 dir = new Vec3(fx + sweep * fz, -0.25D, fz - sweep * fx).normalize();

                    for (int i = 1; i <= 14; i++) {
                        Vec3 p = eyeBase.add(dir.scale(i * 0.75D));
                        serverLevel.sendParticles(LASER_RED, p.x, p.y, p.z, 2, 0.06D, 0.06D, 0.06D, 0.0D);
                    }
                }
            }

            // 3. Vanish after 5 seconds (100 ticks) with sonic boom flash!
            if (lifeTicks >= 100) {
                serverLevel.playSound(null, this.getX(), this.getY(), this.getZ(),
                        SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.HOSTILE, 1.4F, 1.25F);
                serverLevel.sendParticles(ParticleTypes.FLASH, this.getX(), this.getY() + 2.5D, this.getZ(), 3, 0.3D, 0.3D, 0.3D, 0.0D);
                serverLevel.sendParticles(LASER_RED, this.getX(), this.getY() + 2.5D, this.getZ(), 35, 1.2D, 1.5D, 1.2D, 0.15D);
                serverLevel.sendParticles(GOLD_BURST, this.getX(), this.getY() + 2.5D, this.getZ(), 30, 1.2D, 1.5D, 1.2D, 0.15D);
                serverLevel.sendParticles(BLUE_BURST, this.getX(), this.getY() + 2.5D, this.getZ(), 30, 1.2D, 1.5D, 1.2D, 0.15D);
                this.discard();
            }
        }
    }
}
