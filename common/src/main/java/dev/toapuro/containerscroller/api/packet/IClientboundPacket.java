package dev.toapuro.containerscroller.api.packet;

public interface IClientboundPacket extends IPacket {
    void handle();
    default void handleThreadSafe() {}
}
