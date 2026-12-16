package com.slaycommands.mod.block;

import com.slaycommands.mod.SlayCommandsMod;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, SlayCommandsMod.MOD_ID);

    public static final RegistryObject<BlockEntityType<MinionChestBlockEntity>> MINION_CHEST =
            BLOCK_ENTITIES.register("minion_chest",
                    () -> BlockEntityType.Builder.of(MinionChestBlockEntity::new, ModBlocks.MINION_CHEST.get())
                            .build(null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
