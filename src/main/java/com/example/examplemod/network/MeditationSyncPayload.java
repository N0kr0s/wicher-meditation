package com.example.examplemod.network;

import com.example.examplemod.ExampleMod;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.UUID;


public record MeditationSyncPayload(
        UUID playerUUID,
        boolean active
) implements CustomPacketPayload {


    public static final Type<MeditationSyncPayload> TYPE =
            new Type<>(
                    ResourceLocation.fromNamespaceAndPath(
                            ExampleMod.MODID,
                            "meditation_sync"
                    )
            );



    public static final StreamCodec<
            RegistryFriendlyByteBuf,
            MeditationSyncPayload
            > STREAM_CODEC =
            StreamCodec.composite(

                    net.minecraft.core.UUIDUtil.STREAM_CODEC,
                    MeditationSyncPayload::playerUUID,

                    net.minecraft.network.codec.ByteBufCodecs.BOOL,
                    MeditationSyncPayload::active,

                    MeditationSyncPayload::new
            );



    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }



    public static void handle(
            MeditationSyncPayload payload,
            IPayloadContext context
    ) {

        context.enqueueWork(() -> {

            com.example.examplemod.client.MeditationClientHandler.handle(
                    payload.playerUUID(),
                    payload.active()
            );

        });
    }
}