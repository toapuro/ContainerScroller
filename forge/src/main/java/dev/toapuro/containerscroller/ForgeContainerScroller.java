package dev.toapuro.containerscroller;

import dev.toapuro.containerscroller.client.renderer.IHudRenderer;
import dev.toapuro.containerscroller.client.renderer.OverlayRegistry;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.client.gui.overlay.ForgeGui;
import net.minecraftforge.client.gui.overlay.IGuiOverlay;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(Constants.MOD_ID)
public class ForgeContainerScroller {
    
    public ForgeContainerScroller() {
        FMLJavaModLoadingContext context = FMLJavaModLoadingContext.get();
        IEventBus modEventBus = context.getModEventBus();
        modEventBus.addListener(this::registerOverlays);

        ForgeNetwork.registerPackets();
    }

    public void registerOverlays(RegisterGuiOverlaysEvent event) {
        OverlayRegistry.registerRenderers((location, renderer) -> registerOverlay(event, location, renderer));
    }

    @SuppressWarnings("Convert2Lambda")
    public void registerOverlay(RegisterGuiOverlaysEvent event, ResourceLocation location, IHudRenderer renderer) {
        event.registerAboveAll(location.getPath(), new IGuiOverlay() {
            @Override
            public void render(ForgeGui forgeGui, GuiGraphics guiGraphics, float partialTick, int screenWidth, int screenHeight) {
                renderer.render(guiGraphics, partialTick);
            }
        });
    }
}