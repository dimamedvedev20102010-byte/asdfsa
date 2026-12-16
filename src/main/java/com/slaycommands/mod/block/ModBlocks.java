package com.slaycommands.mod.block;

import com.slaycommands.mod.SlayCommandsMod;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, SlayCommandsMod.MOD_ID);

    public static final RegistryObject<Block> GOLDEN_POOP_STATUETTE = BLOCKS.register("golden_poop_statuette",
            () -> new GoldenPoopStatuetteBlock(BlockBehaviour.Properties.of()
                    .strength(2.0F, 6.0F).sound(SoundType.METAL).noOcclusion().lightLevel(s -> 10)));

    public static final RegistryObject<Block> MINION_CHEST = BLOCKS.register("minion_chest",
            () -> new MinionChestBlock(BlockBehaviour.Properties.of()
                    .strength(2.5F, 6.0F).sound(SoundType.WOOD).noOcclusion()));

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
