package com.example.examplemod.network;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.magic.MeditationHandler;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record StopMeditatePayload() implements CustomPacketPayload {


    public static final Type<StopMeditatePayload> TYPE =
            new Type<>(
                    ResourceLocation.fromNamespaceAndPath(
                            ExampleMod.MODID,
                            "stop_meditate"
                    )
            );


    public static final StreamCodec<RegistryFriendlyByteBuf, StopMeditatePayload> STREAM_CODEC =
            StreamCodec.unit(
                    new StopMeditatePayload()
            );


    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }


    public static void handle(
            StopMeditatePayload payload,
            IPayloadContext context
    ) {

        context.enqueueWork(() -> {

            if (context.player() instanceof ServerPlayer player) {

                MeditationHandler.stop(player);

            }

        });
    }
}