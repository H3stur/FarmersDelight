package vectorwing.farmersdelight.data;

import net.minecraft.world.level.block.Block;
import java.util.stream.Stream;
import java.util.Arrays;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagEntry;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import org.jetbrains.annotations.NotNull;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.registry.ModBlocks;
import vectorwing.farmersdelight.common.tag.CommonTags;
import vectorwing.farmersdelight.common.tag.CompatibilityTags;
import vectorwing.farmersdelight.common.tag.ModTags;

import java.util.concurrent.CompletableFuture;

public class BlockTags extends BlockTagsProvider
{
	public BlockTags(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
		super(output, lookupProvider, FarmersDelight.MODID);
	}

	@Override
	protected void addTags(HolderLookup.@NotNull Provider provider) {
		this.registerModTags();
		this.registerMinecraftTags();
		this.registerNeoForgeTags();
		this.registerCommonTags();
		this.registerCompatibilityTags();

		this.registerBlockMineables();
	}

	protected void registerBlockMineables() {
		tag(net.minecraft.tags.BlockTags.MINEABLE_WITH_AXE).addAll(keys(
			ModBlocks.WOODEN_BASKET.get(),
			ModBlocks.BAMBOO_BASKET.get(),
			ModBlocks.ROPE_FENCE.get(),
			ModBlocks.ROPE_FENCE_GATE.get(),
			ModBlocks.CUTTING_BOARD.get(),
			ModBlocks.CARROT_CRATE.get(),
			ModBlocks.POTATO_CRATE.get(),
			ModBlocks.BEETROOT_CRATE.get(),
			ModBlocks.CABBAGE_CRATE.get(),
			ModBlocks.TOMATO_CRATE.get(),
			ModBlocks.ONION_CRATE.get(),
			ModBlocks.OAK_CABINET.get(),
			ModBlocks.BIRCH_CABINET.get(),
			ModBlocks.SPRUCE_CABINET.get(),
			ModBlocks.JUNGLE_CABINET.get(),
			ModBlocks.ACACIA_CABINET.get(),
			ModBlocks.DARK_OAK_CABINET.get(),
			ModBlocks.MANGROVE_CABINET.get(),
			ModBlocks.CHERRY_CABINET.get(),
			ModBlocks.BAMBOO_CABINET.get(),
			ModBlocks.CRIMSON_CABINET.get(),
			ModBlocks.WARPED_CABINET.get(),
			ModBlocks.SANDY_SHRUB.get(),
			ModBlocks.ROAST_CHICKEN_BLOCK.get(),
			ModBlocks.STUFFED_PUMPKIN_BLOCK.get(),
			ModBlocks.SHEPHERDS_PIE_BLOCK.get(),
			ModBlocks.HONEY_GLAZED_HAM_BLOCK.get(),
			ModBlocks.GLEAMING_SALAD_BLOCK.get(),
			ModBlocks.RICE_ROLL_MEDLEY_BLOCK.get()
		));
		tag(net.minecraft.tags.BlockTags.MINEABLE_WITH_HOE).addAll(keys(
			ModBlocks.RICE_BALE.get(),
			ModBlocks.STRAW_BALE.get()
		));
		tag(net.minecraft.tags.BlockTags.MINEABLE_WITH_PICKAXE).addAll(keys(
			ModBlocks.STOVE.get(),
			ModBlocks.COOKING_POT.get(),
			ModBlocks.SKILLET.get()
		));
		tag(net.minecraft.tags.BlockTags.MINEABLE_WITH_SHOVEL).addAll(keys(
			ModBlocks.ORGANIC_COMPOST.get(),
			ModBlocks.RICH_SOIL.get(),
			ModBlocks.RICH_SOIL_FARMLAND.get()
		));
		tag(ModTags.Blocks.MINEABLE_WITH_KNIFE).addAll(keys(
				Blocks.CACTUS,
				Blocks.MELON,
				Blocks.PUMPKIN,
				Blocks.CARVED_PUMPKIN,
				Blocks.JACK_O_LANTERN,
				Blocks.COBWEB,
				Blocks.CAKE,
				ModBlocks.RICE_BAG.get(),
				ModBlocks.APPLE_PIE.get(),
				ModBlocks.SWEET_BERRY_CHEESECAKE.get(),
				ModBlocks.CHOCOLATE_PIE.get(),
				ModBlocks.PUMPKIN_PIE.get()))
			.addTag(net.minecraft.tags.BlockTags.WOOL_CARPETS)
			.addTag(net.minecraft.tags.BlockTags.WOOL)
			.addTag(net.minecraft.tags.BlockTags.CANDLE_CAKES)
			.addTag(ModTags.Blocks.STRAW_BLOCKS)
			.addTag(CommonTags.Blocks.MINEABLE_WITH_KNIFE);
		tag(CommonTags.Blocks.MINEABLE_WITH_KNIFE);

	}

