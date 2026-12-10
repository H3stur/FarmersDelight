package vectorwing.farmersdelight.common.item;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;


/**
 * Deprecated - Fuel is now an item component: {@link net.minecraft.core.component.DataComponents#COOKING_FUEL}.
 */
@Deprecated(forRemoval = true)
public class FuelBlockItem extends BlockItem
{
	public final int burnTime;

	public FuelBlockItem(Block block, Properties properties) {
		super(block, properties);
		this.burnTime = 100;
	}

	public FuelBlockItem(Block block, Properties properties, int burnTime) {
		super(block, properties);
		this.burnTime = burnTime;
	}
}
