package com.reggarf.mods.create_better_villagers.neoforge;

import com.reggarf.mods.create_better_villagers.CreateBetterVillagers;
import com.reggarf.mods.create_better_villagers.config.ModConfigs;
import net.createmod.catnip.config.ConfigBase;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.config.ModConfigEvent;

import java.util.Map;

@EventBusSubscriber(modid = CreateBetterVillagers.MODID)
public class ModConfigsNeoForge {

    public static void register(ModContainer container) {
        ModConfigs.initCommon();
        for (Map.Entry<ModConfig.Type, ConfigBase> entry : ModConfigs.all().entrySet()) {
            container.registerConfig(entry.getKey(), entry.getValue().specification);
        }
    }

    @SubscribeEvent
    public static void onLoad(ModConfigEvent.Loading event) {
        ModConfigs.onLoad(event.getConfig().getSpec());
    }

    @SubscribeEvent
    public static void onReload(ModConfigEvent.Reloading event) {
        ModConfigs.onReload(event.getConfig().getSpec());
    }
}
