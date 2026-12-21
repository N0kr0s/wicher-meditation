package com.nokros.wichermeditation;

import com.nokros.wichermeditation.sleep.SleepEvents;
import com.nokros.wichermeditation.network.MeditationNetwork;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.common.NeoForge;

@Mod(WicherMeditationMod.MODID)
public class WicherMeditationMod {

    public static final String MODID = "wichermeditation";
    public static final Logger LOGGER = LogUtils.getLogger();

    public WicherMeditationMod(IEventBus modBus, ModContainer container) {

        modBus.addListener(MeditationNetwork::register);
        NeoForge.EVENT_BUS.register(new SleepEvents());

    }

}
