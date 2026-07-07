package com.example.examplemod.network;

import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

import com.example.examplemod.ExampleMod;

@EventBusSubscriber(modid = ExampleMod.MODID)
public class ModNetwork {

    private static final String VERSION = "1";

    public static void register() {
        // регистрация через EventBus
    }


    @SubscribeEvent
    public static void registerPayloads(RegisterPayloadHandlersEvent event) {

        PayloadRegistrar registrar =
                event.registrar(VERSION);

        registrar.playToServer(
                MeditatePayload.TYPE,
                MeditatePayload.STREAM_CODEC,
                MeditatePayload::handle
        );


        registrar.playToServer(
                StopMeditatePayload.TYPE,
                StopMeditatePayload.STREAM_CODEC,
                StopMeditatePayload::handle
        );

        registrar.playToClient(
                MeditationSyncPayload.TYPE,
                MeditationSyncPayload.STREAM_CODEC,
                MeditationSyncPayload::handle
        );
    }
}