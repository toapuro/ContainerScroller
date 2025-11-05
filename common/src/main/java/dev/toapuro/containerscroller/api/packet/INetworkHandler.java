package dev.toapuro.containerscroller.api.packet;

import net.minecraft.server.level.ServerPlayer;

public interface INetworkHandler {
    <T extends IServerboundPacket> void sendToServer(T packet);
    <T extends IClientboundPacket> void sendToClient(ServerPlayer player, T packet);
}
