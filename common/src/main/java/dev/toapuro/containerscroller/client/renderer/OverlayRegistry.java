package dev.toapuro.containerscroller.client.renderer;

import dev.toapuro.containerscroller.Constants;
import net.minecraft.resources.ResourceLocation;

public class OverlayRegistry {

    public static IHudRenderer CONTAINER_HUD;

    public static void registerRenderers(OverlayRegisterer registerer) {
        CONTAINER_HUD = registerer.register(new ResourceLocation(Constants.MOD_ID, "container_hud"), new ContainerHudRenderer());
    }

    public interface OverlayRegisterer {
        void registerStatic(ResourceLocation location, IHudRenderer renderer);

        default IHudRenderer register(ResourceLocation location, IHudRenderer renderer) {
            registerStatic(location, renderer);
            return renderer;
        }
    }
}
