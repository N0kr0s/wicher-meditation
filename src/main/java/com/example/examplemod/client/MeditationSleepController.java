package com.example.examplemod.client;


import com.example.examplemod.sleep.MeditationHandler;

import net.minecraft.client.Minecraft;



public class MeditationSleepController {


    private static int timer = -1;



    public static void startMeditation() {


        if(timer != -1)
            return;


        MeditationAnimationController.playIn();


        // 2 секунды
        timer = 40;

    }





    public static void tick() {


        if(timer < 0)
            return;



        timer--;



        if(timer == 0) {


            Minecraft mc =
                    Minecraft.getInstance();



            var server =
                    mc.getSingleplayerServer();



            if(server != null) {


                var player =
                        server.getPlayerList()
                                .getPlayer(
                                        mc.player.getUUID()
                                );


                if(player != null) {


                    boolean started =
                            MeditationHandler.meditate(player);



                    if(started) {

                        MeditationClientState.start();

                    }

                }

            }


            timer = -1;

        }

    }

}