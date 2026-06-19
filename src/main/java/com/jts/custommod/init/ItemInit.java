package com.jts.custommod.init;

import com.jts.custommod.CustomMod;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tiers;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ItemInit {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, CustomMod.MOD_ID);

    public static final RegistryObject<Item> CUSTOM_INGOT = ITEMS.register("custom_ingot",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> CUSTOM_PICKAXE = ITEMS.register("custom_pickaxe",
            () -> new com.jts.custommod.item.CustomPickaxeItem(Tiers.DIAMOND, 1, -2.8f, new Item.Properties()));

    public static final RegistryObject<Item> CUSTOM_ORE_ITEM = ITEMS.register("custom_ore",
            () -> new BlockItem(BlockInit.CUSTOM_ORE.get(), new Item.Properties()));
}
