package com.example.examplemod;

import com.zigythebird.playeranim.animation.PlayerAnimationController;
import com.zigythebird.playeranim.api.PlayerAnimationFactory;
import com.zigythebird.playeranimcore.enums.PlayState;

import net.minecraft.resources.ResourceLocation;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;


@Mod(value = ExampleMod.MODID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = ExampleMod.MODID, value = Dist.CLIENT)
public class ExampleModClient {


    public static final ResourceLocation ANIMATION_LAYER =
            ResourceLocation.fromNamespaceAndPath(
                    ExampleMod.MODID,
                    "main"
            );


    public ExampleModClient(ModContainer container, IEventBus modBus) {

        container.registerExtensionPoint(
                IConfigScreenFactory.class,
                ConfigurationScreen::new
        );

    }



    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {


        ExampleMod.LOGGER.info(
                "Meditation animation system loaded"
        );


        event.enqueueWork(() -> {


            PlayerAnimationFactory.ANIMATION_DATA_FACTORY.registerFactory(

                    ANIMATION_LAYER,

                    1000,


                    player -> new PlayerAnimationController(

                            player,


                            (controller, state, setter) -> {

                                /*
                                 * ВАЖНО:
                                 *
                                 * Мы не управляем анимацией здесь.
                                 * Она запускается вручную через triggerAnimation().
                                 *
                                 * CONTINUE нужен, чтобы слой
                                 * не выгружался.
                                 */


                                return PlayState.CONTINUE;
                            }
                    )
            );
            ExampleMod.LOGGER.info("Animation factory registered!");

        });


    }

}