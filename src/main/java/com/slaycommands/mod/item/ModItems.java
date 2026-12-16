package com.slaycommands.mod.item;

import com.slaycommands.mod.SlayCommandsMod;
import com.slaycommands.mod.block.ModBlocks;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import javax.annotation.Nullable;
import java.util.List;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, SlayCommandsMod.MOD_ID);

    public static final RegistryObject<Item> GOLDEN_POOP_STATUETTE = ITEMS.register("golden_poop_statuette",
            () -> new BlockItem(ModBlocks.GOLDEN_POOP_STATUETTE.get(),
                    new Item.Properties().stacksTo(16).rarity(Rarity.EPIC)) {
                @Override
                public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.slaycommands.golden_poop").withStyle(ChatFormatting.GOLD, ChatFormatting.BOLD));
                    super.appendHoverText(stack, level, tooltip, flag);
                }
            });

    public static final RegistryObject<Item> MINION_CHEST = ITEMS.register("minion_chest",
            () -> new BlockItem(ModBlocks.MINION_CHEST.get(),
                    new Item.Properties().stacksTo(64).rarity(Rarity.RARE)) {
                @Override
                public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
                    tooltip.add(Component.translatable("tooltip.slaycommands.minion_chest").withStyle(ChatFormatting.YELLOW));
                    super.appendHoverText(stack, level, tooltip, flag);
                }
            });

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
