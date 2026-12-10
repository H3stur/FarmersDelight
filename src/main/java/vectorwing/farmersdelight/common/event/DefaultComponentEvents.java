package vectorwing.farmersdelight.common.event;

import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.VillagerFood;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.Compostable;
import net.minecraft.world.item.component.CookingFuel;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.registry.ModFuelTimes;
import vectorwing.farmersdelight.common.registry.ModItems;

import java.util.function.Supplier;

/**
 * Fuel, compost and villager food values are item components as of 26.3, instead of data maps or hardcoded lists.
 */
@EventBusSubscriber(modid = FarmersDelight.MODID)
public class DefaultComponentEvents
{
	@SubscribeEvent
	public static void onModifyDefaultComponents(ModifyDefaultComponentsEvent event) {
		fuel(event, ContextIntProviders.COOKING_TIME_WOOD_ITEMS_EXTRA_SMALL,
			ModItems.HALF_TATAMI_MAT,
			ModItems.STRAW);
		fuel(event, ContextIntProviders.COOKING_TIME_WOOD_ITEMS_LARGE,
			ModItems.CUTTING_BOARD,
			ModItems.ROPE,
			ModItems.SAFETY_NET,
			ModItems.FULL_TATAMI_MAT,
			ModItems.CANVAS_RUG,
			ModItems.ROPE_FENCE,
			ModItems.ROPE_FENCE_GATE,
			ModItems.TREE_BARK);
		fuel(event, ContextIntProviders.COOKING_TIME_WOOD_BLOCKS,
			ModItems.WOODEN_BASKET,
			ModItems.BAMBOO_BASKET,
			ModItems.OAK_CABINET,
			ModItems.SPRUCE_CABINET,
			ModItems.BIRCH_CABINET,
			ModItems.JUNGLE_CABINET,
			ModItems.ACACIA_CABINET,
			ModItems.DARK_OAK_CABINET,
			ModItems.MANGROVE_CABINET,
			ModItems.CHERRY_CABINET,
			ModItems.BAMBOO_CABINET);
		fuel(event, ModFuelTimes.CANVAS,
			ModItems.TATAMI,
			ModItems.CANVAS);
		fuel(event, ModFuelTimes.STRAW_BALE,
			ModItems.STRAW_BALE);

		compostable(event, ContextIntProviders.COMPOSTABLE_LOW,
			ModItems.TREE_BARK,
			ModItems.STRAW,
			ModItems.CABBAGE_SEEDS,
			ModItems.TOMATO_SEEDS,
			ModItems.RICE,
			ModItems.RICE_PANICLE,
			ModItems.SANDY_SHRUB);
		compostable(event, ContextIntProviders.COMPOSTABLE_LOW_MEDIUM,
			ModItems.PUMPKIN_SLICE,
			ModItems.CABBAGE_LEAF,
			ModItems.KELP_ROLL_SLICE);
		compostable(event, ContextIntProviders.COMPOSTABLE_MEDIUM,
			ModItems.CABBAGE,
			ModItems.ONION,
			ModItems.TOMATO,
			ModItems.WILD_CABBAGES,
			ModItems.WILD_ONIONS,
			ModItems.WILD_TOMATOES,
			ModItems.WILD_CARROTS,
			ModItems.WILD_POTATOES,
			ModItems.WILD_BEETROOTS,
			ModItems.WILD_RICE,
			ModItems.PIE_CRUST);
		compostable(event, ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH,
			ModItems.RICE_BALE,
			ModItems.SWEET_BERRY_COOKIE,
			ModItems.HONEY_COOKIE,
			ModItems.CAKE_SLICE,
			ModItems.APPLE_PIE_SLICE,
			ModItems.SWEET_BERRY_CHEESECAKE_SLICE,
			ModItems.CHOCOLATE_PIE_SLICE,
			ModItems.RAW_PASTA,
			ModItems.ROTTEN_TOMATO,
			ModItems.KELP_ROLL);
		compostable(event, ContextIntProviders.COMPOSTABLE_ALWAYS_ADD_ONE,
			ModItems.APPLE_PIE,
			ModItems.SWEET_BERRY_CHEESECAKE,
			ModItems.CHOCOLATE_PIE,
			ModItems.DUMPLINGS,
			ModItems.STUFFED_PUMPKIN_BLOCK,
			ModItems.BROWN_MUSHROOM_COLONY,
			ModItems.RED_MUSHROOM_COLONY);

		villagerFood(event, 1, ModItems.CABBAGE, ModItems.TOMATO, ModItems.ONION);
		villagerFood(event, 2, ModItems.RICE);
	}

	@SafeVarargs
	private static void fuel(ModifyDefaultComponentsEvent event, ResourceKey<ContextIntProvider> burnTime, Supplier<? extends Item>... items) {
		CookingFuel fuel = new CookingFuel(burnTime, ContextFloatProviders.COOKING_DEFAULT_SPEED_MULTIPLIER);
		for (Supplier<? extends Item> item : items) {
			event.modify(item.get(), (components, context, key) -> components.set(DataComponents.COOKING_FUEL, fuel));
		}
	}

	@SafeVarargs
	private static void compostable(ModifyDefaultComponentsEvent event, ResourceKey<ContextIntProvider> layers, Supplier<? extends Item>... items) {
		Compostable compostable = new Compostable(layers);
		for (Supplier<? extends Item> item : items) {
			event.modify(item.get(), (components, context, key) -> components.set(DataComponents.COMPOSTABLE, compostable));
		}
	}

	@SafeVarargs
	private static void villagerFood(ModifyDefaultComponentsEvent event, int nutrition, Supplier<? extends Item>... items) {
		VillagerFood food = new VillagerFood(nutrition);
		for (Supplier<? extends Item> item : items) {
			event.modify(item.get(), (components, context, key) -> components.set(DataComponents.VILLAGER_FOOD, food));
		}
	}
}
