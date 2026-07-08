package com.example.examplemod.sleep;

import com.example.examplemod.ExampleMod;
import com.mojang.datafixers.util.Either;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Unit;
import net.minecraft.world.entity.player.Player;

public class MeditationHandler {

    public static boolean meditate(ServerPlayer player) {

        ExampleMod.LOGGER.info("Meditation requested.");

        if (player.isSleeping()) {

            MeditationData.stop(player.getUUID());

            player.stopSleepInBed(false, true);

            return false;
        }


        BlockPos pos = player.blockPosition();


        Either<Player.BedSleepingProblem, Unit> result =
                player.startSleepInBed(pos);


        if (result.left().isPresent()) {

            ExampleMod.LOGGER.info(
                    "Sleep failed: {}",
                    result.left().get()
            );

            return false;
        }


        MeditationData.start(player.getUUID());

        return true;
    }
}