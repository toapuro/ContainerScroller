package dev.toapuro.containerscroller.client.packet;

import dev.toapuro.containerscroller.api.container.IItemContainerView;
import dev.toapuro.containerscroller.api.packet.IServerboundPacket;
import dev.toapuro.containerscroller.platform.Services;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class RequestContainerPacket implements IServerboundPacket {

    private final BlockPos blockPos;

    public RequestContainerPacket(BlockPos blockPos) {
        this.blockPos = blockPos;
    }

    @Override
    public void encode(FriendlyByteBuf buf) {
        buf.writeBlockPos(blockPos);
    }

    public static RequestContainerPacket decode(FriendlyByteBuf buf) {
        return new RequestContainerPacket(buf.readBlockPos());
    }

    @Override
    public void handle(ServerPlayer sender) {
        Level level = sender.level();

        IItemContainerView view = Services.PLATFORM.getItemContainerView(level, blockPos, null);
        if(view == null) return;

        Iterator<ItemStack> iterator = view.iterator();

        List<ItemStack> stacks = new ArrayList<>();
        while (iterator.hasNext()) {
            ItemStack stack = iterator.next();
            if (stack==null) continue;
            stacks.add(stack);
        }

        ContainerContentPacket packet = new ContainerContentPacket(blockPos, stacks);
        Services.PLATFORM.getNetworkHandler().sendToClient(sender, packet);
    }
}
