package com.reggarf.mods.create_better_villagers.api;

import com.reggarf.mods.better_lib.popup.api.PopupTheme;
import com.reggarf.mods.better_lib.popup.api.WelcomePopupButton;
import com.reggarf.mods.better_lib.popup.api.WelcomePopupData;
import com.reggarf.mods.better_lib.popup.api.WelcomePopupPlugin;
import com.reggarf.mods.better_lib.popup.api.WelcomePopupPlugins;
import com.reggarf.mods.create_better_villagers.CreateBetterVillagers;
import com.reggarf.mods.create_better_villagers.config.ModConfigs;

public class WelcomePlugin implements WelcomePopupPlugin {

    @Override
    public String getModId() {
        return CreateBetterVillagers.MODID;
    }

    @Override
    public String getModName() {
        return CreateBetterVillagers.NAME;
    }

    @Override
    public boolean enabled() {
        return ModConfigs.common() != null && ModConfigs.common().enableWelcomePopup.get();
    }

    @Override
    public int getAccentColor() {
        return 0xFFF7C742;
    }

    @Override
    public PopupTheme getTheme() {
        return PopupTheme.MODERN;
    }

    @Override
    public WelcomePopupData getPopupData() {
        return WelcomePopupData.builder()
                .title(CreateBetterVillagers.NAME)
                .subtitle("CREATE VILLAGER PROFESSIONS & TRADES")
                .theme(PopupTheme.MODERN)
                .accentColor(0xFFF7C742)
                .addText("Thank you for using Create: Better Villagers! Recent updates improve trade balance, Create config support, and villager stability.", 0xFFFFFF)
                .addText("Need help, found a bug, or have a suggestion? Use command !report or the links below to get support and stay updated:", 0xCCCCCC)
                .addBlankLine()
                .highlightBox("ZAP-HOSTING CODE", "Reggarf-1047", "20% OFF", "Click to copy promo code")
                .addButton(WelcomePopupButton.discord("https://discord.gg/kb6BntpcYq"))
                .addButton(WelcomePopupButton.reportBug("https://github.com/Reggarfgod/create_better_villagers/issues"))
                .addButton(WelcomePopupButton.secondary("ZAP-Hosting", "https://zap-hosting.com/reggarf", "Support Reggarf (20% off)"))
                .addButton(WelcomePopupButton.secondary("CurseForge", "https://www.curseforge.com/minecraft/mc-mods/create-better-villager", "Config & Updates"))
                .build();
    }

    public static void register() {
        WelcomePopupPlugins.register(new WelcomePlugin());
    }
}
