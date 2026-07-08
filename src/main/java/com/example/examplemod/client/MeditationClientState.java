package com.example.examplemod.client;

public class MeditationClientState {

    private static boolean meditationSleep = false;


    public static void start() {

        meditationSleep = true;

        System.out.println(
                "[ExampleMod] Meditation flag TRUE"
        );
    }


    public static void stop() {

        meditationSleep = false;

        System.out.println(
                "[ExampleMod] Meditation flag FALSE"
        );
    }


    public static boolean isMeditating() {

        return meditationSleep;
    }
}