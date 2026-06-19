package com.jts.custommod;

import com.jts.custommod.init.BlockInit;
import com.jts.custommod.init.ItemInit;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(CustomMod.MOD_ID)
public class CustomMod {
    public static final String MOD_ID = "custommod";

    public CustomMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();

        ItemInit.ITEMS.register(bus);
        BlockInit.BLOCKS.register(bus);
        com.jts.custommod.init.CreativeTabInit.TABS.register(bus);
    }
}