	protected void registerMinecraftTags() {
		tag(net.minecraft.tags.BlockTags.CLIMBABLE).addAll(keys(
			ModBlocks.ROPE.get(),
			ModBlocks.TOMATO_CROP_ON_ROPE.get()));
		tag(net.minecraft.tags.BlockTags.FENCES).addAll(keys(ModBlocks.ROPE_FENCE.get()));
		tag(net.minecraft.tags.BlockTags.FENCE_GATES).addAll(keys(ModBlocks.ROPE_FENCE_GATE.get()));
		tag(net.minecraft.tags.BlockTags.REPLACEABLE).addAll(keys(
			ModBlocks.SANDY_SHRUB.get()));
		tag(net.minecraft.tags.BlockTags.REPLACEABLE_BY_TREES).addAll(keys(
			ModBlocks.SANDY_SHRUB.get()));
		tag(net.minecraft.tags.BlockTags.SUPPORTS_BAMBOO).addAll(keys(
			ModBlocks.RICH_SOIL.get()));
		tag(net.minecraft.tags.BlockTags.OVERRIDES_MUSHROOM_LIGHT_REQUIREMENT).addAll(keys(
			ModBlocks.ORGANIC_COMPOST.get(),
			ModBlocks.RICH_SOIL.get()));
		tag(net.minecraft.tags.BlockTags.CROPS).addAll(keys(
			ModBlocks.CABBAGE_CROP.get(),
			ModBlocks.ONION_CROP.get(),
			ModBlocks.RICE_CROP_PANICLES.get(),
			ModBlocks.BUDDING_TOMATO_CROP.get(),
			ModBlocks.TOMATO_CROP.get(),
			ModBlocks.TOMATO_CROP_ON_ROPE.get()));
		tag(net.minecraft.tags.BlockTags.STANDING_SIGNS).addAll(keys(
			ModBlocks.CANVAS_SIGN.get(),
			ModBlocks.WHITE_CANVAS_SIGN.get(),
			ModBlocks.ORANGE_CANVAS_SIGN.get(),
			ModBlocks.MAGENTA_CANVAS_SIGN.get(),
			ModBlocks.LIGHT_BLUE_CANVAS_SIGN.get(),
			ModBlocks.YELLOW_CANVAS_SIGN.get(),
			ModBlocks.LIME_CANVAS_SIGN.get(),
			ModBlocks.PINK_CANVAS_SIGN.get(),
			ModBlocks.GRAY_CANVAS_SIGN.get(),
			ModBlocks.LIGHT_GRAY_CANVAS_SIGN.get(),
			ModBlocks.CYAN_CANVAS_SIGN.get(),
			ModBlocks.PURPLE_CANVAS_SIGN.get(),
			ModBlocks.BLUE_CANVAS_SIGN.get(),
			ModBlocks.BROWN_CANVAS_SIGN.get(),
			ModBlocks.GREEN_CANVAS_SIGN.get(),
			ModBlocks.RED_CANVAS_SIGN.get(),
			ModBlocks.BLACK_CANVAS_SIGN.get()));
		tag(net.minecraft.tags.BlockTags.WALL_SIGNS).addAll(keys(
			ModBlocks.CANVAS_WALL_SIGN.get(),
			ModBlocks.WHITE_CANVAS_WALL_SIGN.get(),
			ModBlocks.ORANGE_CANVAS_WALL_SIGN.get(),
			ModBlocks.MAGENTA_CANVAS_WALL_SIGN.get(),
			ModBlocks.LIGHT_BLUE_CANVAS_WALL_SIGN.get(),
			ModBlocks.YELLOW_CANVAS_WALL_SIGN.get(),
			ModBlocks.LIME_CANVAS_WALL_SIGN.get(),
			ModBlocks.PINK_CANVAS_WALL_SIGN.get(),
			ModBlocks.GRAY_CANVAS_WALL_SIGN.get(),
			ModBlocks.LIGHT_GRAY_CANVAS_WALL_SIGN.get(),
			ModBlocks.CYAN_CANVAS_WALL_SIGN.get(),
			ModBlocks.PURPLE_CANVAS_WALL_SIGN.get(),
			ModBlocks.BLUE_CANVAS_WALL_SIGN.get(),
			ModBlocks.BROWN_CANVAS_WALL_SIGN.get(),
			ModBlocks.GREEN_CANVAS_WALL_SIGN.get(),
			ModBlocks.RED_CANVAS_WALL_SIGN.get(),
			ModBlocks.BLACK_CANVAS_WALL_SIGN.get()));
		tag(net.minecraft.tags.BlockTags.CEILING_HANGING_SIGNS).addAll(keys(
			ModBlocks.HANGING_CANVAS_SIGN.get(),
			ModBlocks.WHITE_HANGING_CANVAS_SIGN.get(),
			ModBlocks.ORANGE_HANGING_CANVAS_SIGN.get(),
			ModBlocks.MAGENTA_HANGING_CANVAS_SIGN.get(),
			ModBlocks.LIGHT_BLUE_HANGING_CANVAS_SIGN.get(),
			ModBlocks.YELLOW_HANGING_CANVAS_SIGN.get(),
			ModBlocks.LIME_HANGING_CANVAS_SIGN.get(),
			ModBlocks.PINK_HANGING_CANVAS_SIGN.get(),
			ModBlocks.GRAY_HANGING_CANVAS_SIGN.get(),
			ModBlocks.LIGHT_GRAY_HANGING_CANVAS_SIGN.get(),
			ModBlocks.CYAN_HANGING_CANVAS_SIGN.get(),
			ModBlocks.PURPLE_HANGING_CANVAS_SIGN.get(),
			ModBlocks.BLUE_HANGING_CANVAS_SIGN.get(),
			ModBlocks.BROWN_HANGING_CANVAS_SIGN.get(),
			ModBlocks.GREEN_HANGING_CANVAS_SIGN.get(),
			ModBlocks.RED_HANGING_CANVAS_SIGN.get(),
			ModBlocks.BLACK_HANGING_CANVAS_SIGN.get()));
		tag(net.minecraft.tags.BlockTags.WALL_HANGING_SIGNS).addAll(keys(
			ModBlocks.HANGING_CANVAS_WALL_SIGN.get(),
			ModBlocks.WHITE_HANGING_CANVAS_WALL_SIGN.get(),
			ModBlocks.ORANGE_HANGING_CANVAS_WALL_SIGN.get(),
			ModBlocks.MAGENTA_HANGING_CANVAS_WALL_SIGN.get(),
			ModBlocks.LIGHT_BLUE_HANGING_CANVAS_WALL_SIGN.get(),
			ModBlocks.YELLOW_HANGING_CANVAS_WALL_SIGN.get(),
			ModBlocks.LIME_HANGING_CANVAS_WALL_SIGN.get(),
			ModBlocks.PINK_HANGING_CANVAS_WALL_SIGN.get(),
			ModBlocks.GRAY_HANGING_CANVAS_WALL_SIGN.get(),
			ModBlocks.LIGHT_GRAY_HANGING_CANVAS_WALL_SIGN.get(),
			ModBlocks.CYAN_HANGING_CANVAS_WALL_SIGN.get(),
			ModBlocks.PURPLE_HANGING_CANVAS_WALL_SIGN.get(),
			ModBlocks.BLUE_HANGING_CANVAS_WALL_SIGN.get(),
			ModBlocks.BROWN_HANGING_CANVAS_WALL_SIGN.get(),
			ModBlocks.GREEN_HANGING_CANVAS_WALL_SIGN.get(),
			ModBlocks.RED_HANGING_CANVAS_WALL_SIGN.get(),
			ModBlocks.BLACK_HANGING_CANVAS_WALL_SIGN.get()));
		tag(net.minecraft.tags.BlockTags.SMALL_FLOWERS).addAll(keys(
			ModBlocks.WILD_CARROTS.get(),
			ModBlocks.WILD_POTATOES.get(),
			ModBlocks.WILD_BEETROOTS.get(),
			ModBlocks.WILD_CABBAGES.get(),
			ModBlocks.WILD_TOMATOES.get(),
			ModBlocks.WILD_ONIONS.get()
		));
		tag(net.minecraft.tags.BlockTags.FLOWERS).addAll(keys(ModBlocks.WILD_RICE.get()));
		// Plant compatibility for Rich Soil and Rich Soil Farmland
		tag(net.minecraft.tags.BlockTags.SUPPORTS_CROPS).addAll(keys(
			ModBlocks.RICH_SOIL_FARMLAND.get()));
		tag(net.minecraft.tags.BlockTags.GROWS_CROPS).addAll(keys(
			ModBlocks.RICH_SOIL_FARMLAND.get()));
		tag(net.minecraft.tags.BlockTags.SUPPORTS_VEGETATION).addAll(keys(
			ModBlocks.RICH_SOIL.get(),
			ModBlocks.RICH_SOIL_FARMLAND.get()));
		tag(net.minecraft.tags.BlockTags.SUPPORTS_SUGAR_CANE).addAll(keys(
			ModBlocks.RICH_SOIL.get()));
		tag(net.minecraft.tags.BlockTags.SUPPORT_OVERRIDE_CACTUS_FLOWER).addAll(keys(
			ModBlocks.RICH_SOIL_FARMLAND.get()));
		tag(net.minecraft.tags.BlockTags.SUPPORTS_AZALEA).addAll(keys(
			ModBlocks.RICH_SOIL.get(),
			ModBlocks.RICH_SOIL_FARMLAND.get()));
		tag(net.minecraft.tags.BlockTags.SUPPORTS_BIG_DRIPLEAF).addAll(keys(
			ModBlocks.RICH_SOIL.get(),
			ModBlocks.RICH_SOIL_FARMLAND.get()));
		tag(net.minecraft.tags.BlockTags.SUPPORTS_SMALL_DRIPLEAF).addAll(keys(
			ModBlocks.RICH_SOIL.get()));
		tag(net.minecraft.tags.BlockTags.WASHED_AWAY_BY_FLUIDS).addAll(keys(
			ModBlocks.CABBAGE_CROP.get(),
			ModBlocks.ONION_CROP.get(),
			ModBlocks.TOMATO_CROP.get(),
			ModBlocks.TOMATO_CROP_ON_ROPE.get(),
			ModBlocks.BUDDING_TOMATO_CROP.get(),
			ModBlocks.RICE_CROP_PANICLES.get(),
			ModBlocks.WILD_CABBAGES.get(),
			ModBlocks.WILD_ONIONS.get(),
			ModBlocks.WILD_TOMATOES.get(),
			ModBlocks.WILD_CARROTS.get(),
			ModBlocks.WILD_POTATOES.get(),
			ModBlocks.WILD_BEETROOTS.get(),
			ModBlocks.BROWN_MUSHROOM_COLONY.get(),
			ModBlocks.RED_MUSHROOM_COLONY.get(),
			ModBlocks.SANDY_SHRUB.get()));
		tag(net.minecraft.tags.BlockTags.CANNOT_REPLACE_BELOW_TREE_TRUNK).addAll(keys(
			ModBlocks.RICH_SOIL.get(),
			ModBlocks.RICH_SOIL_FARMLAND.get()));
		tag(net.minecraft.tags.BlockTags.DIRT).addAll(keys(
			ModBlocks.RICH_SOIL.get()));
		tag(net.minecraft.tags.BlockTags.MAINTAINS_FARMLAND).addAll(keys(
			ModBlocks.CABBAGE_CROP.get(),
			ModBlocks.BUDDING_TOMATO_CROP.get(),
			ModBlocks.TOMATO_CROP.get(),
			ModBlocks.ONION_CROP.get(),
			ModBlocks.RICE_CROP.get()
		));
		tag(net.minecraft.tags.BlockTags.COMBINATION_STEP_SOUND_BLOCKS).addAll(keys(
			ModBlocks.CANVAS_RUG.get(),
			ModBlocks.FULL_TATAMI_MAT.get(),
			ModBlocks.HALF_TATAMI_MAT.get(),
			ModBlocks.CUTTING_BOARD.get()
		));
	}

