package com.example.examplemod.magic;

import net.minecraft.server.level.ServerPlayer;

public class MeditationRestrictionHandler {


    /**
     * Можно ли игроку выполнять действия
     */
    public static boolean canAct(ServerPlayer player) {

        return !MeditationHandler.isMeditating(player);

    }


    /**
     * Проверка движения
     */
    public static boolean canMove(ServerPlayer player) {

        return !MeditationHandler.isMeditating(player);

    }


    /**
     * Проверка боя
     */
    public static boolean canAttack(ServerPlayer player) {

        return !MeditationHandler.isMeditating(player);

    }
}