package dev.toapuro.containerscroller;

import dev.toapuro.containerscroller.client.renderer.IHudRenderer;
import dev.toapuro.containerscroller.client.renderer.OverlayRegistry;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.resources.ResourceLocation;

public class FabricContainerScroller implements ModInitializer {
    
    @Override
    public void onInitialize() {
        registerHuds();
        FabricNetwork.registerPackets();
    }

    private void registerHuds() {
        OverlayRegistry.registerRenderers(this::registerHudRenderer);
    }

    private void registerHudRenderer(ResourceLocation location, IHudRenderer renderer) {
        HudRenderCallback.EVENT.register(location, renderer::render);
    }
}
