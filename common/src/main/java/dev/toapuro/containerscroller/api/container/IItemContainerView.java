package dev.toapuro.containerscroller.api.container;

import net.minecraft.world.item.ItemStack;

public interface IItemContainerView extends Iterable<ItemStack> {

    int getSlots();

    ItemStack getStackInSlot(int slot);

    // Returns the remaining item
    ItemStack insert(int slot, ItemStack item, boolean simulate);
    // Returns the extracted item
    ItemStack extract(int slot, ItemStack item, boolean simulate);

    boolean canInsert();
    boolean canExtract();


}
