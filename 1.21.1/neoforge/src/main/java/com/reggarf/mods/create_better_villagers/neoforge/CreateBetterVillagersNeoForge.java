package com.reggarf.mods.create_better_villagers.neoforge;

import com.reggarf.mods.create_better_villagers.CreateBetterVillagers;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;

@Mod(CreateBetterVillagers.MODID)
public class CreateBetterVillagersNeoForge {

    public CreateBetterVillagersNeoForge(IEventBus modEventBus, ModContainer modContainer) {
        ModConfigsNeoForge.register(modContainer);
        ModVillagersNeoForge.register(modEventBus);

        if (FMLEnvironment.dist.isClient()) {
            CBVClientNeoForge.init(modEventBus, modContainer);
        }

        CreateBetterVillagers.LOGGER.info("Hello 1.21.1 Create!");
    }
}
