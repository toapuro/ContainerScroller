package dev.toapuro.containerscroller.client.packet;

import dev.toapuro.containerscroller.api.packet.IClientboundPacket;
import dev.toapuro.containerscroller.client.resource.BlockResourceHolder;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class ContainerContentPacket implements IClientboundPacket {

    private final BlockPos blockPos;
    private final List<ItemStack> itemStacks;

    public ContainerContentPacket(BlockPos blockPos, List<ItemStack> itemStacks) {
        this.blockPos = blockPos;
        this.itemStacks = itemStacks;
    }

    @Override
    public void encode(FriendlyByteBuf buf) {
        buf.writeBlockPos(blockPos);
        buf.writeVarInt(itemStacks.size());
        for (ItemStack itemStack : itemStacks) {
            buf.writeItem(itemStack);
        }
    }

    public static ContainerContentPacket decode(FriendlyByteBuf buf) {
        BlockPos pos = buf.readBlockPos();
        int size = buf.readVarInt();
        List<ItemStack> itemStacks = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            itemStacks.add(buf.readItem());
        }
        return new ContainerContentPacket(pos, itemStacks);
    }

    @Override
    public void handle() {
        BlockResourceHolder.HOLDER.setContent(blockPos, itemStacks);
    }
}
