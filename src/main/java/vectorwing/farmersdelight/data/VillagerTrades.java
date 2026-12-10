package vectorwing.farmersdelight.data;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.VillagerTradeTags;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.TradeCost;
import net.minecraft.world.item.trading.VillagerTrade;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.conditions.ICondition;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.crafting.condition.FarmersBuyCropsCondition;
import vectorwing.farmersdelight.common.crafting.condition.WanderingTraderSellsItemsCondition;
import vectorwing.farmersdelight.common.registry.ModItems;

import java.util.concurrent.CompletableFuture;

public class VillagerTrades
{
	public static final ResourceKey<VillagerTrade> FARMER_ONION = key("farmer/1/onion_emerald");
	public static final ResourceKey<VillagerTrade> FARMER_TOMATO = key("farmer/1/tomato_emerald");
	public static final ResourceKey<VillagerTrade> FARMER_CABBAGE = key("farmer/2/cabbage_emerald");
	public static final ResourceKey<VillagerTrade> FARMER_RICE = key("farmer/2/rice_emerald");
	public static final ResourceKey<VillagerTrade> WANDERER_CABBAGE_SEEDS = key("wandering_trader/emerald_cabbage_seeds");
	public static final ResourceKey<VillagerTrade> WANDERER_TOMATO_SEEDS = key("wandering_trader/emerald_tomato_seeds");
	public static final ResourceKey<VillagerTrade> WANDERER_RICE = key("wandering_trader/emerald_rice");
	public static final ResourceKey<VillagerTrade> WANDERER_ONION = key("wandering_trader/emerald_onion");

	public static void bootstrap(BootstrapContext<VillagerTrade> context) {
		ICondition farmers = new FarmersBuyCropsCondition();
		context.register(FARMER_ONION, emeraldForItems(ModItems.ONION.get(), 26, 16, 2), farmers);
		context.register(FARMER_TOMATO, emeraldForItems(ModItems.TOMATO.get(), 26, 16, 2), farmers);
		context.register(FARMER_CABBAGE, emeraldForItems(ModItems.CABBAGE.get(), 16, 16, 5), farmers);
		context.register(FARMER_RICE, emeraldForItems(ModItems.RICE.get(), 20, 16, 5), farmers);

		ICondition wanderers = new WanderingTraderSellsItemsCondition();
		context.register(WANDERER_CABBAGE_SEEDS, itemForEmerald(ModItems.CABBAGE_SEEDS.get(), 1, 12), wanderers);
		context.register(WANDERER_TOMATO_SEEDS, itemForEmerald(ModItems.TOMATO_SEEDS.get(), 1, 12), wanderers);
		context.register(WANDERER_RICE, itemForEmerald(ModItems.RICE.get(), 1, 12), wanderers);
		context.register(WANDERER_ONION, itemForEmerald(ModItems.ONION.get(), 1, 12), wanderers);
	}

	private static VillagerTrade emeraldForItems(ItemLike item, int count, int maxTrades, int xp) {
		return VillagerTrade.builder(new TradeCost(item.asItem(), count), new ItemStackTemplate(Items.EMERALD), maxTrades, xp, 0.05F).build();
	}

	private static VillagerTrade itemForEmerald(ItemLike item, int maxTrades, int xp) {
		return VillagerTrade.builder(new TradeCost(Items.EMERALD, 1), new ItemStackTemplate(item.asItem()), maxTrades, xp, 0.05F).build();
	}

	private static ResourceKey<VillagerTrade> key(String path) {
		return ResourceKey.create(Registries.VILLAGER_TRADE, FarmersDelight.id(path));
	}

	/**
	 * All entries are optional, since each trade can be disabled through the mod's configuration.
	 */
	public static class Tags extends TagsProvider<VillagerTrade>
	{
		public Tags(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
			super(output, Registries.VILLAGER_TRADE, lookupProvider, FarmersDelight.MODID);
		}

		@Override
		protected void addTags(HolderLookup.Provider registries) {
			this.tag(VillagerTradeTags.FARMER_LEVEL_1).addOptional(FARMER_ONION).addOptional(FARMER_TOMATO);
			this.tag(VillagerTradeTags.FARMER_LEVEL_2).addOptional(FARMER_CABBAGE).addOptional(FARMER_RICE);
			this.tag(VillagerTradeTags.WANDERING_TRADER_COMMON)
				.addOptional(WANDERER_CABBAGE_SEEDS)
				.addOptional(WANDERER_TOMATO_SEEDS)
				.addOptional(WANDERER_RICE)
				.addOptional(WANDERER_ONION);
		}
	}
}
