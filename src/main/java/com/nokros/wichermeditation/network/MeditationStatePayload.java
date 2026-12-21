package com.nokros.wichermeditation.network;

import com.nokros.wichermeditation.WicherMeditationMod;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record MeditationStatePayload(boolean started) implements CustomPacketPayload {
    public static final Type<MeditationStatePayload> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(WicherMeditationMod.MODID, "meditation_state")
    );
    public static final StreamCodec<RegistryFriendlyByteBuf, MeditationStatePayload> STREAM_CODEC =
            StreamCodec.composite(ByteBufCodecs.BOOL, MeditationStatePayload::started, MeditationStatePayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