	protected void registerNeoForgeTags() {
		tag(Tags.Blocks.ROPES).addAll(keys(ModBlocks.ROPE.get()));
		tag(Tags.Blocks.VILLAGER_FARMLANDS).addAll(keys(ModBlocks.RICH_SOIL_FARMLAND.get()));
		tag(Tags.Blocks.FENCES).addAll(keys(ModBlocks.ROPE_FENCE.get()));
		tag(Tags.Blocks.FENCE_GATES).addAll(keys(ModBlocks.ROPE_FENCE_GATE.get()));
		tag(Tags.Blocks.STORAGE_BLOCKS).addTags(
			CommonTags.Blocks.STORAGE_BLOCKS_CARROT,
			CommonTags.Blocks.STORAGE_BLOCKS_POTATO,
			CommonTags.Blocks.STORAGE_BLOCKS_BEETROOT,
			CommonTags.Blocks.STORAGE_BLOCKS_CABBAGE,
			CommonTags.Blocks.STORAGE_BLOCKS_TOMATO,
			CommonTags.Blocks.STORAGE_BLOCKS_ONION,
			CommonTags.Blocks.STORAGE_BLOCKS_RICE,
			CommonTags.Blocks.STORAGE_BLOCKS_RICE_PANICLE,
			CommonTags.Blocks.STORAGE_BLOCKS_STRAW
		);
	}

