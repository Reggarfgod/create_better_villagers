package com.reggarf.mods.create_better_villagers.forge;

import com.reggarf.mods.create_better_villagers.CreateBetterVillagers;
import com.reggarf.mods.create_better_villagers.config.ModConfigs;
import net.createmod.catnip.config.ConfigBase;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.config.ModConfigEvent;

import java.util.Map;

@Mod.EventBusSubscriber(modid = CreateBetterVillagers.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModConfigsForge {

    public static void register() {
        ModConfigs.initCommon();
        ModLoadingContext context = ModLoadingContext.get();
        for (Map.Entry<ModConfig.Type, ConfigBase> entry : ModConfigs.all().entrySet()) {
            context.registerConfig(entry.getKey(), entry.getValue().specification);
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
