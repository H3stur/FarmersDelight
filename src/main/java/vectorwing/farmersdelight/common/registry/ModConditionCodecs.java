package vectorwing.farmersdelight.common.registry;

import vectorwing.farmersdelight.common.crafting.condition.WanderingTraderSellsItemsCondition;
import vectorwing.farmersdelight.common.crafting.condition.FarmersBuyCropsCondition;
import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.crafting.condition.VanillaCrateEnabledCondition;

import java.util.function.Supplier;

@SuppressWarnings("unused")
public class ModConditionCodecs
{
	public static final DeferredRegister<MapCodec<? extends ICondition>> CONDITION_CODECS = DeferredRegister.create(NeoForgeRegistries.CONDITION_SERIALIZERS, FarmersDelight.MODID);

	public static final Supplier<MapCodec<? extends ICondition>> VANILLA_CRATE_ENABLED = CONDITION_CODECS.register("vanilla_crates_enabled", () -> VanillaCrateEnabledCondition.CODEC);
	public static final Supplier<MapCodec<? extends ICondition>> FARMERS_BUY_CROPS = CONDITION_CODECS.register("farmers_buy_crops", () -> FarmersBuyCropsCondition.CODEC);
	public static final Supplier<MapCodec<? extends ICondition>> WANDERING_TRADER_SELLS_ITEMS = CONDITION_CODECS.register("wandering_trader_sells_items", () -> WanderingTraderSellsItemsCondition.CODEC);
}
