package dev.toapuro.containerscroller.client.resource;

import dev.toapuro.containerscroller.client.packet.RequestContainerPacket;
import dev.toapuro.containerscroller.platform.Services;
import net.minecraft.core.BlockPos;

public class BlockResourceRequester {

    public static BlockResourceRequester INSTANCE = new BlockResourceRequester(1000);

    private final long maxCooldownMs;

    private long lastRequest;

    public BlockResourceRequester(long maxCooldownMs) {
        this.maxCooldownMs = maxCooldownMs;
        this.lastRequest = 0;
    }

    public void requestContent(BlockPos blockPos) {
        if(System.currentTimeMillis() - lastRequest <= maxCooldownMs) {
            return;
        }

        Services.PLATFORM.getNetworkHandler().sendToServer(new RequestContainerPacket(blockPos));
        lastRequest = System.currentTimeMillis();
    }
}
