ChangeLog
# [NEW] [Version:2.1.1]

Minecraft Version: 1.20.1, 1.21.1 ( Forge, Fabric and Neoforge )
Date: Dec 18, 2026

The Update will be live soon :- https://www.curseforge.com/minecraft/mc-mods/create-better-villager
checkout full changelogs with image on discord :- https://discord.gg/kb6BntpcYq

> **Note:** Before updating this mod in an existing world, please back up your save first. Because major internal changes were made in this update, existing worlds may crash once or twice after updating. If you experience crashes on an existing world, keep using the old version until you start a new world, and use this updated version for new worlds.

## What's New

- **Create Config Integration**: Replaced Cloth Config with **Create Config** (`config/create_better_villagers-common.toml`) and Create's native in-game configuration screen across all three loaders (with ModMenu support on Fabric).
- **Per-Villager & Per-Level Cost Multipliers (`l1`–`l5`)**: Replaced the single global trade multiplier with individual level multipliers (`l1`, `l2`, `l3`, `l4`, `l5`) separately under `[trades.andesiteWorker]`, `[trades.brassworker]`, `[trades.copperworker]`, and `[trades.miner]` (`0.1` to `10.0`).
- **Configurable Profession Toggles**: Enable or disable **Andesite Worker**, **Brass Worker**, **Copper Worker**, and **Miner** individually under `[professions]`.

## Changed

- **Medium Balanced Trade Economy**: Increased previously underpriced trades across all four professions to balanced mid-tier survival costs paired with vanilla-aligned villager XP progression, trade limits, and price multipliers, eliminating emerald farming loops.
- **Upgrade Trade Scaling & Dynamic Reloading**: Two-input upgrade trades (Brass Funnels, Brass Tunnels, and Master ore refining) now scale only the emerald fee so catalyst counts match output yield, and trade multipliers evaluate dynamically per offer.

## Fixed

- **Fabric Initialization Ordering Crash**: Fixed a Fabric startup crash (`Block{minecraft:air} is defined in more than one PoI type`) when loading before Create's `Registrate` registration by deferring POI registration until Create blocks exist and resolving trade items lazily.
- **Dedicated Server Plugin Registration**: Moved Better Lib welcome popup and join message plugin registration out of common initialization so it runs only on client distributions across NeoForge, Forge, and Fabric.

------------------------------------------------------------------------------------------------------------
# [OLD] [Version:1.3.2]

Minecraft Version: 1.20.1, 1.21.1 ( Neoforge and Forge )
Date: Jul 9, 2025

The Update will be live soon :- https://www.curseforge.com/minecraft/mc-mods/create-better-villager
checkout full changelogs with image on discord :- https://discord.gg/kb6BntpcYq

## Fixed

- **Trade Balance**: Rebalanced villager trade prices and values.

------------------------------------------------------------------------------------------------------------
# [OLD] [Version:1.3.1]

Minecraft Version: 1.20.1, 1.21.1 ( Neoforge and Forge )
Date: May 10, 2025

The Update will be live soon :- https://www.curseforge.com/minecraft/mc-mods/create-better-villager
checkout full changelogs with image on discord :- https://discord.gg/kb6BntpcYq

## Fixed

- **Small Config Fix**: Fixed minor configuration loading issues.

------------------------------------------------------------------------------------------------------------
# [OLD] [Version:1.3.0]

Minecraft Version: 1.20.1, 1.21.1 ( Neoforge and Forge )
Date: May 8, 2025

The Update will be live soon :- https://www.curseforge.com/minecraft/mc-mods/create-better-villager
checkout full changelogs with image on discord :- https://discord.gg/kb6BntpcYq

## Added / Improved

- **Profession Config**: Added config option to enable or disable individual villagers.
- **Welcome Message Config**: Added configurable join chat message.

------------------------------------------------------------------------------------------------------------
# [OLD] [Version:1.2.9]

Minecraft Version: 1.20.1, 1.21.1 ( Neoforge, Forge and Fabric )
Date: Apr 13, 2025

The Update will be live soon :- https://www.curseforge.com/minecraft/mc-mods/create-better-villager
checkout full changelogs with image on discord :- https://discord.gg/kb6BntpcYq

## Added / Improved

- **Updated Villager Textures**: Updated textures for `andesite_worker`, `brassworker`, and `copperworker`.
- **JER Compatibility**: Added Just Enough Resources (JER) compatibility.

------------------------------------------------------------------------------------------------------------
# [OLD] [Version:1.2.8]

Minecraft Version: 1.20.1 ( Forge )
Date: Mar 6, 2025

## Fixed

- **Create 6.0.1 Compatibility**: Fixed a crash after updating to Create 6.0.1.
