package dev.toapuro.containerscroller.client.packet;

import dev.toapuro.containerscroller.Constants;
import dev.toapuro.containerscroller.api.packet.IClientboundPacket;
import dev.toapuro.containerscroller.api.packet.IServerboundPacket;
import dev.toapuro.containerscroller.client.resource.IdWithIndex;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

import java.util.function.Function;

public class CommonNetwork {

    @SuppressWarnings("UnusedAssignment")
    public static void registerPackets(PacketRegisterer registerer) {
        int packedId = 0;
        registerer.registerServerbound(new IdWithIndex(new ResourceLocation(Constants.MOD_ID, "request_container"), packedId++),
                RequestContainerPacket.class,
                RequestContainerPacket::decode
        );
        registerer.registerClientbound(new IdWithIndex(new ResourceLocation(Constants.MOD_ID, "receive_container"), packedId++),
                ContainerContentPacket.class,
                ContainerContentPacket::decode
        );
    }

    public interface PacketRegisterer {
        <T extends IClientboundPacket> void registerClientbound(IdWithIndex identifier, Class<T> type, Function<FriendlyByteBuf, T> decoder);
        <T extends IServerboundPacket> void registerServerbound(IdWithIndex identifier, Class<T> type, Function<FriendlyByteBuf, T> decoder);
    }
}
