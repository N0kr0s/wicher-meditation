package com.example.examplemod.client;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.ExampleModClient;
import com.example.examplemod.network.MeditatePayload;
import com.example.examplemod.network.StopMeditatePayload;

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


@EventBusSubscriber(
        modid = ExampleMod.MODID,
        value = Dist.CLIENT
)
public class KeyInputHandler {


    private static int meditationDelay = -1;

    private static boolean meditating = false;



    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {


        LocalPlayer player =
                Minecraft.getInstance().player;


        if (player == null)
            return;



        /*
         * Вход в медитацию
         */
        while (ModKeyMappings.TEST.consumeClick()) {


            if (meditating)
                continue;



            var controller =
                    (PlayerAnimationController)
                            PlayerAnimationAccess
                                    .getPlayerAnimationLayer(
                                            player,
                                            ExampleModClient.ANIMATION_LAYER
                                    );


            controller.triggerAnimation(
                    ResourceLocation.fromNamespaceAndPath(
                            ExampleMod.MODID,
                            "meditate-in"
                    )
            );


            meditating = true;


            /*
             * Ждём окончания meditate-in
             * 1.5 сек = 30 тиков
             */
            meditationDelay = 30;
        }



        /*
         * После входа отправляем серверу
         */
        if (meditationDelay >= 0) {


            meditationDelay--;


            if (meditationDelay == 0) {


                PacketDistributor.sendToServer(
                        new MeditatePayload()
                );


                meditationDelay = -1;
            }
        }



        /*
         * Выход по Shift
         */
        if (meditating &&
                Minecraft.getInstance()
                        .options.keyShift.isDown()) {


            var controller =
                    (PlayerAnimationController)
                            PlayerAnimationAccess
                                    .getPlayerAnimationLayer(
                                            player,
                                            ExampleModClient.ANIMATION_LAYER
                                    );


            controller.triggerAnimation(
                    ResourceLocation.fromNamespaceAndPath(
                            ExampleMod.MODID,
                            "meditate-out"
                    )
            );


            PacketDistributor.sendToServer(
                    new StopMeditatePayload()
            );


            meditating = false;
        }
    }
}