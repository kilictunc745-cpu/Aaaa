package com.tnc.animals;

import com.tnc.animals.registry.ModEntities;
import com.tnc.animals.registry.ModItems;
import com.tnc.animals.registry.ModTabs;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(TncAnimals.MOD_ID)
public class TncAnimals {
    public static final String MOD_ID = "tncanimals";

    public TncAnimals() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModEntities.ENTITIES.register(bus);
        ModItems.ITEMS.register(bus);
        ModTabs.TABS.register(bus);
    }
}
