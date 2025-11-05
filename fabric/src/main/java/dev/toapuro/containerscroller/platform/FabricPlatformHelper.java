package dev.toapuro.containerscroller.platform;

import dev.toapuro.containerscroller.FabricNetwork;
import dev.toapuro.containerscroller.api.container.IItemContainerView;
import dev.toapuro.containerscroller.api.packet.INetworkHandler;
import dev.toapuro.containerscroller.container.FabricItemContainerView;
import dev.toapuro.containerscroller.platform.services.IPlatformHelper;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class FabricPlatformHelper implements IPlatformHelper {

    @Override
    public String getPlatformName() {
        return "Fabric";
    }

    @Override
    public boolean isModLoaded(String modId) {

        return FabricLoader.getInstance().isModLoaded(modId);
    }

    @Override
    public boolean isDevelopmentEnvironment() {

        return FabricLoader.getInstance().isDevelopmentEnvironment();
    }

    @Override
    public double getPlayerBlockReach(MultiPlayerGameMode gameMode, Entity entity) {
        return gameMode.getPickRange();
    }

    @Override
    public INetworkHandler getNetworkHandler() {
        return FabricNetwork.NETWORK;
    }

    @SuppressWarnings("UnstableApiUsage")
    @Override
    public @Nullable IItemContainerView getItemContainerView(Level level, BlockPos blockPos, @Nullable Direction side) {
        Storage<ItemVariant> storage = ItemStorage.SIDED.find(level, blockPos, side);
        if(storage == null) {
            return null;
        }
        return new FabricItemContainerView(storage);
    }
}
