package dev.toapuro.containerscroller.client.resource;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BlockResourceHolder {

    public static final BlockResourceHolder HOLDER = new BlockResourceHolder();

    private final Map<BlockPos, List<ItemStack>> contentMap;

    public BlockResourceHolder() {
        this.contentMap = new HashMap<>();
    }

    public List<ItemStack> getContent(BlockPos blockPos) {
        return contentMap.get(blockPos);
    }

    public void setContent(BlockPos blockPos, List<ItemStack> stacks) {
        contentMap.put(blockPos, stacks);
    }
}
