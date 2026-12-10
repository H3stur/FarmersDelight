package vectorwing.farmersdelight.data;

import vectorwing.farmersdelight.data.loot.FDChestLoot;
import vectorwing.farmersdelight.data.loot.FDBlockLoot;
import vectorwing.farmersdelight.data.advancement.FDAdvancementGenerator;
import vectorwing.farmersdelight.common.registry.ModFuelTimes;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.data.loot.LootTableProvider;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.packs.PackType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.registry.ModBiomeModifiers;
import vectorwing.farmersdelight.common.registry.ModDamageTypes;
import vectorwing.farmersdelight.common.world.WildCropGeneration;
import vectorwing.farmersdelight.data.tools.StructureUpdater;

@EventBusSubscriber(modid = FarmersDelight.MODID)
public class DataGenerators
{
	@SubscribeEvent
	public static void gatherRegistryEntries(GatherDataRegistryEntriesEvent event) {
		event.add(Registries.FEATURE, WildCropGeneration::bootstrapConfiguredFeatures)
			.add(Registries.PLACED_FEATURE, WildCropGeneration::bootstrapPlacedFeatures)
			.add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ModBiomeModifiers::bootstrapBiomeModifiers)
			.add(Registries.DAMAGE_TYPE, ModDamageTypes::bootstrapDamageTypes)
			.add(Registries.ENCHANTMENT, ModEnchantments::bootstrap)
			.add(Registries.CONTEXT_INT_PROVIDER, ModFuelTimes::bootstrap)
			.add(Registries.VILLAGER_TRADE, VillagerTrades::bootstrap)
			.lootTable(
				new LootTableProvider.SubProviderEntry(FDBlockLoot::new, LootContextParamSets.BLOCK),
				new LootTableProvider.SubProviderEntry(FDChestLoot::new, LootContextParamSets.CHEST))
			.advancement(FDAdvancementGenerator::new)
			.recipe(Recipes::new);
	}

	@SubscribeEvent
	public static void gatherData(GatherDataEvent.Client event) {
		event.createBlockAndItemTags(BlockTags::new, ItemTags::new);
		event.createProvider(EntityTags::new);
		event.createProvider(DamageTypeTags::new);
		event.createProvider(VillagerTrades.Tags::new);
		event.createProvider(EnchantmentTags::new);
		event.createProvider(LootModifiers::new);
		event.createProvider(DataMaps::new);
		event.addProvider(new StructureUpdater("structures/village/houses", FarmersDelight.MODID, event.getGenerator().getPackOutput(), event.getResourceManager(PackType.SERVER_DATA)));

		event.createProvider(ItemModels::new);
		event.createProvider(SoundDefinitions::new);
	}
}
