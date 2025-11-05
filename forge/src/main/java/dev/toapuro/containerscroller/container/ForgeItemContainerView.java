package dev.toapuro.containerscroller.container;

import dev.toapuro.containerscroller.api.container.IItemContainerView;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.IItemHandler;

import javax.annotation.Nonnull;
import java.util.Iterator;

public class ForgeItemContainerView implements IItemContainerView {

    private final IItemHandler itemHandler;

    public ForgeItemContainerView(IItemHandler itemHandler) {
        this.itemHandler = itemHandler;
    }

    @Override
    public int getSlots() {
        return itemHandler.getSlots();
    }

    @Override
    @Nonnull
    public Iterator<ItemStack> iterator() {
        return new Iterator<>() {
            private int slot = 0;

            @Override
            public boolean hasNext() {
                return slot < itemHandler.getSlots();
            }

            @Override
            public ItemStack next() {
                ItemStack stack = itemHandler.getStackInSlot(slot);
                slot++;
                return stack;
            }
        };
    }

    @Override
    public ItemStack getStackInSlot(int slot) {
        return itemHandler.getStackInSlot(slot);
    }

    @Override
    public ItemStack insert(int slot, ItemStack item, boolean simulate) {
        return itemHandler.insertItem(slot, item, simulate);
    }

    @Override
    public ItemStack extract(int slot, ItemStack item, boolean simulate) {
        return itemHandler.extractItem(slot, item.getCount(), simulate);
    }

    @Override
    public boolean canInsert() {
        return true;
    }

    @Override
    public boolean canExtract() {
        return true;
    }
}
