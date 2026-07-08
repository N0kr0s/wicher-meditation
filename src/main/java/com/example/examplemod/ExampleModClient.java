package com.example.examplemod;

import com.example.examplemod.client.MeditationClientState;
import com.example.examplemod.sleep.MeditationHandler;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(modid = ExampleMod.MODID, value = Dist.CLIENT)
public class ExampleModClient {

    public static final KeyMapping MEDITATE = new KeyMapping(
            "key.examplemod.meditate",
            GLFW.GLFW_KEY_G,
            "key.categories.gameplay"
    );

    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(MEDITATE);
    }

    @SubscribeEvent
    public static void clientTick(ClientTickEvent.Post event) {

        Minecraft mc = Minecraft.getInstance();

        if (mc.player == null)
            return;

        while (MEDITATE.consumeClick()) {

            ExampleMod.LOGGER.info("Pressed G");

            if (mc.getSingleplayerServer() != null) {

                var serverPlayer = mc.getSingleplayerServer()
                        .getPlayerList()
                        .getPlayer(mc.player.getUUID());

                if (serverPlayer != null) {

                    ExampleMod.LOGGER.info("Found ServerPlayer!");

                    boolean started =
                            MeditationHandler.meditate(serverPlayer);


                    if (started) {
                        MeditationClientState.start();
                    }

                } else {

                    ExampleMod.LOGGER.info("ServerPlayer == null");

                }

            } else {

                ExampleMod.LOGGER.info("Not in singleplayer");

            }
        }
    }
}