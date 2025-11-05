package dev.toapuro.containerscroller.platform.services;

import dev.toapuro.containerscroller.api.container.IItemContainerView;
import dev.toapuro.containerscroller.api.packet.INetworkHandler;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;

public interface IPlatformHelper {

    String getPlatformName();

    boolean isModLoaded(String modId);

    boolean isDevelopmentEnvironment();

    default String getEnvironmentName() {

        return isDevelopmentEnvironment() ? "development" : "production";
    }

    double getPlayerBlockReach(MultiPlayerGameMode gameMode, Entity entity);

    INetworkHandler getNetworkHandler();

    @Nullable
    IItemContainerView getItemContainerView(Level level, BlockPos blockPos, @Nullable Direction side);
}