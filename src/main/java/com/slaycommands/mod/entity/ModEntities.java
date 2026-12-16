package com.slaycommands.mod.entity;

import com.slaycommands.mod.SlayCommandsMod;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, SlayCommandsMod.MOD_ID);

    public static final RegistryObject<EntityType<HomelanderEntity>> HOMELANDER =
            ENTITY_TYPES.register("homelander",
                    () -> EntityType.Builder.<HomelanderEntity>of(HomelanderEntity::new, MobCategory.MISC)
                            .sized(1.8F, 4.6F)
                            .clientTrackingRange(12)
                            .updateInterval(2)
                            .build("homelander"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
