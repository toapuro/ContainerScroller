package dev.toapuro.containerscroller.api.packet;

import net.minecraft.network.FriendlyByteBuf;

public interface IPacket {
    void encode(FriendlyByteBuf buf);
}
