package com.reggarf.mods.create_better_villagers.init;

import com.reggarf.mods.create_better_villagers.config.CBVCommon;
import com.reggarf.mods.create_better_villagers.config.ModConfigs;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class CBVTradeOffers {

    private CBVTradeOffers() {
    }

    public static void populateAndesiteWorkerTrades(Map<Integer, List<VillagerTrades.ItemListing>> trades) {
        VillagerSelector sel = c -> c.andesiteWorker;
        // Level 1 (Novice)
        addTrade(trades, sel, 1, Blocks.ANDESITE, 24, Items.EMERALD, 1, 16, 2, 0.05f);
        addTrade(trades, sel, 1, Items.EMERALD, 2, AllBlocks.SHAFT, 8, 16, 1, 0.05f);
        addTrade(trades, sel, 1, Items.EMERALD, 3, AllBlocks.COGWHEEL, 6, 16, 1, 0.05f);
        addTrade(trades, sel, 1, Items.EMERALD, 4, AllItems.ANDESITE_ALLOY, 4, 12, 2, 0.05f);

        // Level 2 (Apprentice)
        addTrade(trades, sel, 2, Items.IRON_INGOT, 6, Items.EMERALD, 1, 12, 10, 0.05f);
        addTrade(trades, sel, 2, Items.EMERALD, 5, AllBlocks.LARGE_COGWHEEL, 4, 12, 5, 0.05f);
        addTrade(trades, sel, 2, Items.EMERALD, 6, AllBlocks.GEARBOX, 2, 12, 5, 0.05f);
        addTrade(trades, sel, 2, Items.EMERALD, 6, AllBlocks.ANDESITE_FUNNEL, 4, 12, 5, 0.05f);

        // Level 3 (Journeyman)
        addTrade(trades, sel, 3, AllItems.ANDESITE_ALLOY, 16, Items.EMERALD, 1, 12, 20, 0.05f);
        addTrade(trades, sel, 3, Items.EMERALD, 8, AllBlocks.ANDESITE_TUNNEL, 2, 12, 10, 0.05f);
        addTrade(trades, sel, 3, Items.EMERALD, 6, AllBlocks.CHUTE, 4, 12, 10, 0.05f);
        addTrade(trades, sel, 3, Items.EMERALD, 5, AllItems.IRON_SHEET, 4, 12, 10, 0.05f);

        // Level 4 (Expert)
        addTrade(trades, sel, 4, AllItems.IRON_SHEET, 10, Items.EMERALD, 1, 12, 30, 0.05f);
        addTrade(trades, sel, 4, Items.EMERALD, 6, AllItems.ROSE_QUARTZ, 1, 12, 15, 0.05f);
        addTrade(trades, sel, 4, Items.EMERALD, 5, AllItems.FILTER, 2, 12, 15, 0.05f);
        addTrade(trades, sel, 4, Items.EMERALD, 10, AllItems.GOGGLES, 1, 3, 15, 0.2f);

        // Level 5 (Master)
        addTrade(trades, sel, 5, Items.EMERALD, 8, AllItems.PROPELLER, 1, 8, 30, 0.05f);
        addTrade(trades, sel, 5, Items.EMERALD, 9, AllItems.WHISK, 1, 8, 30, 0.05f);
        addTrade(trades, sel, 5, Items.EMERALD, 8, AllBlocks.ITEM_VAULT, 2, 12, 30, 0.05f);
    }

    public static void populateBrassworkerTrades(Map<Integer, List<VillagerTrades.ItemListing>> trades) {
        VillagerSelector sel = c -> c.brassworker;
        // Level 1 (Novice)
        addTrade(trades, sel, 1, AllItems.ZINC_INGOT, 6, Items.EMERALD, 1, 16, 2, 0.05f);
        addTrade(trades, sel, 1, Items.EMERALD, 6, AllItems.BRASS_SHEET, 2, 12, 2, 0.05f);
        addTrade(trades, sel, 1, Items.EMERALD, 7, AllItems.ELECTRON_TUBE, 1, 12, 2, 0.05f);

        // Level 2 (Apprentice)
        addTrade(trades, sel, 2, AllItems.BRASS_INGOT, 6, Items.EMERALD, 1, 12, 10, 0.05f);
        addTrade(trades, sel, 2, Items.EMERALD, 9, AllBlocks.SEQUENCED_GEARSHIFT, 1, 8, 5, 0.05f);
        addTrade(trades, sel, 2, Items.EMERALD, 10, AllBlocks.MECHANICAL_CRAFTER, 2, 8, 5, 0.05f);

        // Level 3 (Journeyman)
        addTrade(trades, sel, 3, AllItems.BRASS_SHEET, 8, Items.EMERALD, 1, 12, 20, 0.05f);
        addTrade(trades, sel, 3, Items.EMERALD, 6, AllBlocks.ANDESITE_FUNNEL, 2, AllBlocks.BRASS_FUNNEL, 2, 12, 10, 0.05f);
        addTrade(trades, sel, 3, Items.EMERALD, 14, AllBlocks.FLYWHEEL, 1, 4, 10, 0.2f);

        // Level 4 (Expert)
        addTrade(trades, sel, 4, AllItems.ELECTRON_TUBE, 6, Items.EMERALD, 1, 12, 30, 0.05f);
        addTrade(trades, sel, 4, Items.EMERALD, 8, AllBlocks.ANDESITE_TUNNEL, 2, AllBlocks.BRASS_TUNNEL, 2, 12, 15, 0.05f);
        addTrade(trades, sel, 4, Items.EMERALD, 10, AllBlocks.THRESHOLD_SWITCH, 1, 8, 15, 0.05f);
        addTrade(trades, sel, 4, Items.EMERALD, 18, AllBlocks.ROTATION_SPEED_CONTROLLER, 1, 3, 15, 0.2f);

        // Level 5 (Master)
        addTrade(trades, sel, 5, Items.EMERALD, 22, AllBlocks.MECHANICAL_ARM, 1, 3, 30, 0.2f);
        addTrade(trades, sel, 5, Items.EMERALD, 11, AllItems.BRASS_HAND, 1, 6, 30, 0.05f);
        addTrade(trades, sel, 5, Items.EMERALD, 10, AllBlocks.DISPLAY_LINK, 2, 12, 30, 0.05f);
        addTrade(trades, sel, 5, Items.EMERALD, 11, AllBlocks.SMART_FLUID_PIPE, 1, 8, 30, 0.05f);
    }

    public static void populateCopperworkerTrades(Map<Integer, List<VillagerTrades.ItemListing>> trades) {
        VillagerSelector sel = c -> c.copperworker;
        // Level 1 (Novice)
        addTrade(trades, sel, 1, Items.COPPER_INGOT, 12, Items.EMERALD, 1, 16, 2, 0.05f);
        addTrade(trades, sel, 1, Items.EMERALD, 4, AllItems.COPPER_SHEET, 4, 16, 1, 0.05f);
        addTrade(trades, sel, 1, Items.EMERALD, 4, AllBlocks.FLUID_PIPE, 6, 16, 1, 0.05f);

        // Level 2 (Apprentice)
        addTrade(trades, sel, 2, AllItems.COPPER_SHEET, 10, Items.EMERALD, 1, 12, 10, 0.05f);
        addTrade(trades, sel, 2, Items.EMERALD, 6, AllBlocks.MECHANICAL_PUMP, 1, 12, 5, 0.05f);
        addTrade(trades, sel, 2, Items.EMERALD, 5, AllBlocks.COPPER_VALVE_HANDLE, 2, 12, 5, 0.05f);

        // Level 3 (Journeyman)
        addTrade(trades, sel, 3, Blocks.DRIED_KELP_BLOCK, 12, Items.EMERALD, 1, 12, 20, 0.05f);
        addTrade(trades, sel, 3, Items.EMERALD, 6, AllBlocks.FLUID_TANK, 2, 12, 10, 0.05f);
        addTrade(trades, sel, 3, Items.EMERALD, 10, AllBlocks.HOSE_PULLEY, 1, 8, 10, 0.05f);

        // Level 4 (Expert)
        addTrade(trades, sel, 4, AllBlocks.FLUID_TANK, 6, Items.EMERALD, 1, 12, 30, 0.05f);
        addTrade(trades, sel, 4, Items.EMERALD, 9, AllBlocks.ITEM_DRAIN, 1, 8, 15, 0.05f);
        addTrade(trades, sel, 4, Items.EMERALD, 22, AllBlocks.STEAM_ENGINE, 1, 3, 15, 0.2f);

        // Level 5 (Master)
        addTrade(trades, sel, 5, Items.EMERALD, 11, AllBlocks.SMART_FLUID_PIPE, 1, 8, 30, 0.05f);
        addTrade(trades, sel, 5, Items.EMERALD, 11, AllBlocks.SPOUT, 1, 8, 30, 0.05f);
        addTrade(trades, sel, 5, Items.EMERALD, 10, AllBlocks.PORTABLE_FLUID_INTERFACE, 2, 12, 30, 0.05f);
    }

    public static void populateMinerTrades(Map<Integer, List<VillagerTrades.ItemListing>> trades) {
        VillagerSelector sel = c -> c.miner;
        // Level 1 (Novice)
        addTrade(trades, sel, 1, Blocks.COBBLESTONE, 24, Items.EMERALD, 1, 16, 2, 0.05f);
        addTrade(trades, sel, 1, Items.COAL, 16, Items.EMERALD, 1, 16, 2, 0.05f);
        addTrade(trades, sel, 1, Items.EMERALD, 2, Blocks.ANDESITE, 8, 16, 1, 0.05f);
        addTrade(trades, sel, 1, Items.EMERALD, 2, Blocks.TORCH, 12, 16, 1, 0.05f);

        // Level 2 (Apprentice)
        addTrade(trades, sel, 2, Blocks.ANDESITE, 24, Items.EMERALD, 1, 16, 10, 0.05f);
        addTrade(trades, sel, 2, Items.IRON_INGOT, 6, Items.EMERALD, 1, 12, 10, 0.05f);
        addTrade(trades, sel, 2, Items.EMERALD, 2, Items.DRIED_KELP, 8, 16, 5, 0.05f);
        addTrade(trades, sel, 2, Items.EMERALD, 2, Blocks.ANDESITE_SLAB, 8, 16, 5, 0.05f);

        // Level 3 (Journeyman)
        addTrade(trades, sel, 3, Items.RAW_IRON, 8, Items.EMERALD, 1, 12, 20, 0.05f);
        addTrade(trades, sel, 3, Items.EMERALD, 5, AllItems.ZINC_INGOT, 4, 12, 10, 0.05f);
        addTrade(trades, sel, 3, Items.EMERALD, 4, Items.COPPER_INGOT, 4, 12, 10, 0.05f);

        // Level 4 (Expert)
        addTrade(trades, sel, 4, Items.RAW_COPPER, 10, Items.EMERALD, 1, 12, 30, 0.05f);
        addTrade(trades, sel, 4, AllItems.RAW_ZINC, 8, Items.EMERALD, 1, 12, 30, 0.05f);
        addTrade(trades, sel, 4, Items.EMERALD, 7, AllItems.BRASS_INGOT, 4, 12, 15, 0.05f);

        // Level 5 (Master)
        addTrade(trades, sel, 5, Items.EMERALD, 10, Blocks.IRON_BLOCK, 1, 8, 30, 0.05f);
        addTrade(trades, sel, 5, Items.EMERALD, 5, AllItems.RAW_ZINC, 4, AllItems.ZINC_INGOT, 6, 12, 30, 0.05f);
        addTrade(trades, sel, 5, Items.EMERALD, 4, Items.RAW_COPPER, 4, Items.COPPER_INGOT, 8, 12, 30, 0.05f);
    }

    @FunctionalInterface
    private interface VillagerSelector {
        CBVCommon.LevelMultipliers select(CBVCommon common);
    }

    private static float levelMultiplier(VillagerSelector selector, int level) {
        CBVCommon common = ModConfigs.common();
        return common != null ? selector.select(common).forLevel(level) : 1.0f;
    }

    // Scale only the primary emerald fee on two-input upgrade trades so catalyst quantities keep matching output yield.
    private static void addTrade(Map<Integer, List<VillagerTrades.ItemListing>> trades,
                                 VillagerSelector selector, int level,
                                 ItemLike cost1, int cost1Count, ItemLike cost2, int cost2Count,
                                 ItemLike result, int resultCount,
                                 int maxTrades, int xp, float priceMult) {
        trades.get(level).add((entity, random) -> {
            float m = levelMultiplier(selector, level);
            return new MerchantOffer(scaledCost(cost1, cost1Count, m), Optional.of(new ItemCost(cost2, cost2Count)),
                    new ItemStack(result, resultCount), maxTrades, xp, priceMult);
        });
    }

    private static void addTrade(Map<Integer, List<VillagerTrades.ItemListing>> trades,
                                 VillagerSelector selector, int level,
                                 ItemLike cost1, int cost1Count,
                                 ItemLike result, int resultCount,
                                 int maxTrades, int xp, float priceMult) {
        trades.get(level).add((entity, random) -> {
            float m = levelMultiplier(selector, level);
            return new MerchantOffer(scaledCost(cost1, cost1Count, m),
                    new ItemStack(result, resultCount), maxTrades, xp, priceMult);
        });
    }

    private static ItemCost scaledCost(ItemLike item, int baseCount, float multiplier) {
        int maxStack = new ItemStack(item).getMaxStackSize();
        int scaled = Math.round(baseCount * multiplier);
        int clamped = Math.max(1, Math.min(maxStack, scaled));
        return new ItemCost(item, clamped);
    }
}
