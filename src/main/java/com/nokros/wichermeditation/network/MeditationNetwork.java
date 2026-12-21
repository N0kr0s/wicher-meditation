package com.nokros.wichermeditation.network;

import com.nokros.wichermeditation.sleep.MeditationHandler;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

public final class MeditationNetwork {
    private MeditationNetwork() {
    }

    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToServer(
                MeditationRequestPayload.TYPE,
                MeditationRequestPayload.STREAM_CODEC,
                (payload, context) -> {
                    if (context.player() instanceof ServerPlayer player) {
                        PacketDistributor.sendToPlayer(
                                player,
                                new MeditationStatePayload(MeditationHandler.meditate(player))
                        );
                    }
                }
        );
        registerClientbound(event);
    }

    public static void registerClientbound(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToClient(
                MeditationStatePayload.TYPE,
                MeditationStatePayload.STREAM_CODEC,
                (payload, context) -> context.enqueueWork(() ->
                        com.nokros.wichermeditation.client.MeditationClientState
                                .handleServerState(payload.started())
                )
        );
    }
}
