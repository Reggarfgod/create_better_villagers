package com.reggarf.mods.create_better_villagers.fabric;

import com.reggarf.mods.create_better_villagers.CreateBetterVillagers;
import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.createmod.catnip.config.ui.BaseConfigScreen;

public class CBVModMenuCompat implements ModMenuApi {

    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> new BaseConfigScreen(parent, CreateBetterVillagers.MODID);
    }
}
