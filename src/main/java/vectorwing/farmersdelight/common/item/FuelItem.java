package vectorwing.farmersdelight.common.item;

import net.minecraft.world.item.Item;


/**
 * Deprecated - Fuel is now an item component: {@link net.minecraft.core.component.DataComponents#COOKING_FUEL}.
 */
@Deprecated(forRemoval = true)
public class FuelItem extends Item
{
	public final int burnTime;

	public FuelItem(Properties properties) {
		super(properties);
		this.burnTime = 100;
	}

	public FuelItem(Properties properties, int burnTime) {
		super(properties);
		this.burnTime = burnTime;
	}
}
