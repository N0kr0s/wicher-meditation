package com.nokros.wichermeditation.client;


import com.nokros.wichermeditation.WicherMeditationMod;

import com.zigythebird.playeranim.animation.PlayerAnimationController;
import com.zigythebird.playeranim.api.PlayerAnimationAccess;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.ResourceLocation;



public class MeditationAnimationController {


    public static final ResourceLocation ANIMATION_LAYER =
            ResourceLocation.fromNamespaceAndPath(
                    WicherMeditationMod.MODID,
                    "main"
            );


    private static int outTimer = -1;



    public static void playIn() {

        play(
                ResourceLocation.fromNamespaceAndPath(
                        WicherMeditationMod.MODID,
                        "meditate-in"
                )
        );

    }



    public static void playOut() {


        MeditationMovementController.lock();


        play(
                ResourceLocation.fromNamespaceAndPath(
                        WicherMeditationMod.MODID,
                        "meditate-out"
                )
        );


        // длительность meditate-out
        // 30 тиков = 1.5 секунды
        outTimer = 30;

    }





    public static void tick() {


        if(outTimer <= 0)
            return;


        outTimer--;


        if(outTimer == 0) {

            MeditationMovementController.unlock();

        }

    }





    public static PlayerAnimationController getController(LocalPlayer player) {
        return (PlayerAnimationController) PlayerAnimationAccess.getPlayerAnimationLayer(player, ANIMATION_LAYER);
    }

    private static void play(ResourceLocation animation) {


        LocalPlayer player =
                Minecraft.getInstance().player;


        if(player == null)
            return;



        var controller = getController(player);


        if(controller == null) {

            WicherMeditationMod.LOGGER.warn(
                    "Player animation controller not found"
            );

            return;
        }



        controller.triggerAnimation(animation);

    }

}
