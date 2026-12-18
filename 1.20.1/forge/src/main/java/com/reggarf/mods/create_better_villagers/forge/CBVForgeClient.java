package com.reggarf.mods.create_better_villagers.forge;

import com.reggarf.mods.create_better_villagers.CreateBetterVillagers;
import com.reggarf.mods.create_better_villagers.api.MessagePlugin;
import com.reggarf.mods.create_better_villagers.api.WelcomePlugin;
import com.reggarf.mods.create_better_villagers.config.ModConfigs;
import net.createmod.catnip.config.ui.BaseConfigScreen;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModContainer;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

public class CBVForgeClient {

    public static void init(IEventBus modEventBus) {
        ModContainer modContainer = ModList.get()
                .getModContainerById(CreateBetterVillagers.MODID)
                .orElseThrow(() -> new IllegalStateException("Missing mod container for " + CreateBetterVillagers.MODID));

        modContainer.registerExtensionPoint(
                ConfigScreenHandler.ConfigScreenFactory.class,
                () -> new ConfigScreenHandler.ConfigScreenFactory(
                        (mc, previousScreen) -> new BaseConfigScreen(previousScreen, CreateBetterVillagers.MODID)
                )
        );
        MessagePlugin.register();
        WelcomePlugin.register();
        modEventBus.addListener(CBVForgeClient::onClientSetup);
    }

    private static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> BaseConfigScreen.setDefaultActionFor(
                CreateBetterVillagers.MODID,
                base -> base.withSpecs(null, ModConfigs.common().specification, null)
        ));
    }
}
