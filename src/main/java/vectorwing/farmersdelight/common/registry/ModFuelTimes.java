package vectorwing.farmersdelight.common.registry;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootPredicates;
import net.minecraft.world.level.storage.loot.providers.number.ints.ConditionalValue;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import vectorwing.farmersdelight.FarmersDelight;

/**
 * Burn times which have no equivalent among vanilla fuels.
 */
public class ModFuelTimes
{
	public static final ResourceKey<ContextIntProvider> CANVAS = key("cooking/time_canvas");
	public static final ResourceKey<ContextIntProvider> STRAW_BALE = key("cooking/time_straw_bale");

	private static ResourceKey<ContextIntProvider> key(String name) {
		return ResourceKey.create(Registries.CONTEXT_INT_PROVIDER, FarmersDelight.id(name));
	}

	public static void bootstrap(BootstrapContext<ContextIntProvider> context) {
		HolderGetter<LootItemCondition> predicates = context.lookup(Registries.PREDICATE);
		HolderGetter<ContextIntProvider> providers = context.lookup(Registries.CONTEXT_INT_PROVIDER);
		context.register(CANVAS, burnTime(predicates, providers, 400));
		context.register(STRAW_BALE, burnTime(predicates, providers, 1000));
	}

	/**
	 * Mirrors vanilla fuels: the burn time is halved in faster furnaces, such as smokers and blast furnaces.
	 */
	private static ContextIntProvider burnTime(HolderGetter<LootItemCondition> predicates, HolderGetter<ContextIntProvider> providers, int ticks) {
		return ContextIntProviders.div(
			ContextIntProviders.exactly(ticks),
			Holder.direct(new ConditionalValue(
				predicates.getOrThrow(LootPredicates.FAST_FURNACE),
				providers.getOrThrow(ContextIntProviders.COOKING_FAST_BURN_TIME_REDUCTION_FACTOR),
				providers.getOrThrow(ContextIntProviders.COOKING_NORMAL_BURN_TIME_REDUCTION_FACTOR)
			))
		).value();
	}
}