	protected void registerCommonTags() {
		tag(CommonTags.Blocks.MINEABLE_WITH_KNIFE);
		tag(CommonTags.Blocks.STORAGE_BLOCKS_CARROT).addAll(keys(ModBlocks.CARROT_CRATE.get()));
		tag(CommonTags.Blocks.STORAGE_BLOCKS_POTATO).addAll(keys(ModBlocks.POTATO_CRATE.get()));
		tag(CommonTags.Blocks.STORAGE_BLOCKS_BEETROOT).addAll(keys(ModBlocks.BEETROOT_CRATE.get()));
		tag(CommonTags.Blocks.STORAGE_BLOCKS_CABBAGE).addAll(keys(ModBlocks.CABBAGE_CRATE.get()));
		tag(CommonTags.Blocks.STORAGE_BLOCKS_TOMATO).addAll(keys(ModBlocks.TOMATO_CRATE.get()));
		tag(CommonTags.Blocks.STORAGE_BLOCKS_ONION).addAll(keys(ModBlocks.ONION_CRATE.get()));
		tag(CommonTags.Blocks.STORAGE_BLOCKS_RICE).addAll(keys(ModBlocks.RICE_BAG.get()));
		tag(CommonTags.Blocks.STORAGE_BLOCKS_RICE_PANICLE).addAll(keys(ModBlocks.RICE_BALE.get()));
		tag(CommonTags.Blocks.STORAGE_BLOCKS_STRAW).addAll(keys(ModBlocks.STRAW_BALE.get()));
	}

