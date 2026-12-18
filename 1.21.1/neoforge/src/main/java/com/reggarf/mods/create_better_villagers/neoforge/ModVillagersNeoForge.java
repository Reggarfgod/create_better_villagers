package com.reggarf.mods.create_better_villagers.neoforge;

import com.google.common.collect.ImmutableSet;
import com.reggarf.mods.create_better_villagers.CreateBetterVillagers;
import com.reggarf.mods.create_better_villagers.config.ModConfigs;
import com.simibubi.create.AllBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.BooleanSupplier;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class ModVillagersNeoForge {
    public static final DeferredRegister<PoiType> POI_TYPES =
            DeferredRegister.create(BuiltInRegistries.POINT_OF_INTEREST_TYPE, CreateBetterVillagers.MODID);
    public static final DeferredRegister<VillagerProfession> VILLAGER_PROFESSIONS =
            DeferredRegister.create(BuiltInRegistries.VILLAGER_PROFESSION, CreateBetterVillagers.MODID);

    public static Holder<PoiType> ANDESITE_WORKER_POI;
    public static Holder<VillagerProfession> ANDESITE_WORKER;

    public static Holder<PoiType> BRASSWORKER_POI;
    public static Holder<VillagerProfession> BRASSWORKER;

    public static Holder<PoiType> COPPERWORKER_POI;
    public static Holder<VillagerProfession> COPPERWORKER;

    public static Holder<PoiType> MINER_POI;
    public static Holder<VillagerProfession> MINER;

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

    private static Holder<VillagerProfession> registerProfession(String name, Supplier<Holder<PoiType>> poiSupplier, BooleanSupplier enabled) {
        Predicate<Holder<PoiType>> jobSitePredicate = holder -> enabled.getAsBoolean() && holder.value() == poiSupplier.get().value();
        return VILLAGER_PROFESSIONS.register(name,
                () -> new VillagerProfession(name, jobSitePredicate, jobSitePredicate,
                        ImmutableSet.of(), ImmutableSet.of(), SoundEvents.VILLAGER_WORK_ARMORER));
    }
}
