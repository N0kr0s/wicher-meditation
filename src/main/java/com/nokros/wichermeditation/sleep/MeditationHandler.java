package com.nokros.wichermeditation.sleep;

import com.nokros.wichermeditation.WicherMeditationMod;
import com.mojang.datafixers.util.Either;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Unit;
import net.minecraft.world.entity.player.Player;

public class MeditationHandler {

    public static boolean meditate(ServerPlayer player) {

        WicherMeditationMod.LOGGER.info("Meditation requested.");

        if (player.isSleeping()) {

            MeditationData.stop(player.getUUID());

            player.stopSleepInBed(false, true);

            return false;
        }


        BlockPos pos = player.blockPosition();

        MeditationData.allowStart(player.getUUID());
        Either<Player.BedSleepingProblem, Unit> result;
        try {
            result = player.startSleepInBed(pos);
        } finally {
            MeditationData.consumeStartPermission(player.getUUID());
        }


        if (result.left().isPresent()) {

            WicherMeditationMod.LOGGER.info(
                    "Sleep failed: {}",
                    result.left().get()
            );

            return false;
        }


        MeditationData.start(player.getUUID());

        return true;
    }
}
