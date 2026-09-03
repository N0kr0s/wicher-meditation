package com.nokros.wichermeditation;


import com.nokros.wichermeditation.client.MeditationAnimationController;
import com.nokros.wichermeditation.client.MeditationMovementController;
import com.nokros.wichermeditation.client.MeditationSleepController;

import com.zigythebird.playeranim.animation.PlayerAnimationController;
import com.zigythebird.playeranim.api.PlayerAnimationFactory;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;

import org.lwjgl.glfw.GLFW;



@EventBusSubscriber(
        modid = WicherMeditationMod.MODID,
        value = Dist.CLIENT
)
public class WicherMeditationModClient {



    public static final KeyMapping MEDITATE =
            new KeyMapping(
                    "key.wichermeditation.meditate",
                    GLFW.GLFW_KEY_G,
                    "key.categories.wichermeditation"
            );




    @SubscribeEvent
    public static void registerKeys(
            RegisterKeyMappingsEvent event
    ) {

        event.register(MEDITATE);

    }





    @SubscribeEvent
    public static void clientTick(
            ClientTickEvent.Post event
    ) {


        Minecraft mc =
                Minecraft.getInstance();



        if(mc.player == null)
            return;



        MeditationSleepController.tick();

        MeditationAnimationController.tick();

        MeditationMovementController.tick();




        while(MEDITATE.consumeClick()) {


            MeditationSleepController.startMeditation();


        }

    }





    @SubscribeEvent
    static void onClientSetup(
            FMLClientSetupEvent event
    ) {


        event.enqueueWork(() -> {


            PlayerAnimationFactory.ANIMATION_DATA_FACTORY.registerFactory(
                    MeditationAnimationController.ANIMATION_LAYER,
                    1000,
                    player -> new PlayerAnimationController(
                            player,
                            (controller, state, setter) ->
                                    com.zigythebird.playeranimcore.enums.PlayState.CONTINUE
                    )
            );


        });

    }

}