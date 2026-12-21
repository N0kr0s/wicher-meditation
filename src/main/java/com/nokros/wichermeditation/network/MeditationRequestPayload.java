package com.nokros.wichermeditation.network;

import com.nokros.wichermeditation.WicherMeditationMod;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record MeditationRequestPayload() implements CustomPacketPayload {
    public static final Type<MeditationRequestPayload> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(WicherMeditationMod.MODID, "meditation_request")
    );
    public static final MeditationRequestPayload INSTANCE = new MeditationRequestPayload();
    public static final StreamCodec<RegistryFriendlyByteBuf, MeditationRequestPayload> STREAM_CODEC =
            StreamCodec.unit(INSTANCE);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
