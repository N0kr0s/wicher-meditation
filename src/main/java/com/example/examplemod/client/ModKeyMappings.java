package com.example.examplemod.client;

import com.example.examplemod.ExampleMod;

import net.minecraft.client.KeyMapping;

import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

import org.lwjgl.glfw.GLFW;


@EventBusSubscriber(
        modid = ExampleMod.MODID,
        value = net.neoforged.api.distmarker.Dist.CLIENT
)
public class ModKeyMappings {


    public static KeyMapping TEST;


    @SubscribeEvent
    public static void register(
            RegisterKeyMappingsEvent event
    ) {

        TEST = new KeyMapping(
                "key.examplemod.meditate",
                GLFW.GLFW_KEY_G,
                "key.categories.examplemod"
        );


        event.register(TEST);
    }
}