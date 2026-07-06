package com.example.examplemod.client;

import com.example.examplemod.MeditationManager;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.Pose;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.RenderPlayerEvent;

public class ClientRenderHandler {

    @SubscribeEvent
    public static void onRenderPlayer(RenderPlayerEvent.Pre event) {

        if (!(event.getEntity() instanceof AbstractClientPlayer player)) return;

        if (MeditationManager.MEDITATING.contains(player.getUUID())) {

            // мягкий визуальный фикс
            if (player.getPose() == Pose.SLEEPING) {
                player.setForcedPose(Pose.STANDING);
            }
        }
    }
}