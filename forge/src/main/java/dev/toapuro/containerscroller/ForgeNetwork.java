package dev.toapuro.containerscroller;

import dev.toapuro.containerscroller.api.packet.IClientboundPacket;
import dev.toapuro.containerscroller.api.packet.INetworkHandler;
import dev.toapuro.containerscroller.api.packet.IPacket;
import dev.toapuro.containerscroller.api.packet.IServerboundPacket;
import dev.toapuro.containerscroller.client.packet.CommonNetwork;
import dev.toapuro.containerscroller.client.resource.IdWithIndex;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

import java.util.function.Function;
import java.util.function.Supplier;

public class ForgeNetwork implements INetworkHandler {

    private static final String PROTOCOL_VERSION = "1";
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            Constants.NETWORK_ID,
            () -> PROTOCOL_VERSION,
            PROTOCOL_VERSION::equals,
            PROTOCOL_VERSION::equals
    );
    public static final ForgeNetwork NETWORK = new ForgeNetwork();

    public static void registerPackets() {
        CommonNetwork.registerPackets(new PacketRegisterer());
    }

    @Override
    public <T extends IServerboundPacket> void sendToServer(T packet) {
        CHANNEL.sendToServer(packet);
    }

    @Override
    public <T extends IClientboundPacket> void sendToClient(ServerPlayer player, T packet) {
        CHANNEL.sendTo(packet, player.connection.connection, NetworkDirection.PLAY_TO_CLIENT);
    }

    static class PacketRegisterer implements CommonNetwork.PacketRegisterer {
        @Override
        public <T extends IClientboundPacket> void registerClientbound(IdWithIndex identifier, Class<T> type, Function<FriendlyByteBuf, T> decoder) {
            CHANNEL.registerMessage(identifier.id(), type,
                    IPacket::encode,
                    decoder,
                    ForgeNetwork::handleClientboundStatic
            );
        }

        @Override
        public <T extends IServerboundPacket> void registerServerbound(IdWithIndex identifier, Class<T> type, Function<FriendlyByteBuf, T> decoder) {
            CHANNEL.registerMessage(identifier.id(), type,
                    IPacket::encode,
                    decoder,
                    ForgeNetwork::handleServerboundStatic
            );
        }
    }

    public static <T extends IServerboundPacket> void handleServerboundStatic(T packet, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context ctx = contextSupplier.get();
        packet.handle(ctx.getSender());
        ctx.enqueueWork(() -> packet.handleThreadSafe(ctx.getSender()));
        ctx.setPacketHandled(true);
    }

    public static <T extends IClientboundPacket> void handleClientboundStatic(T packet, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context ctx = contextSupplier.get();
        packet.handle();
        ctx.enqueueWork(packet::handleThreadSafe);
        ctx.setPacketHandled(true);
    }
}
