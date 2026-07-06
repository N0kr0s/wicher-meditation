package com.example.examplemod.network;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.MeditationManager;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Pose;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public class NetworkHandler {

    public static void register(final RegisterPayloadHandlersEvent event) {

        PayloadRegistrar registrar = event.registrar("1");

        registrar.playToServer(
                MeditatePayload.TYPE,
                MeditatePayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() -> {

                    ServerPlayer player = (ServerPlayer) context.player();

                    // ❌ STOP MEDITATION
                    if (MeditationManager.MEDITATING.contains(player.getUUID())) {

                        MeditationManager.MEDITATING.remove(player.getUUID());

                        if (player.isSleeping()) {
                            player.stopSleeping();
                        }

                        player.setPose(Pose.STANDING);
                        player.setDeltaMovement(0, 0, 0);
                        player.fallDistance = 0;

                        if (player.serverLevel() instanceof ServerLevel level) {
                            level.updateSleepingPlayerList();
                        }

                        ExampleMod.LOGGER.info("Meditation STOPPED for {}", player.getName().getString());
                        return;
                    }

                    // ✔ START MEDITATION
                    MeditationManager.MEDITATING.add(player.getUUID());

                    if (player.isSleeping()) {
                        player.stopSleeping();
                    }

                    player.startSleeping(player.blockPosition());

                    ServerLevel level = player.serverLevel();
                    level.updateSleepingPlayerList();

                    player.setDeltaMovement(0, 0, 0);
                    player.fallDistance = 0;

                    ExampleMod.LOGGER.info("Meditation STARTED for {}", player.getName().getString());
                })
        );
    }
}