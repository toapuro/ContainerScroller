package dev.toapuro.containerscroller.client.resource;

import net.minecraft.resources.ResourceLocation;

public record IdWithIndex(
        ResourceLocation location,
        int id
) {
}
