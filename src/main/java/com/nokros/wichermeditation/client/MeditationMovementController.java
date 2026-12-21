package com.nokros.wichermeditation.client;


import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;


public class MeditationMovementController {


    private static boolean locked = false;



    public static void lock() {

        locked = true;

    }



    public static void unlock() {

        locked = false;

    }



    public static boolean isLocked() {

        return locked;

    }





    public static void tick() {


        if(!locked)
            return;



        LocalPlayer player =
                Minecraft.getInstance().player;



        if(player == null)
            return;




        // запрещаем движение
        player.input.leftImpulse = 0;
        player.input.forwardImpulse = 0;



        // запрещаем физическое движение
        player.setDeltaMovement(
                0,
                player.getDeltaMovement().y,
                0
        );



        // запрещаем прыжок
        player.input.jumping = false;

    }

}