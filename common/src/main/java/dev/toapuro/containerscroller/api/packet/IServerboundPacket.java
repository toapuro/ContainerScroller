package dev.toapuro.containerscroller.api.packet;

import net.minecraft.server.level.ServerPlayer;

public interface IServerboundPacket extends IPacket {
    void handle(ServerPlayer sender);
    default void handleThreadSafe(ServerPlayer sender) {}
}
