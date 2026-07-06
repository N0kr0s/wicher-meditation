package com.example.examplemod.common;

import com.example.examplemod.MeditationManager;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Pose;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

public class MeditationServerTick {

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {

        if (!(event.getEntity() instanceof ServerPlayer player)) return;

        if (MeditationManager.MEDITATING.contains(player.getUUID())) {

            // 🔥 главный фикс: убираем sleep на СЕРВЕРЕ
            if (player.isSleeping()) {
                player.stopSleeping();
            }

            // фикс позы
            if (player.getPose() == Pose.SLEEPING) {
                player.setPose(Pose.STANDING);
            }
        }
    }
}