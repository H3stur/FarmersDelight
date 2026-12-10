package vectorwing.farmersdelight.common.crafting.condition;

import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.conditions.ICondition;
import org.jetbrains.annotations.NotNull;
import vectorwing.farmersdelight.common.Configuration;

public class FarmersBuyCropsCondition implements ICondition
{

	public static final MapCodec<FarmersBuyCropsCondition> CODEC = MapCodec.unit(new FarmersBuyCropsCondition());
	public static final FarmersBuyCropsCondition INSTANCE = new FarmersBuyCropsCondition();

	public FarmersBuyCropsCondition() {
	}

	@Override
	public boolean test(@NotNull IContext context) {
		return Configuration.ENABLE_FARMERS_BUY_FD_CROPS.get();
	}

	@Override
	public @NotNull MapCodec<? extends ICondition> codec() {
		return CODEC;
	}

}