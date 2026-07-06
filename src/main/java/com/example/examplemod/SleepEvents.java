package com.example.examplemod;

import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.CanContinueSleepingEvent;

@EventBusSubscriber(modid = ExampleMod.MODID)
public class SleepEvents {

    @SubscribeEvent
    public static void onContinueSleeping(CanContinueSleepingEvent event) {

        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }

        ExampleMod.LOGGER.info(
                "CanContinueSleeping | player={} problem={} meditating={}",
                player.getName().getString(),
                event.getProblem(),
                MeditationManager.MEDITATING.contains(player.getUUID())
        );

        if (MeditationManager.MEDITATING.contains(player.getUUID())) {
            ExampleMod.LOGGER.info("Allowing meditation sleep");
            event.setContinueSleeping(true);
        }
    }
}