	protected void registerModTags() {
		tag(ModTags.Blocks.FEASTS).addAll(keys(
			ModBlocks.ROAST_CHICKEN_BLOCK.get(),
			ModBlocks.STUFFED_PUMPKIN_BLOCK.get(),
			ModBlocks.SHEPHERDS_PIE_BLOCK.get(),
			ModBlocks.HONEY_GLAZED_HAM_BLOCK.get(),
			ModBlocks.GLEAMING_SALAD_BLOCK.get(),
			ModBlocks.RICE_ROLL_MEDLEY_BLOCK.get()
		));
		tag(ModTags.Blocks.PIES).addAll(keys(
			ModBlocks.APPLE_PIE.get(),
			ModBlocks.SWEET_BERRY_CHEESECAKE.get(),
			ModBlocks.CHOCOLATE_PIE.get(),
			ModBlocks.PUMPKIN_PIE.get()
		));
		tag(ModTags.Blocks.TERRAIN)
			.addTag(net.minecraft.tags.BlockTags.SUBSTRATE_OVERWORLD)
			.addTag(net.minecraft.tags.BlockTags.SAND);
		tag(ModTags.Blocks.STRAW_BLOCKS).addAll(keys(
			ModBlocks.ROPE.get(),
			ModBlocks.SAFETY_NET.get(),
			ModBlocks.CANVAS_RUG.get(),
			ModBlocks.TATAMI.get(),
			ModBlocks.FULL_TATAMI_MAT.get(),
			ModBlocks.HALF_TATAMI_MAT.get()
		));
		tag(ModTags.Blocks.WILD_CROPS).addAll(keys(
			ModBlocks.WILD_CARROTS.get(),
			ModBlocks.WILD_POTATOES.get(),
			ModBlocks.WILD_BEETROOTS.get(),
			ModBlocks.WILD_CABBAGES.get(),
			ModBlocks.WILD_TOMATOES.get(),
			ModBlocks.WILD_ONIONS.get(),
			ModBlocks.WILD_RICE.get()));
		tag(ModTags.Blocks.HAS_CROP_STATS).addAll(keys(
				Blocks.ATTACHED_MELON_STEM,
				Blocks.ATTACHED_PUMPKIN_STEM,
				Blocks.TORCHFLOWER,
				Blocks.PITCHER_PLANT,
				ModBlocks.RICE_CROP.get()))
			.addTag(net.minecraft.tags.BlockTags.CROPS)
			.addTag(ModTags.Blocks.HAS_RANDOM_CROP_STATS);
		tag(ModTags.Blocks.HAS_RANDOM_CROP_STATS).addAll(keys(
				Blocks.MELON,
				Blocks.PUMPKIN,
				Blocks.NETHER_WART,
				Blocks.COCOA,
				Blocks.SWEET_BERRY_BUSH,
				Blocks.CAVE_VINES,
				Blocks.CAVE_VINES_PLANT))
			.addTag(ModTags.Blocks.WILD_CROPS);
		tag(ModTags.Blocks.CABINETS_WOODEN)
			.addAll(keys(ModBlocks.OAK_CABINET.get()))
			.addAll(keys(ModBlocks.SPRUCE_CABINET.get()))
			.addAll(keys(ModBlocks.BIRCH_CABINET.get()))
			.addAll(keys(ModBlocks.JUNGLE_CABINET.get()))
			.addAll(keys(ModBlocks.ACACIA_CABINET.get()))
			.addAll(keys(ModBlocks.DARK_OAK_CABINET.get()))
			.addAll(keys(ModBlocks.MANGROVE_CABINET.get()))
			.addAll(keys(ModBlocks.CHERRY_CABINET.get()))
			.addAll(keys(ModBlocks.BAMBOO_CABINET.get()))
			.addAll(keys(ModBlocks.CRIMSON_CABINET.get()))
			.addAll(keys(ModBlocks.WARPED_CABINET.get()));
		tag(ModTags.Blocks.CABINETS).addTag(ModTags.Blocks.CABINETS_WOODEN);
		tag(ModTags.Blocks.MUSHROOM_COLONIES)
			.addAll(keys(ModBlocks.BROWN_MUSHROOM_COLONY.get()))
			.addAll(keys(ModBlocks.RED_MUSHROOM_COLONY.get()));
		tag(ModTags.Blocks.ROPES).addAll(keys(ModBlocks.ROPE.get()))
			.add(TagEntry.optionalElement(Identifier.parse("quark:rope")))
			.add(TagEntry.optionalElement(Identifier.parse("supplementaries:rope")));
		tag(ModTags.Blocks.TRAY_HEAT_SOURCES).addAll(keys(
				Blocks.LAVA))
			.addTag(net.minecraft.tags.BlockTags.CAMPFIRES)
			.addTag(net.minecraft.tags.BlockTags.FIRE);
		tag(ModTags.Blocks.HEAT_SOURCES).addAll(keys(
				Blocks.MAGMA_BLOCK,
				Blocks.LAVA_CAULDRON,
				ModBlocks.STOVE.get()))
			.addTag(ModTags.Blocks.TRAY_HEAT_SOURCES);
		tag(ModTags.Blocks.HEAT_CONDUCTORS).addAll(keys(
				Blocks.HOPPER))
			.add(TagEntry.optionalElement(Identifier.parse("create:chute")));
		tag(ModTags.Blocks.COMPOST_ACTIVATORS).addAll(keys(
				Blocks.BROWN_MUSHROOM,
				Blocks.RED_MUSHROOM,
				Blocks.PODZOL,
				Blocks.MYCELIUM,
				ModBlocks.ORGANIC_COMPOST.get(),
				ModBlocks.RICH_SOIL.get(),
				ModBlocks.RICH_SOIL_FARMLAND.get()))
			.addTag(ModTags.Blocks.MUSHROOM_COLONIES);
		tag(ModTags.Blocks.UNAFFECTED_BY_RICH_SOIL).addAll(keys(
				Blocks.GRASS_BLOCK,
				Blocks.SHORT_GRASS,
				Blocks.MOSS_BLOCK,
				Blocks.CRIMSON_NYLIUM,
				Blocks.WARPED_NYLIUM,
				Blocks.FERN,
				Blocks.TWISTING_VINES,
				Blocks.TWISTING_VINES_PLANT,
				Blocks.BIG_DRIPLEAF,
				Blocks.BIG_DRIPLEAF_STEM,
				Blocks.PINK_PETALS,
				ModBlocks.SANDY_SHRUB.get()))
			.addTag(ModTags.Blocks.MUSHROOM_COLONIES)
			.addTag(ModTags.Blocks.WILD_CROPS)
			.addTag(Tags.Blocks.FLOWERS_TALL);
		tag(ModTags.Blocks.MUSHROOM_COLONY_GROWABLE_ON).addAll(keys(ModBlocks.RICH_SOIL.get()));
		tag(ModTags.Blocks.DROPS_CAKE_SLICE).addAll(keys(
			Blocks.CANDLE_CAKE));
		Blocks.DYED_CANDLE_CAKE.forEach((block) -> tag(ModTags.Blocks.DROPS_CAKE_SLICE).add(key(block)));
		tag(ModTags.Blocks.CAMPFIRE_SIGNAL_SMOKE).addAll(keys(ModBlocks.STRAW_BALE.get())).addAll(keys(ModBlocks.RICE_BALE.get()));
		tag(ModTags.Blocks.PLANTED_FROM_BELOW).addAll(keys(Blocks.CAVE_VINES, Blocks.CAVE_VINES_PLANT));
	}

