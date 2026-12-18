package com.reggarf.mods.create_better_villagers.fabric;

import com.reggarf.mods.create_better_villagers.CreateBetterVillagers;
import net.fabricmc.api.ModInitializer;

public class CreateBetterVillagersFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        ModConfigsFabric.register();
        ModVillagersFabric.register();
        ModTradesFabric.register();

        CreateBetterVillagers.LOGGER.info("Hello 1.20.1 Fabric Create!");
    }
}
