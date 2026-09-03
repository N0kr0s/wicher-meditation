package com.nokros.wichermeditation.client;


import com.nokros.wichermeditation.sleep.MeditationHandler;

import net.minecraft.client.Minecraft;



public class MeditationSleepController {


    private static int timer = -1;




    public static void startMeditation() {


        if(timer != -1)
            return;



        MeditationMovementController.lock();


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



            if(mc.player == null)
                return;



            var server =
                    mc.getSingleplayerServer();



            if(server != null) {



                var serverPlayer =
                        server.getPlayerList()
                                .getPlayer(
                                        mc.player.getUUID()
                                );



                if(serverPlayer != null) {



                    boolean started =
                            MeditationHandler.meditate(
                                    serverPlayer
                            );



                    if(started) {


                        MeditationMovementController.unlock();


                        MeditationClientState.start();


                    }

                }

            }


            timer = -1;

        }

    }

}