package dev.toapuro.containerscroller.container;

import com.google.common.collect.Iterators;
import com.google.common.primitives.Ints;
import dev.toapuro.containerscroller.api.container.IItemContainerView;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.fabricmc.fabric.api.transfer.v1.storage.StorageView;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.minecraft.world.item.ItemStack;

import javax.annotation.Nonnull;
import java.util.Iterator;

@SuppressWarnings("UnstableApiUsage")
public class FabricItemContainerView implements IItemContainerView {

    private final Storage<ItemVariant> storage;

    public FabricItemContainerView(Storage<ItemVariant> storage) {
        this.storage = storage;

    }

    @Override
    public int getSlots() {
        return Iterators.size(storage.iterator());
    }

    @Override
    @Nonnull
    public Iterator<ItemStack> iterator() {
        return Iterators.transform(storage.iterator(),
                view -> new ItemStack(view.getResource().getItem(), Ints.saturatedCast(view.getAmount()))
        );
    }

    @Override
    public ItemStack getStackInSlot(int slot) {
        StorageView<ItemVariant> view = Iterators.get(storage.iterator(), slot);
        return view.getResource().toStack(Ints.saturatedCast(view.getAmount()));
    }

    @SuppressWarnings("deprecation")
    @Override
    public ItemStack insert(int slot, ItemStack item, boolean simulate) {
        try (Transaction tx = Transaction.openOuter()) {
            long inserted = storage.insert(ItemVariant.of(item), item.getCount(), Transaction.getCurrentUnsafe());
            if(!simulate) {
                tx.commit();
            }
            return new ItemStack(item.getItem(), Ints.saturatedCast(item.getCount() - inserted));
        }
    }

    @SuppressWarnings("deprecation")
    @Override
    public ItemStack extract(int slot, ItemStack item, boolean simulate) {
        try (Transaction tx = Transaction.openOuter()) {
            long extracted = storage.extract(ItemVariant.of(item), item.getCount(), Transaction.getCurrentUnsafe());
            if(!simulate) {
                tx.commit();
            }
            return new ItemStack(item.getItem(), Ints.saturatedCast(extracted));
        }
    }

    @Override
    public boolean canInsert() {
        return storage.supportsInsertion();
    }

    @Override
    public boolean canExtract() {
        return storage.supportsExtraction();
    }
}
