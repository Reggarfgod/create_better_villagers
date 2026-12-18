package com.reggarf.mods.create_better_villagers.forge;

import com.reggarf.mods.create_better_villagers.CreateBetterVillagers;
import com.reggarf.mods.create_better_villagers.config.ModConfigs;
import com.reggarf.mods.create_better_villagers.init.CBVTradeOffers;
import net.minecraftforge.event.village.VillagerTradesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CreateBetterVillagers.MODID)
public class ModTradesForge {

    @SubscribeEvent
    public static void registerTrades(VillagerTradesEvent event) {
        if (ModConfigs.common().enableAndesiteWorker.get() && event.getType() == ModVillagersForge.ANDESITE_WORKER.get()) {
            CBVTradeOffers.populateAndesiteWorkerTrades((level, listing) -> event.getTrades().get(level).add(listing));
        } else if (ModConfigs.common().enableBrassworker.get() && event.getType() == ModVillagersForge.BRASSWORKER.get()) {
            CBVTradeOffers.populateBrassworkerTrades((level, listing) -> event.getTrades().get(level).add(listing));
        } else if (ModConfigs.common().enableCopperworker.get() && event.getType() == ModVillagersForge.COPPERWORKER.get()) {
            CBVTradeOffers.populateCopperworkerTrades((level, listing) -> event.getTrades().get(level).add(listing));
        } else if (ModConfigs.common().enableMiner.get() && event.getType() == ModVillagersForge.MINER.get()) {
            CBVTradeOffers.populateMinerTrades((level, listing) -> event.getTrades().get(level).add(listing));
        }
    }
}