	private void registerCompatibilityTags() {
		tag(CompatibilityTags.CREATE_FAN_TRANSPARENT).addAll(keys(ModBlocks.SAFETY_NET.get()));
		tag(CompatibilityTags.CREATE_PASSIVE_BOILER_HEATERS).addAll(keys(ModBlocks.STOVE.get()));
		tag(CompatibilityTags.CREATE_BRITTLE).addAll(keys(
				ModBlocks.CUTTING_BOARD.get(),
				ModBlocks.FULL_TATAMI_MAT.get(),
				ModBlocks.HALF_TATAMI_MAT.get()))
			.addTag(ModTags.Blocks.FEASTS)
			.addTag(ModTags.Blocks.PIES);

		tag(CompatibilityTags.SABLE_SUPER_LIGHT)
			.addAll(keys(ModBlocks.CUTTING_BOARD.get()))
			.addAll(keys(ModBlocks.CANVAS_RUG.get()))
			.addAll(keys(ModBlocks.FULL_TATAMI_MAT.get()))
			.addAll(keys(ModBlocks.HALF_TATAMI_MAT.get()))
			.addAll(keys(ModBlocks.SAFETY_NET.get()));
		tag(CompatibilityTags.SABLE_LIGHT)
			.addTag(ModTags.Blocks.CABINETS)
			.addAll(keys(ModBlocks.WOODEN_BASKET.get()))
			.addAll(keys(ModBlocks.BAMBOO_BASKET.get()));

		tag(CompatibilityTags.SERENE_SEASONS_AUTUMN_CROPS_BLOCK).addAll(keys(
			ModBlocks.CABBAGE_CROP.get(),
			ModBlocks.ONION_CROP.get(),
			ModBlocks.RICE_CROP.get(),
			ModBlocks.RICE_CROP_PANICLES.get()));
		tag(CompatibilityTags.SERENE_SEASONS_SPRING_CROPS_BLOCK).addAll(keys(
			ModBlocks.ONION_CROP.get()));
		tag(CompatibilityTags.SERENE_SEASONS_SUMMER_CROPS_BLOCK).addAll(keys(
			ModBlocks.BUDDING_TOMATO_CROP.get(),
			ModBlocks.TOMATO_CROP.get(),
			ModBlocks.TOMATO_CROP_ON_ROPE.get(),
			ModBlocks.RICE_CROP.get(),
			ModBlocks.RICE_CROP_PANICLES.get()));
		tag(CompatibilityTags.SERENE_SEASONS_WINTER_CROPS_BLOCK).addAll(keys(
			ModBlocks.CABBAGE_CROP.get()));
		tag(CompatibilityTags.SERENE_SEASONS_UNBREAKABLE_FERTILE_CROPS).addAll(keys(
			ModBlocks.ONION_CROP.get()));
	}

	private static Stream<ResourceKey<Block>> keys(Block... elements) {
		return Arrays.stream(elements).map(BlockTags::key);
	}

	private static ResourceKey<Block> key(Block element) {
		return BuiltInRegistries.BLOCK.getResourceKey(element).orElseThrow();
	}
}
