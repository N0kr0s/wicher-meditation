package com.nokros.wichermeditation.client;


import com.nokros.wichermeditation.WicherMeditationMod;

import net.minecraft.client.Minecraft;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;



@EventBusSubscriber(
        modid = WicherMeditationMod.MODID,
        value = Dist.CLIENT
)
public class MeditationClientTick {


    private static boolean wasSleeping = false;



    @SubscribeEvent
    public static void tick(ClientTickEvent.Post event) {


        Minecraft mc =
                Minecraft.getInstance();



        if(mc.player == null)
            return;




        boolean sleeping =
                mc.player.isSleeping();




        if(sleeping && !wasSleeping) {


            WicherMeditationMod.LOGGER.info(
                    "Client detected sleep start"
            );


            wasSleeping = true;

        }




        if(!sleeping && wasSleeping) {


            wasSleeping = false;



            if(MeditationClientState.isMeditating()) {


                MeditationAnimationController.playOut();



                MeditationClientState.stop();


            }

        }

    }

}