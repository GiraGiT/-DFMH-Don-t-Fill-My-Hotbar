package com.example.nohotbarquickmove;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record SettingsPayload(boolean quickMove, boolean pickup) implements CustomPacketPayload {
    public static final Type<SettingsPayload> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(NoHotbarQuickMove.MOD_ID, "settings"));

    public static final StreamCodec<ByteBuf, SettingsPayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL, SettingsPayload::quickMove,
            ByteBufCodecs.BOOL, SettingsPayload::pickup,
            SettingsPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}