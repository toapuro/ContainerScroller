package dev.toapuro.containerscroller.platform;

import dev.toapuro.containerscroller.ForgeNetwork;
import dev.toapuro.containerscroller.api.container.IItemContainerView;
import dev.toapuro.containerscroller.api.packet.INetworkHandler;
import dev.toapuro.containerscroller.container.ForgeItemContainerView;
import dev.toapuro.containerscroller.platform.services.IPlatformHelper;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.extensions.IForgePlayer;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.FMLLoader;
import net.minecraftforge.items.IItemHandler;

import javax.annotation.Nullable;

public class ForgePlatformHelper implements IPlatformHelper {

    @Override
    public String getPlatformName() {

        return "Forge";
    }

    @Override
    public boolean isModLoaded(String modId) {

        return ModList.get().isLoaded(modId);
    }

    @Override
    public boolean isDevelopmentEnvironment() {

        return !FMLLoader.isProduction();
    }

    @Override
    public double getPlayerBlockReach(MultiPlayerGameMode gameMode, Entity entity) {
        float reach = gameMode.getPickRange();
        if(entity instanceof IForgePlayer forgePlayer) {
            reach = (float) Math.max(reach, forgePlayer.getBlockReach());
        }
        return reach;
    }

    @Override
    public INetworkHandler getNetworkHandler() {
        return ForgeNetwork.NETWORK;
    }

    @Override
    @Nullable
    public IItemContainerView getItemContainerView(Level level, BlockPos blockPos, @Nullable Direction side) {
        BlockEntity blockEntity = level.getBlockEntity(blockPos);
        if(blockEntity == null) return null;

        LazyOptional<IItemHandler> capability = blockEntity.getCapability(ForgeCapabilities.ITEM_HANDLER, side);
        if(capability.isPresent()) {
            return new ForgeItemContainerView(capability.orElseThrow(IllegalStateException::new));
        }

        return null;
    }
}