package com.reggarf.mods.create_better_villagers.fabric;

import com.google.common.collect.ImmutableSet;
import com.reggarf.mods.create_better_villagers.CreateBetterVillagers;
import com.reggarf.mods.create_better_villagers.config.ModConfigs;
import com.simibubi.create.AllBlocks;
import net.fabricmc.fabric.api.event.registry.RegistryEntryAddedCallback;
import net.fabricmc.fabric.api.object.builder.v1.world.poi.PointOfInterestHelper;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.npc.VillagerProfession;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import java.util.function.Predicate;

public class ModVillagersFabric {

    public static VillagerProfession ANDESITE_WORKER;
    public static VillagerProfession BRASSWORKER;
    public static VillagerProfession COPPERWORKER;
    public static VillagerProfession MINER;

    private static final Map<ResourceLocation, ResourceLocation> PENDING_POIS = new HashMap<>();
    private static boolean poiCallbackRegistered = false;

    public static void register() {
        ResourceKey<PoiType> andesitePoiKey = registerPoi("andesite_worker_poi", AllBlocks.BASIN.getId());
        ResourceKey<PoiType> brassPoiKey = registerPoi("brassworker_poi", AllBlocks.ROTATION_SPEED_CONTROLLER.getId());
        ResourceKey<PoiType> copperPoiKey = registerPoi("copperworker_poi", AllBlocks.STEAM_ENGINE.getId());
        ResourceKey<PoiType> minerPoiKey = registerPoi("miner_poi", AllBlocks.MECHANICAL_ARM.getId());

        ANDESITE_WORKER = registerProfession("andesite_worker", andesitePoiKey,
                () -> ModConfigs.common().enableAndesiteWorker.get());
        BRASSWORKER = registerProfession("brassworker", brassPoiKey,
                () -> ModConfigs.common().enableBrassworker.get());
        COPPERWORKER = registerProfession("copperworker", copperPoiKey,
                () -> ModConfigs.common().enableCopperworker.get());
        MINER = registerProfession("miner", minerPoiKey,
                () -> ModConfigs.common().enableMiner.get());
    }

    // Fabric mod initializers have no guaranteed ordering with Create, so defer POI registration until Create's block exists.
    private static ResourceKey<PoiType> registerPoi(String name, ResourceLocation blockId) {
        ResourceLocation poiId = new ResourceLocation(CreateBetterVillagers.MODID, name);
        if (BuiltInRegistries.BLOCK.containsKey(blockId)) {
            PointOfInterestHelper.register(poiId, 1, 1, BuiltInRegistries.BLOCK.get(blockId));
        } else {
            PENDING_POIS.put(blockId, poiId);
            if (!poiCallbackRegistered) {
                poiCallbackRegistered = true;
                RegistryEntryAddedCallback.event(BuiltInRegistries.BLOCK).register((rawId, id, block) -> {
                    ResourceLocation pendingPoi = PENDING_POIS.remove(id);
                    if (pendingPoi != null) {
                        PointOfInterestHelper.register(pendingPoi, 1, 1, block);
                    }
                });
            }
        }
        return ResourceKey.create(Registries.POINT_OF_INTEREST_TYPE, poiId);
    }

    private static VillagerProfession registerProfession(String name, ResourceKey<PoiType> poiKey, BooleanSupplier enabled) {
        Predicate<Holder<PoiType>> jobSitePredicate = holder -> enabled.getAsBoolean() && holder.is(poiKey);
        return Registry.register(
                BuiltInRegistries.VILLAGER_PROFESSION,
                new ResourceLocation(CreateBetterVillagers.MODID, name),
                new VillagerProfession(name, jobSitePredicate, jobSitePredicate,
                        ImmutableSet.of(), ImmutableSet.of(), SoundEvents.VILLAGER_WORK_ARMORER)
        );
    }
}
