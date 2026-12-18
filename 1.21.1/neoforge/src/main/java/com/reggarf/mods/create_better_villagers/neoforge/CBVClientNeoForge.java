package com.reggarf.mods.create_better_villagers.neoforge;

import com.reggarf.mods.create_better_villagers.CreateBetterVillagers;
import com.reggarf.mods.create_better_villagers.api.MessagePlugin;
import com.reggarf.mods.create_better_villagers.api.WelcomePlugin;
import com.reggarf.mods.create_better_villagers.config.ModConfigs;
import net.createmod.catnip.config.ui.BaseConfigScreen;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

public class CBVClientNeoForge {

    public static void init(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerExtensionPoint(
                IConfigScreenFactory.class,
                (container, previous) -> new BaseConfigScreen(previous, CreateBetterVillagers.MODID)
        );
        MessagePlugin.register();
        WelcomePlugin.register();
        modEventBus.addListener(CBVClientNeoForge::onClientSetup);
    }

    private static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> BaseConfigScreen.setDefaultActionFor(
                CreateBetterVillagers.MODID,
                base -> base.withSpecs(null, ModConfigs.common().specification, null)
        ));
    }
}
