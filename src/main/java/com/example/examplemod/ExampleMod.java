package com.example.examplemod;

import com.example.examplemod.network.ModNetwork;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;


@Mod(ExampleMod.MODID)
public class ExampleMod {

    public static final String MODID = "examplemod";

    public static final Logger LOGGER = LogUtils.getLogger();


    public ExampleMod(IEventBus modEventBus) {

        LOGGER.info("ExampleMod loading...");

        ModNetwork.register();
    }
}