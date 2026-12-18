package com.reggarf.mods.create_better_villagers.config;

import net.createmod.catnip.config.ConfigBase;
import net.minecraftforge.common.ForgeConfigSpec;

public class CBVCommon extends ConfigBase {

    public final ConfigGroup professions = group(0, "professions", Comments.professions);
    public final ConfigBool enableAndesiteWorker = b(true, "enableAndesiteWorker", Comments.requiresRestart);
    public final ConfigBool enableBrassworker = b(true, "enableBrassworker", Comments.requiresRestart);
    public final ConfigBool enableCopperworker = b(true, "enableCopperworker", Comments.requiresRestart);
    public final ConfigBool enableMiner = b(true, "enableMiner", Comments.requiresRestart);

    public final ConfigGroup trades = group(0, "trades", Comments.trades);
    public final LevelMultipliers andesiteWorker = nested(1, () -> new LevelMultipliers("andesiteWorker"), Comments.andesiteWorker);
    public final LevelMultipliers brassworker = nested(1, () -> new LevelMultipliers("brassworker"), Comments.brassworker);
    public final LevelMultipliers copperworker = nested(1, () -> new LevelMultipliers("copperworker"), Comments.copperworker);
    public final LevelMultipliers miner = nested(1, () -> new LevelMultipliers("miner"), Comments.miner);

    public final ConfigGroup messages = group(0, "messages", Comments.messages);
    public final ConfigBool enableWelcomeMessage = b(true, "enableWelcomeMessage", Comments.enableWelcomeMessage);
    public final ConfigBool enableWelcomePopup = b(true, "enableWelcomePopup", Comments.enableWelcomePopup);

    @Override
    public void registerAll(ForgeConfigSpec.Builder builder) {
        super.registerAll(builder);
        if (depth > 0) {
            builder.pop(depth);
            depth = 0;
        }
    }

    @Override
    public String getName() {
        return "common";
    }

    public static class LevelMultipliers extends ConfigBase {
        private final String sectionName;

        public final ConfigFloat l1 = f(1.0f, 0.1f, 10.0f, "l1", Comments.level(1, "Novice"));
        public final ConfigFloat l2 = f(1.0f, 0.1f, 10.0f, "l2", Comments.level(2, "Apprentice"));
        public final ConfigFloat l3 = f(1.0f, 0.1f, 10.0f, "l3", Comments.level(3, "Journeyman"));
        public final ConfigFloat l4 = f(1.0f, 0.1f, 10.0f, "l4", Comments.level(4, "Expert"));
        public final ConfigFloat l5 = f(1.0f, 0.1f, 10.0f, "l5", Comments.level(5, "Master"));

        public LevelMultipliers(String sectionName) {
            this.sectionName = sectionName;
        }

        public float forLevel(int level) {
            return switch (level) {
                case 1 -> l1.getF();
                case 2 -> l2.getF();
                case 3 -> l3.getF();
                case 4 -> l4.getF();
                case 5 -> l5.getF();
                default -> 1.0f;
            };
        }

        @Override
        public String getName() {
            return sectionName;
        }
    }

    private static class Comments {
        static String professions = "Enable or disable individual Create villager professions";
        static String requiresRestart = "World reload may be needed for existing villagers to update.";
        static String trades = "Per-villager trade cost multipliers by trade level (1.0 = default, 0.5 = half cost, 2.0 = double cost).";
        static String andesiteWorker = "Trade input cost multipliers for Andesite Worker (levels 1 to 5)";
        static String brassworker = "Trade input cost multipliers for Brass Worker (levels 1 to 5)";
        static String copperworker = "Trade input cost multipliers for Copper Worker (levels 1 to 5)";
        static String miner = "Trade input cost multipliers for Miner (levels 1 to 5)";
        static String messages = "Welcome chat message and popup settings";
        static String enableWelcomeMessage = "Enable or disable the first-join welcome message in chat.";
        static String enableWelcomePopup = "Enable or disable the Better Lib welcome popup screen.";

        static String level(int level, String title) {
            return "Input cost multiplier for Level " + level + " (" + title + ") trades (1.0 = default, 0.5 = half cost, 2.0 = double cost).";
        }
    }
}
