package com.reggarf.mods.create_better_villagers.fabric;

import com.reggarf.mods.create_better_villagers.CreateBetterVillagers;
import com.reggarf.mods.create_better_villagers.config.ModConfigs;
import fuzs.forgeconfigapiport.api.config.v2.ForgeConfigRegistry;
import fuzs.forgeconfigapiport.api.config.v2.ModConfigEvents;
import net.createmod.catnip.config.ConfigBase;
import net.minecraftforge.fml.config.ModConfig;

import java.util.Map;

public class ModConfigsFabric {

    public static void register() {
        ModConfigs.initCommon();
        for (Map.Entry<ModConfig.Type, ConfigBase> entry : ModConfigs.all().entrySet()) {
            ForgeConfigRegistry.INSTANCE.register(CreateBetterVillagers.MODID, entry.getKey(), entry.getValue().specification);
        }

        ModConfigEvents.loading(CreateBetterVillagers.MODID).register(config -> ModConfigs.onLoad(config.getSpec()));
        ModConfigEvents.reloading(CreateBetterVillagers.MODID).register(config -> ModConfigs.onReload(config.getSpec()));
    }
}
