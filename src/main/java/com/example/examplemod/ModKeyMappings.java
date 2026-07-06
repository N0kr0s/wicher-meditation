package com.example.examplemod;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.lwjgl.glfw.GLFW;

public class ModKeyMappings {

    public static final KeyMapping TEST =
            new KeyMapping(
                    "key.examplemod.meditate",
                    InputConstants.Type.KEYSYM,
                    GLFW.GLFW_KEY_G,
                    "key.categories.examplemod"
            );

    public static final KeyMapping PLAY_ANIM =
            new KeyMapping(
                    "key.examplemod.play_anim",
                    InputConstants.Type.KEYSYM,
                    GLFW.GLFW_KEY_R,
                    "key.categories.examplemod"
            );

    @SubscribeEvent
    public static void register(RegisterKeyMappingsEvent event) {
        event.register(TEST);
        event.register(PLAY_ANIM);
    }
}