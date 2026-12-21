package com.nokros.wichermeditation;


import com.nokros.wichermeditation.client.MeditationAnimationController;
import com.nokros.wichermeditation.client.MeditationClientState;
import com.nokros.wichermeditation.client.MeditationMovementController;
import com.nokros.wichermeditation.client.MeditationSleepController;

import com.zigythebird.playeranim.animation.PlayerAnimationController;
import com.zigythebird.playeranim.api.PlayerAnimationFactory;
import com.zigythebird.playeranimcore.api.firstPerson.FirstPersonConfiguration;
import com.zigythebird.playeranimcore.api.firstPerson.FirstPersonMode;
import com.zigythebird.playeranimcore.enums.PlayState;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.InBedChatScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.RenderPlayerEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;

import org.lwjgl.glfw.GLFW;



@Mod(value = WicherMeditationMod.MODID, dist = Dist.CLIENT)
@EventBusSubscriber(
        modid = WicherMeditationMod.MODID,
        value = Dist.CLIENT
)
public class WicherMeditationModClient {
    public WicherMeditationModClient(ModContainer container) {
        container.registerConfig(ModConfig.Type.CLIENT, Config.SPEC);
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }



    public static final KeyMapping MEDITATE =
            new KeyMapping(
                    "key.wichermeditation.meditate",
                    GLFW.GLFW_KEY_G,
                    "key.categories.wichermeditation"
            );


    @SubscribeEvent
    public static void labelMeditationButton(ScreenEvent.Render.Pre event) {
        // The server can confirm meditation after the sleep screen has opened.
        if (!(event.getScreen() instanceof InBedChatScreen screen) || !MeditationClientState.isMeditating()) {
            return;
        }

        for (var child : screen.children()) {
            if (child instanceof Button button
                    && button.getMessage().getContents() instanceof TranslatableContents text
                    && text.getKey().equals("multiplayer.stopSleeping")) {
                button.setMessage(Component.translatable("wichermeditation.exit"));
                return;
            }
        }
    }

    @SubscribeEvent
    public static void renderSleepingArms(RenderPlayerEvent.Pre event) {
        Minecraft mc = Minecraft.getInstance();
        if (event.getEntity() != mc.player || mc.getCameraEntity() != mc.player
                || !mc.options.getCameraType().isFirstPerson() || !mc.player.isSleeping()
                || !MeditationClientState.isMeditating()) {
            return;
        }

        if (!Config.FIRST_PERSON_ANIMATION.get()) {
            // Vanilla still renders the sleeping camera entity in first person.
            event.setCanceled(true);
            return;
        }

        var controller = MeditationAnimationController.getController(mc.player);
        if (controller != null && controller.isActive()) {
            // PAL skips sleeping players. It clears this flag after rendering the camera entity.
            FirstPersonMode.setFirstPersonPass(true);
        }
    }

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
                    player -> {
                        var layer = new PlayerAnimationController(player, (controller, state, setter) -> PlayState.CONTINUE);
                        layer.setFirstPersonModeHandler(animation -> Config.FIRST_PERSON_ANIMATION.get()
                                ? FirstPersonMode.THIRD_PERSON_MODEL : FirstPersonMode.NONE);
                        layer.setFirstPersonConfiguration(new FirstPersonConfiguration()
                                .setShowLeftArm(true).setShowRightArm(true)
                                .setShowLeftItem(false).setShowRightItem(false));
                        return layer;
                    }
            );


        });

    }

}
