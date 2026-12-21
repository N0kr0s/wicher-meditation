package com.nokros.wichermeditation.client;

public class MeditationClientState {

    private static boolean meditationSleep = false;


    public static void start() {

        meditationSleep = true;

        System.out.println(
                "[WicherMeditation] Meditation flag TRUE"
        );
    }


    public static void stop() {

        meditationSleep = false;

        System.out.println(
                "[WicherMeditation] Meditation flag FALSE"
        );
    }

    public static void handleServerState(boolean started) {
        if (started) {
            MeditationMovementController.unlock();
            start();
            return;
        }

        if (meditationSleep || MeditationMovementController.isLocked()) {
            MeditationAnimationController.playOut();
        } else {
            MeditationMovementController.unlock();
        }
        stop();
    }


    public static boolean isMeditating() {

        return meditationSleep;
    }
}
