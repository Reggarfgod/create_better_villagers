package com.reggarf.mods.create_better_villagers.fabric;

import com.reggarf.mods.create_better_villagers.config.ModConfigs;
import com.reggarf.mods.create_better_villagers.init.CBVTradeOffers;
import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.entity.npc.VillagerProfession;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class ModTradesFabric {

    public static void register() {
        if (ModConfigs.common().enableAndesiteWorker.get()) {
            registerFor(ModVillagersFabric.ANDESITE_WORKER, CBVTradeOffers::populateAndesiteWorkerTrades);
        }
        if (ModConfigs.common().enableBrassworker.get()) {
            registerFor(ModVillagersFabric.BRASSWORKER, CBVTradeOffers::populateBrassworkerTrades);
        }
        if (ModConfigs.common().enableCopperworker.get()) {
            registerFor(ModVillagersFabric.COPPERWORKER, CBVTradeOffers::populateCopperworkerTrades);
        }
        if (ModConfigs.common().enableMiner.get()) {
            registerFor(ModVillagersFabric.MINER, CBVTradeOffers::populateMinerTrades);
        }
    }

    private static void registerFor(VillagerProfession profession,
                                    Consumer<BiConsumer<Integer, VillagerTrades.ItemListing>> populator) {
        populator.accept((level, listing) ->
                TradeOfferHelper.registerVillagerOffers(profession, level, factories -> factories.add(listing)));
    }
}
