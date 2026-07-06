package com.example.examplemod;

import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.minecraft.world.entity.Pose;

public class MeditationTickHandler {

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {

        for (ServerPlayer player : event.getServer().getPlayerList().getPlayers()) {

            if (MeditationManager.MEDITATING.contains(player.getUUID())) {

                player.setPose(Pose.SLEEPING);
                player.setDeltaMovement(0, 0, 0);
                player.fallDistance = 0;

                // держим "сон-подобное" состояние
            }
        }
    }
}