package com.reggarf.mods.create_better_villagers.forge;

import com.google.common.collect.ImmutableSet;
import com.reggarf.mods.create_better_villagers.CreateBetterVillagers;
import com.reggarf.mods.create_better_villagers.config.ModConfigs;
import com.simibubi.create.AllBlocks;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.BooleanSupplier;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class ModVillagersForge {
    public static final DeferredRegister<PoiType> POI_TYPES =
            DeferredRegister.create(ForgeRegistries.POI_TYPES, CreateBetterVillagers.MODID);
    public static final DeferredRegister<VillagerProfession> VILLAGER_PROFESSIONS =
            DeferredRegister.create(ForgeRegistries.VILLAGER_PROFESSIONS, CreateBetterVillagers.MODID);

    public static RegistryObject<PoiType> ANDESITE_WORKER_POI;
    public static RegistryObject<VillagerProfession> ANDESITE_WORKER;

    public static RegistryObject<PoiType> BRASSWORKER_POI;
    public static RegistryObject<VillagerProfession> BRASSWORKER;

    public static RegistryObject<PoiType> COPPERWORKER_POI;
    public static RegistryObject<VillagerProfession> COPPERWORKER;

    public static RegistryObject<PoiType> MINER_POI;
    public static RegistryObject<VillagerProfession> MINER;

    public static void register(IEventBus eventBus) {
        ANDESITE_WORKER_POI = POI_TYPES.register("andesite_worker_poi",
                () -> new PoiType(ImmutableSet.copyOf(AllBlocks.BASIN.get().getStateDefinition().getPossibleStates()), 1, 1));

        BRASSWORKER_POI = POI_TYPES.register("brassworker_poi",
                () -> new PoiType(ImmutableSet.copyOf(AllBlocks.ROTATION_SPEED_CONTROLLER.get().getStateDefinition().getPossibleStates()), 1, 1));

        COPPERWORKER_POI = POI_TYPES.register("copperworker_poi",
                () -> new PoiType(ImmutableSet.copyOf(AllBlocks.STEAM_ENGINE.get().getStateDefinition().getPossibleStates()), 1, 1));

        MINER_POI = POI_TYPES.register("miner_poi",
                () -> new PoiType(ImmutableSet.copyOf(AllBlocks.MECHANICAL_ARM.get().getStateDefinition().getPossibleStates()), 1, 1));

        ANDESITE_WORKER = registerProfession("andesite_worker", () -> ANDESITE_WORKER_POI,
                () -> ModConfigs.common().enableAndesiteWorker.get());
        BRASSWORKER = registerProfession("brassworker", () -> BRASSWORKER_POI,
                () -> ModConfigs.common().enableBrassworker.get());
        COPPERWORKER = registerProfession("copperworker", () -> COPPERWORKER_POI,
                () -> ModConfigs.common().enableCopperworker.get());
        MINER = registerProfession("miner", () -> MINER_POI,
                () -> ModConfigs.common().enableMiner.get());

        POI_TYPES.register(eventBus);
        VILLAGER_PROFESSIONS.register(eventBus);
    }

    private static RegistryObject<VillagerProfession> registerProfession(String name, Supplier<RegistryObject<PoiType>> poiSupplier, BooleanSupplier enabled) {
        Predicate<Holder<PoiType>> jobSitePredicate = holder -> enabled.getAsBoolean() && holder.value() == poiSupplier.get().get();
        return VILLAGER_PROFESSIONS.register(name,
                () -> new VillagerProfession(name, jobSitePredicate, jobSitePredicate,
                        ImmutableSet.of(), ImmutableSet.of(), SoundEvents.VILLAGER_WORK_ARMORER));
    }
}
