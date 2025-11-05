package dev.toapuro.containerscroller;

import dev.toapuro.containerscroller.api.packet.INetworkHandler;
import dev.toapuro.containerscroller.client.packet.CommonNetwork;
import dev.toapuro.containerscroller.api.packet.IClientboundPacket;
import dev.toapuro.containerscroller.api.packet.IServerboundPacket;
import dev.toapuro.containerscroller.client.resource.IdWithIndex;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

import java.util.function.Function;

public class FabricNetwork implements INetworkHandler {

    public static final FabricNetwork NETWORK = new FabricNetwork(Constants.NETWORK_ID);

    private final ResourceLocation location;

    public FabricNetwork(ResourceLocation location) {
        this.location = location;
    }

    @Override
    public <T extends IServerboundPacket> void sendToServer(T packet) {
        FriendlyByteBuf buf = PacketByteBufs.create();
        packet.encode(buf);
        ClientPlayNetworking.send(location, buf);
    }

    @Override
    public <T extends IClientboundPacket> void sendToClient(ServerPlayer player, T packet) {
        FriendlyByteBuf buf = PacketByteBufs.create();
        packet.encode(buf);
        ServerPlayNetworking.send(player, location, buf);
    }

    public static void registerPackets() {
        CommonNetwork.registerPackets(new PacketRegisterer());
    }

    static class PacketRegisterer implements CommonNetwork.PacketRegisterer {

        @Override
        public <T extends IClientboundPacket> void registerClientbound(IdWithIndex identifier, Class<T> type, Function<FriendlyByteBuf, T> decoder) {
            ClientPlayNetworking.registerGlobalReceiver(identifier.location(), (client, handler, buf, responseSender) -> {
                T packet = decoder.apply(buf);
                packet.handle();
                client.execute(packet::handleThreadSafe);
            });
        }

        @Override
        public <T extends IServerboundPacket> void registerServerbound(IdWithIndex identifier, Class<T> type, Function<FriendlyByteBuf, T> decoder) {
            ServerPlayNetworking.registerGlobalReceiver(identifier.location(), (minecraftServer, sender, serverGamePacketListener, buf, packetSender) -> {
                T packet = decoder.apply(buf);
                packet.handle(sender);
                minecraftServer.execute(() -> packet.handleThreadSafe(sender));
            });
        }
    }
}
