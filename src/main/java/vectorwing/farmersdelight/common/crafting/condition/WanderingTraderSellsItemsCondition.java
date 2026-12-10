package vectorwing.farmersdelight.common.crafting.condition;

import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.conditions.ICondition;
import org.jetbrains.annotations.NotNull;
import vectorwing.farmersdelight.common.Configuration;

public class WanderingTraderSellsItemsCondition implements ICondition
{

	public static final MapCodec<WanderingTraderSellsItemsCondition> CODEC = MapCodec.unit(new WanderingTraderSellsItemsCondition());
	public static final WanderingTraderSellsItemsCondition INSTANCE = new WanderingTraderSellsItemsCondition();

	public WanderingTraderSellsItemsCondition() {
	}

	@Override
	public boolean test(@NotNull IContext context) {
		return Configuration.ENABLE_WANDERING_TRADER_SELLS_FD_ITEMS.get();
	}

	@Override
	public @NotNull MapCodec<? extends ICondition> codec() {
		return CODEC;
	}

}