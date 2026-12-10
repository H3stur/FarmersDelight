package vectorwing.farmersdelight.common.block.entity.inventory;

import net.minecraft.core.NonNullList;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemStacksResourceHandler;
import net.neoforged.neoforge.transfer.transaction.Transaction;

/**
 * An item handler which can be read from and written to in terms of ItemStacks.
 * Stacks are always copies: any change made to them must be written back with {@link #setStackInSlot}.
 * <p>
 * Contents are saved in the same format as older versions of the mod, so existing worlds keep their items,
 * and so the items stored within are still handled by data fixers.
 */
public class ItemStackInventory extends ItemStacksResourceHandler
{
	public ItemStackInventory(int size) {
		super(size);
	}

	public ItemStack getStackInSlot(int slot) {
		return this.stacks.get(slot).copy();
	}

	public void setStackInSlot(int slot, ItemStack stack) {
		this.set(slot, ItemResource.of(stack), stack.getCount());
	}

	/**
	 * @return The portion of the given stack that didn't fit in the slot.
	 */
	public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
		if (stack.isEmpty()) {
			return ItemStack.EMPTY;
		}
		try (Transaction transaction = Transaction.openRoot()) {
			int inserted = this.insert(slot, ItemResource.of(stack), stack.getCount(), transaction);
			if (!simulate) {
				transaction.commit();
			}
			return inserted >= stack.getCount() ? ItemStack.EMPTY : stack.copyWithCount(stack.getCount() - inserted);
		}
	}

	public ItemStack extractItem(int slot, int amount) {
		ItemResource resource = this.getResource(slot);
		if (resource.isEmpty() || amount <= 0) {
			return ItemStack.EMPTY;
		}
		try (Transaction transaction = Transaction.openRoot()) {
			int extracted = this.extract(slot, resource, amount, transaction);
			transaction.commit();
			return extracted > 0 ? resource.toStack(extracted) : ItemStack.EMPTY;
		}
	}

	@Override
	public void serialize(ValueOutput output) {
		ContainerHelper.saveAllItems(output, this.stacks);
	}

	@Override
	public void deserialize(ValueInput input) {
		NonNullList<ItemStack> loadedStacks = NonNullList.withSize(this.size(), ItemStack.EMPTY);
		ContainerHelper.loadAllItems(input, loadedStacks);
		this.setStacks(loadedStacks);
	}
}
