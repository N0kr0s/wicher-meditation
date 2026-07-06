package com.example.examplemod.client;

import com.example.examplemod.MeditationManager;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Pose;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;

public class ClientTickHandler {

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {

        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        if (MeditationManager.MEDITATING.contains(mc.player.getUUID())) {

            // ❗ убираем сон
            if (mc.player.isSleeping()) {
                mc.player.stopSleeping();
            }

            // ❗ форсим стойку (ключевой фикс)
            if (mc.player.getPose() == Pose.SLEEPING) {
                mc.player.setForcedPose(Pose.STANDING);
            }
        }
    }
}