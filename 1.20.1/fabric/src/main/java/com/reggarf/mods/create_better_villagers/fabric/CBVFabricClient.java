package com.reggarf.mods.create_better_villagers.fabric;

import com.reggarf.mods.create_better_villagers.CreateBetterVillagers;
import com.reggarf.mods.create_better_villagers.api.MessagePlugin;
import com.reggarf.mods.create_better_villagers.api.WelcomePlugin;
import com.reggarf.mods.create_better_villagers.config.ModConfigs;
import net.createmod.catnip.config.ui.BaseConfigScreen;
import net.fabricmc.api.ClientModInitializer;

public class CBVFabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        BaseConfigScreen.setDefaultActionFor(
                CreateBetterVillagers.MODID,
                base -> base.withSpecs(null, ModConfigs.common().specification, null)
        );
        MessagePlugin.register();
        WelcomePlugin.register();
    }
}
