package com.reggarf.mods.create_better_villagers.config;

import net.createmod.catnip.config.ConfigBase;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.config.ModConfig;
import org.apache.commons.lang3.tuple.Pair;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Supplier;

public class ModConfigs {

    private static final Map<ModConfig.Type, ConfigBase> CONFIGS = new EnumMap<>(ModConfig.Type.class);

    private static CBVCommon common;

    public static CBVCommon common() {
        return common;
    }

    public static ConfigBase byType(ModConfig.Type type) {
        return CONFIGS.get(type);
    }

    public static Map<ModConfig.Type, ConfigBase> all() {
        return CONFIGS;
    }

    public static <T extends ConfigBase> T registerSpec(Supplier<T> factory, ModConfig.Type side) {
        Pair<T, ForgeConfigSpec> specPair = new ForgeConfigSpec.Builder().configure(builder -> {
            T config = factory.get();
            config.registerAll(builder);
            return config;
        });

        T config = specPair.getLeft();
        config.specification = specPair.getRight();
        CONFIGS.put(side, config);
        return config;
    }

    public static void initCommon() {
        if (common == null) {
            common = registerSpec(CBVCommon::new, ModConfig.Type.COMMON);
        }
    }

    public static void onLoad(Object spec) {
        for (ConfigBase config : CONFIGS.values()) {
            if (config.specification == spec) {
                config.onLoad();
            }
        }
    }

    public static void onReload(Object spec) {
        for (ConfigBase config : CONFIGS.values()) {
            if (config.specification == spec) {
                config.onReload();
            }
        }
    }
}
