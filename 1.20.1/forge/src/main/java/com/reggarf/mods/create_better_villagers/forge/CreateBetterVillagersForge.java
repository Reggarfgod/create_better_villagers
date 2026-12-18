package com.reggarf.mods.create_better_villagers.forge;

import com.reggarf.mods.create_better_villagers.CreateBetterVillagers;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(CreateBetterVillagers.MODID)
public class CreateBetterVillagersForge {

    public CreateBetterVillagersForge() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModConfigsForge.register();
        ModVillagersForge.register(modEventBus);

        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> CBVForgeClient.init(modEventBus));

        CreateBetterVillagers.LOGGER.info("Hello 1.20.1 Forge Create!");
    }
}
