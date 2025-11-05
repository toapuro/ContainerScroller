package dev.toapuro.containerscroller.client.renderer;

import dev.toapuro.containerscroller.client.resource.BlockResourceHolder;
import dev.toapuro.containerscroller.client.resource.BlockResourceRequester;
import dev.toapuro.containerscroller.platform.Services;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import java.util.List;
import java.util.Objects;

public class ContainerHudRenderer implements IHudRenderer {

    private final Minecraft instance;

    private int selectedSlot;

    public ContainerHudRenderer() {
        instance = Minecraft.getInstance();
    }

    @Override
    public void render(GuiGraphics graphics, float partialTick) {
        ClientLevel level = instance.level;
        if(level == null) return;

        LocalPlayer player = instance.player;
        if(player == null) return;

        double pickRange = Services.PLATFORM.getPlayerBlockReach(Objects.requireNonNull(instance.gameMode), player);
        HitResult hitResult = player.pick(pickRange, partialTick, false);

        if (hitResult instanceof BlockHitResult blockHitResult) {
            BlockPos blockPos = blockHitResult.getBlockPos();

            List<ItemStack> content = BlockResourceHolder.HOLDER.getContent(blockPos);
            if(content == null) {
                this.requestContent(blockPos);
                return;
            }

            this.renderSlots(graphics, content);
        }
    }

    public void renderSlots(GuiGraphics graphics, List<ItemStack> content) {
        for (int i = 0; i < content.size(); i++) {
            ItemStack stack = content.get(i);

            int delta = i - selectedSlot;
            int y = instance.getWindow().getGuiScaledHeight() / 2 + delta * 20;
            int x = (int) (instance.getWindow().getGuiScaledWidth() * 0.1);

            graphics.renderItem(stack, x, y);
            graphics.drawString(instance.font, stack.getHoverName(), x + 20, y, 0xFFFFFFFF);
        }
    }

    public void scrollSlot(int amount) {
        selectedSlot += amount;
    }

    public void requestContent(BlockPos blockPos) {
        BlockResourceRequester.INSTANCE.requestContent(blockPos);
    }
}
