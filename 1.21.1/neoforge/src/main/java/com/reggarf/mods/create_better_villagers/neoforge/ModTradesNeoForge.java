package com.reggarf.mods.create_better_villagers.neoforge;

import com.reggarf.mods.create_better_villagers.CreateBetterVillagers;
import com.reggarf.mods.create_better_villagers.config.ModConfigs;
import com.reggarf.mods.create_better_villagers.init.CBVTradeOffers;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.village.VillagerTradesEvent;

@EventBusSubscriber(modid = CreateBetterVillagers.MODID)
public class ModTradesNeoForge {

    @SubscribeEvent
    public static void registerTrades(VillagerTradesEvent event) {
        if (ModConfigs.common().enableAndesiteWorker.get() && event.getType() == ModVillagersNeoForge.ANDESITE_WORKER.value()) {
            CBVTradeOffers.populateAndesiteWorkerTrades(event.getTrades());
        } else if (ModConfigs.common().enableBrassworker.get() && event.getType() == ModVillagersNeoForge.BRASSWORKER.value()) {
            CBVTradeOffers.populateBrassworkerTrades(event.getTrades());
        } else if (ModConfigs.common().enableCopperworker.get() && event.getType() == ModVillagersNeoForge.COPPERWORKER.value()) {
            CBVTradeOffers.populateCopperworkerTrades(event.getTrades());
        } else if (ModConfigs.common().enableMiner.get() && event.getType() == ModVillagersNeoForge.MINER.value()) {
            CBVTradeOffers.populateMinerTrades(event.getTrades());
        }
    }
}
