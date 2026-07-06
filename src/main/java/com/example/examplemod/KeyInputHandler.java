package com.example.examplemod;

import com.example.examplemod.network.MeditatePayload;
import com.zigythebird.playeranim.animation.PlayerAnimationController;
import com.zigythebird.playeranim.api.PlayerAnimationAccess;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

@EventBusSubscriber(modid = ExampleMod.MODID, value = Dist.CLIENT)
public class KeyInputHandler {

    /**
     * Через сколько тиков после начала анимации начать сон.
     * 20 тиков = 1 секунда.
     * meditate-in длится 1.5 сек -> 30 тиков.
     */
    private static int meditationDelay = -1;

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {

        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) return;

        // Нажали кнопку медитации
        while (ModKeyMappings.TEST.consumeClick()) {

            // Не позволяем запускать несколько раз подряд
            if (meditationDelay != -1)
                continue;

            var controller =
                    (PlayerAnimationController)
                            PlayerAnimationAccess.getPlayerAnimationLayer(
                                    player,
                                    ExampleModClient.ANIMATION_LAYER
                            );

            controller.triggerAnimation(
                    ResourceLocation.fromNamespaceAndPath(
                            ExampleMod.MODID,
                            "meditate-in"
                    )
            );

            // Через 30 тиков начнётся сон
            meditationDelay = 30;
        }

        // Ждём окончания анимации
        if (meditationDelay >= 0) {

            meditationDelay--;

            if (meditationDelay == 0) {

                PacketDistributor.sendToServer(new MeditatePayload());

                meditationDelay = -1;
            }
        }
    }
}