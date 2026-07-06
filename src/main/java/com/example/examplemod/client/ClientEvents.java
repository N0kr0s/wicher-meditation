package com.example.examplemod.client;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.NeoForge;

public class ClientEvents {

    public static void register() {
        IEventBus bus = NeoForge.EVENT_BUS;
        bus.register(ClientRenderHandler.class);
    }
}