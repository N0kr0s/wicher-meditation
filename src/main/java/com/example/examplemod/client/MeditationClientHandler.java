package com.example.examplemod.client;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.ExampleModClient;

import com.zigythebird.playeranim.animation.PlayerAnimationController;
import com.zigythebird.playeranim.api.PlayerAnimationAccess;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.resources.ResourceLocation;

import java.util.UUID;


public class MeditationClientHandler {


    public static void handle(
            UUID playerUUID,
            boolean active
    ) {


        Minecraft minecraft = Minecraft.getInstance();


        if (minecraft.level == null)
            return;



        AbstractClientPlayer player = null;


        for (var p : minecraft.level.players()) {

            if (p.getUUID().equals(playerUUID)) {

                player = (AbstractClientPlayer) p;
                break;
            }
        }


        if (player == null)
            return;



        PlayerAnimationController controller =
                (PlayerAnimationController)
                        PlayerAnimationAccess
                                .getPlayerAnimationLayer(
                                        player,
                                        ExampleModClient.ANIMATION_LAYER
                                );



        if (active) {

            controller.triggerAnimation(
                    ResourceLocation.fromNamespaceAndPath(
                            ExampleMod.MODID,
                            "meditate-in"
                    )
            );


        } else {

            controller.triggerAnimation(
                    ResourceLocation.fromNamespaceAndPath(
                            ExampleMod.MODID,
                            "meditate-out"
                    )
            );

        }
    }
}