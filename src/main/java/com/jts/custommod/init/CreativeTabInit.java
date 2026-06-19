package com.jts.custommod.init;

import com.jts.custommod.CustomMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class CreativeTabInit {
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CustomMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> CUSTOM_TAB = TABS.register("custom_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.custom_tab"))
                    .icon(() -> new ItemStack(ItemInit.CUSTOM_INGOT.get()))
                    .displayItems((displayParameters, output) -> {
                        output.accept(ItemInit.CUSTOM_INGOT.get());
                        output.accept(ItemInit.CUSTOM_PICKAXE.get());
                        output.accept(BlockInit.CUSTOM_ORE.get());
                    })
                    .build());
}
