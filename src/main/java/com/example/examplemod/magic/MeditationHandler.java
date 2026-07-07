package com.example.examplemod.magic;

import com.example.examplemod.ExampleMod;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import com.example.examplemod.network.MeditationSyncPayload;
import net.neoforged.neoforge.network.PacketDistributor;

public class MeditationHandler {

    private static final Set<UUID> MEDITATING =
            new HashSet<>();


    /**
     * Начать медитацию
     */
    public static void start(ServerPlayer player) {

        if (MEDITATING.contains(player.getUUID()))
            return;


        MEDITATING.add(player.getUUID());

        PacketDistributor.sendToPlayersTrackingEntity(
                player,
                new MeditationSyncPayload(
                        player.getUUID(),
                        true
                )
        );


        player.addEffect(
                new MobEffectInstance(
                        MobEffects.REGENERATION,
                        20 * 30,
                        0,
                        false,
                        false
                )
        );


        ExampleMod.LOGGER.info(
                "{} entered meditation",
                player.getName().getString()
        );
    }


    /**
     * Проверка состояния
     */
    public static boolean isMeditating(ServerPlayer player) {

        return MEDITATING.contains(
                player.getUUID()
        );
    }


    /**
     * Выход из медитации
     */
    public static void stop(ServerPlayer player) {

        MEDITATING.remove(
                player.getUUID()
        );

        PacketDistributor.sendToPlayersTrackingEntity(
                player,
                new MeditationSyncPayload(
                        player.getUUID(),
                        false
                )
        );

        ExampleMod.LOGGER.info(
                "{} left meditation",
                player.getName().getString()
        );
    }
}