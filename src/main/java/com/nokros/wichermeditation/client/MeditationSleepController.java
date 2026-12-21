package com.nokros.wichermeditation.client;

import com.nokros.wichermeditation.network.MeditationRequestPayload;
import net.minecraft.client.Minecraft;
import net.neoforged.neoforge.network.PacketDistributor;

public class MeditationSleepController {
    private static int timer = -1;

    public static void startMeditation() {
        if (timer != -1) {
            return;
        }

        MeditationMovementController.lock();
        MeditationAnimationController.playIn();
        timer = 40;
    }

    public static void tick() {
        if (timer < 0) {
            return;
        }

        timer--;
        if (timer == 0) {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player != null && mc.getConnection() != null) {
                PacketDistributor.sendToServer(MeditationRequestPayload.INSTANCE);
            } else {
                MeditationMovementController.unlock();
            }
            timer = -1;
        }
    }
}
