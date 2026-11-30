package com.furygolem.registry;

import com.furygolem.FuryGolemMod;
import net.minecraft.network.chat.Component;
import net.minecraft.ChatFormatting;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, FuryGolemMod.MOD_ID);

    public static final RegistryObject<Item> FURY_GOLEM_SPAWN_EGG = ITEMS.register("fury_golem_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.FURY_GOLEM, 0x1A0505, 0xFF2A00, new Item.Properties()));

    public static final RegistryObject<Item> FURY_CORE = ITEMS.register("fury_core",
            () -> new FuryCoreItem(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant()));

    /** Trophy dropped by the Fury Golem. */
    public static class FuryCoreItem extends Item {
        public FuryCoreItem(Properties properties) {
            super(properties);
        }

        @Override
        public boolean isFoil(ItemStack stack) {
            return true;
        }

        @Override
        public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
            tooltip.add(Component.translatable("item.furygolem.fury_core.desc").withStyle(ChatFormatting.DARK_RED));
        }
    }

    private ModItems() {
    }
}
