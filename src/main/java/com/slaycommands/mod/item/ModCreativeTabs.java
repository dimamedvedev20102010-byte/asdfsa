package com.slaycommands.mod.item;

import com.slaycommands.mod.SlayCommandsMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SlayCommandsMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> TAB = CREATIVE_MODE_TABS.register("slaycommands_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.MINION_CHEST.get()))
                    .title(Component.translatable("creativetab.slaycommands_tab"))
                    .displayItems((params, output) -> {
                        output.accept(ModItems.MINION_CHEST.get());
                        output.accept(ModItems.GOLDEN_POOP_STATUETTE.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
