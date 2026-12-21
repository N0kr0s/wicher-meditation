package com.nokros.wichermeditation.sleep;

import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.CanContinueSleepingEvent;
import net.neoforged.neoforge.event.entity.player.CanPlayerSleepEvent;
import net.neoforged.neoforge.event.entity.player.PlayerSetSpawnEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

public class SleepEvents {
    @SubscribeEvent
    public void preventMeditationSpawn(PlayerSetSpawnEvent event) {
        // ServerPlayer can set spawn before firing CanPlayerSleepEvent.
        if (event.getEntity() instanceof ServerPlayer player
                && MeditationData.isStarting(player.getUUID())
                && player.blockPosition().equals(event.getNewSpawn())) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public void clearOnLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            MeditationData.stop(player.getUUID());
        }
    }

    @SubscribeEvent
    public void allowMeditationStart(CanPlayerSleepEvent event) {
        if (MeditationData.consumeStartPermission(event.getEntity().getUUID())) {
            event.setProblem(null);
        }
    }

    @SubscribeEvent
    public void continueMeditation(CanContinueSleepingEvent event) {
        if (event.getEntity() instanceof ServerPlayer player
                && MeditationData.isMeditating(player.getUUID())) {
            event.setContinueSleeping(true);
        }
    }

    @SubscribeEvent
    public void clearFinishedMeditation(PlayerTickEvent.Post event) {
        if (event.getEntity() instanceof ServerPlayer player
                && !player.isSleeping()
                && MeditationData.isMeditating(player.getUUID())) {
            MeditationData.stop(player.getUUID());
        }
    }
}
