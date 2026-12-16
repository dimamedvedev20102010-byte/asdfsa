package com.slaycommands.mod;

import com.slaycommands.mod.block.ModBlockEntities;
import com.slaycommands.mod.block.ModBlocks;
import com.slaycommands.mod.entity.ModEntities;
import com.slaycommands.mod.item.ModCreativeTabs;
import com.slaycommands.mod.item.ModItems;
import com.slaycommands.mod.network.SlayCmdNetwork;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(SlayCommandsMod.MOD_ID)
public class SlayCommandsMod {
    public static final String MOD_ID = "slaycommands";

    public SlayCommandsMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModBlocks.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModItems.register(modEventBus);
        ModEntities.register(modEventBus);
        ModCreativeTabs.register(modEventBus);

        modEventBus.addListener(this::commonSetup);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(SlayCmdNetwork::register);
    }
}
