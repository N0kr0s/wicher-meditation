package com.example.examplemod.network;

import com.example.examplemod.ExampleMod;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record MeditatePayload() implements CustomPacketPayload {

    public static final Type<MeditatePayload> TYPE =
            new Type<>(
                    ResourceLocation.fromNamespaceAndPath(
                            ExampleMod.MODID,
                            "meditate"
                    )
            );


    public static final StreamCodec<RegistryFriendlyByteBuf, MeditatePayload> STREAM_CODEC =
            StreamCodec.unit(
                    new MeditatePayload()
            );


    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }


    public static void handle(
            MeditatePayload payload,
            IPayloadContext context
    ) {

        context.enqueueWork(() -> {

            if (context.player() == null)
                return;


            var player = context.player();

            if (player instanceof ServerPlayer serverPlayer) {

                com.example.examplemod.magic.MeditationHandler.start(
                        serverPlayer
                );

            }


            /*
             Тут будет логика сервера:

             - выдача состояния медитации
             - запуск таймера
             - реген маны
             - проверка условий
             - эффекты

             */
        });
    }
}