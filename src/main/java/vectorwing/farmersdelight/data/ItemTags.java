package vectorwing.farmersdelight.data;

import net.minecraft.tags.BlockItemTags;
import net.minecraft.world.item.Item;
import java.util.stream.Stream;
import java.util.Arrays;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagEntry;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import org.jetbrains.annotations.NotNull;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.tag.CommonTags;
import vectorwing.farmersdelight.common.tag.CompatibilityTags;
import vectorwing.farmersdelight.common.tag.ModTags;

import java.util.concurrent.CompletableFuture;

public class ItemTags extends ItemTagsProvider
{
	public ItemTags(PackOutput output, CompletableFuture<HolderLookup.Provider> provider, CompletableFuture<TagsProvider.TagLookup<Block>> blockTagProvider) {
		super(output, provider, FarmersDelight.MODID);
	}

	@Override
	protected void addTags(HolderLookup.@NotNull Provider provider) {
		// TODO: Manual copy is fine, but try to figure out how to reimplement copy() for block/item mirror tags.

//		copy(ModTags.Blocks.WILD_CROPS, ModTags.Items.WILD_CROPS);
		tag(ModTags.Items.WILD_CROPS).addAll(keys(
			ModItems.WILD_CARROTS.get(),
			ModItems.WILD_POTATOES.get(),
			ModItems.WILD_BEETROOTS.get(),
			ModItems.WILD_CABBAGES.get(),
			ModItems.WILD_TOMATOES.get(),
			ModItems.WILD_ONIONS.get(),
			ModItems.WILD_RICE.get()));
//		copy(BlockTags.SMALL_FLOWERS, BlockItemTags.SMALL_FLOWERS.item());
		tag(BlockItemTags.SMALL_FLOWERS.item()).addAll(keys(
			ModItems.WILD_CARROTS.get(),
			ModItems.WILD_POTATOES.get(),
			ModItems.WILD_BEETROOTS.get(),
			ModItems.WILD_CABBAGES.get(),
			ModItems.WILD_TOMATOES.get(),
			ModItems.WILD_ONIONS.get()
		));

		this.registerMinecraftTags();
		this.registerModTags();
		this.registerNeoForgeTags();
		this.registerCommonTags();
		this.registerCompatibilityTags();
	}

	private void registerMinecraftTags() {
		tag(net.minecraft.tags.ItemTags.BREAKS_DECORATED_POTS).addTag(ModTags.Items.KNIVES);
		tag(BlockItemTags.FLOWERS.item()).addAll(keys(ModItems.WILD_RICE.get()));
		tag(net.minecraft.tags.ItemTags.PIGLIN_LOVED).addAll(keys(ModItems.GOLDEN_KNIFE.get()));
		tag(net.minecraft.tags.ItemTags.SIGNS).addTag(ModTags.Items.CANVAS_SIGNS);
		tag(net.minecraft.tags.ItemTags.HANGING_SIGNS).addTag(ModTags.Items.HANGING_CANVAS_SIGNS);
		tag(net.minecraft.tags.ItemTags.VILLAGER_PLANTABLE_SEEDS)
			.addAll(keys(ModItems.CABBAGE_SEEDS.get()))
			.addAll(keys(ModItems.TOMATO_SEEDS.get()))
			.addAll(keys(ModItems.ONION.get()));
		tag(net.minecraft.tags.ItemTags.VILLAGER_PICKS_UP)
			.addAll(keys(ModItems.CABBAGE.get()))
			.addAll(keys(ModItems.TOMATO.get()))
			.addAll(keys(ModItems.ONION.get()))
			.addAll(keys(ModItems.RICE.get()))
			.addAll(keys(ModItems.CABBAGE_SEEDS.get()))
			.addAll(keys(ModItems.RICE_PANICLE.get()));

		tag(net.minecraft.tags.ItemTags.DURABILITY_ENCHANTABLE).addTag(ModTags.Items.KNIVES).addAll(keys(ModItems.SKILLET.get()));
		tag(net.minecraft.tags.ItemTags.WEAPON_ENCHANTABLE).addTag(ModTags.Items.KNIVES).addAll(keys(ModItems.SKILLET.get()));
		tag(net.minecraft.tags.ItemTags.SHARP_WEAPON_ENCHANTABLE).addTag(ModTags.Items.KNIVES).addAll(keys(ModItems.SKILLET.get()));
		tag(net.minecraft.tags.ItemTags.FIRE_ASPECT_ENCHANTABLE).addTag(ModTags.Items.KNIVES).addAll(keys(ModItems.SKILLET.get()));
		tag(net.minecraft.tags.ItemTags.MELEE_WEAPON_ENCHANTABLE).addTag(ModTags.Items.KNIVES).addAll(keys(ModItems.SKILLET.get()));
		tag(net.minecraft.tags.ItemTags.MINING_ENCHANTABLE).addTag(ModTags.Items.KNIVES);
		tag(net.minecraft.tags.ItemTags.MINING_LOOT_ENCHANTABLE).addTag(ModTags.Items.KNIVES);

		tag(net.minecraft.tags.ItemTags.MEAT)
			.addAll(keys(ModItems.MINCED_BEEF.get()))
			.addAll(keys(ModItems.BEEF_PATTY.get()))
			.addAll(keys(ModItems.CHICKEN_CUTS.get()))
			.addAll(keys(ModItems.COOKED_CHICKEN_CUTS.get()))
			.addAll(keys(ModItems.BACON.get()))
			.addAll(keys(ModItems.COOKED_BACON.get()))
			.addAll(keys(ModItems.MUTTON_CHOPS.get()))
			.addAll(keys(ModItems.COOKED_MUTTON_CHOPS.get()))
			.addAll(keys(ModItems.HAM.get()))
			.addAll(keys(ModItems.SMOKED_HAM.get()))
			.addAll(keys(ModItems.DOG_FOOD.get()));
		tag(net.minecraft.tags.ItemTags.CAT_FOOD)
			.add(key(ModItems.SALMON_SLICE.get()))
			.add(key(ModItems.COD_SLICE.get()));
		tag(net.minecraft.tags.ItemTags.CHICKEN_FOOD)
			.addAll(keys(ModItems.CABBAGE_SEEDS.get()))
			.addAll(keys(ModItems.TOMATO_SEEDS.get()))
			.addAll(keys(ModItems.RICE.get()));
		tag(net.minecraft.tags.ItemTags.PIG_FOOD)
			.addAll(keys(ModItems.CABBAGE.get()))
			.addAll(keys(ModItems.TOMATO.get()));
		tag(net.minecraft.tags.ItemTags.RABBIT_FOOD)
			.addAll(keys(ModItems.CABBAGE.get()));
		tag(net.minecraft.tags.ItemTags.PARROT_FOOD)
			.addAll(keys(ModItems.CABBAGE_SEEDS.get()))
			.addAll(keys(ModItems.TOMATO_SEEDS.get()))
			.addAll(keys(ModItems.RICE.get()));
		tag(net.minecraft.tags.ItemTags.HORSE_TEMPT_ITEMS)
			.addAll(keys(ModItems.HORSE_FEED.get()));
	}

	private void registerModTags() {
		tag(ModTags.Items.SNACKS).addAll(keys(
			ModItems.BARBECUE_STICK.get(),
			ModItems.EGG_SANDWICH.get(),
			ModItems.CHICKEN_SANDWICH.get(),
			ModItems.HAMBURGER.get(),
			ModItems.BACON_SANDWICH.get(),
			ModItems.MUTTON_WRAP.get(),
			ModItems.DUMPLINGS.get(),
			ModItems.STUFFED_POTATO.get(),
			ModItems.CABBAGE_ROLLS.get(),
			ModItems.SALMON_ROLL.get(),
			ModItems.COD_ROLL.get(),
			ModItems.KELP_ROLL.get(),
			ModItems.KELP_ROLL_SLICE.get()
		));
		tag(ModTags.Items.MEALS).addAll(keys(
			Items.MUSHROOM_STEW,
			Items.BEETROOT_SOUP,
			Items.RABBIT_STEW,
			ModItems.MIXED_SALAD.get(),
			ModItems.COOKED_RICE.get(),
			ModItems.BONE_BROTH.get(),
			ModItems.BEEF_STEW.get(),
			ModItems.VEGETABLE_SOUP.get(),
			ModItems.FISH_STEW.get(),
			ModItems.CHICKEN_SOUP.get(),
			ModItems.FRIED_RICE.get(),
			ModItems.PUMPKIN_SOUP.get(),
			ModItems.BAKED_COD_STEW.get(),
			ModItems.NOODLE_SOUP.get(),
			ModItems.ONION_SOUP.get(),
			ModItems.BACON_AND_EGGS.get(),
			ModItems.RATATOUILLE.get(),
			ModItems.STEAK_AND_POTATOES.get(),
			ModItems.PASTA_WITH_MEATBALLS.get(),
			ModItems.PASTA_WITH_MUTTON_CHOP.get(),
			ModItems.MUSHROOM_RICE.get(),
			ModItems.ROASTED_MUTTON_CHOPS.get(),
			ModItems.VEGETABLE_NOODLES.get(),
			ModItems.SQUID_INK_PASTA.get(),
			ModItems.GRILLED_SALMON.get(),
			ModItems.ROAST_CHICKEN.get(),
			ModItems.STUFFED_PUMPKIN.get(),
			ModItems.HONEY_GLAZED_HAM.get(),
			ModItems.SHEPHERDS_PIE.get(),
			ModItems.GLEAMING_SALAD.get()
		));
		tag(ModTags.Items.DRINKS).addAll(keys(
			ModItems.MILK_BOTTLE.get(),
			ModItems.APPLE_CIDER.get(),
			ModItems.MELON_JUICE.get(),
			ModItems.HOT_COCOA.get()
		));
		tag(ModTags.Items.SWEETS).addAll(keys(
			Items.CAKE,
			Items.COOKIE,
			ModItems.CAKE_SLICE.get(),
			ModItems.APPLE_PIE_SLICE.get(),
			ModItems.SWEET_BERRY_CHEESECAKE_SLICE.get(),
			ModItems.CHOCOLATE_PIE_SLICE.get(),
			ModItems.PUMPKIN_PIE_SLICE.get(),
			ModItems.SWEET_BERRY_COOKIE.get(),
			ModItems.HONEY_COOKIE.get(),
			ModItems.MELON_POPSICLE.get(),
			ModItems.GLOW_BERRY_CUSTARD.get(),
			ModItems.FRUIT_SALAD.get()
		));
//		copy(ModTags.Blocks.FEASTS, ModTags.Items.FEASTS);
		tag(ModTags.Items.FEASTS).addAll(keys(
			ModItems.ROAST_CHICKEN_BLOCK.get(),
			ModItems.STUFFED_PUMPKIN_BLOCK.get(),
			ModItems.SHEPHERDS_PIE_BLOCK.get(),
			ModItems.HONEY_GLAZED_HAM_BLOCK.get(),
			ModItems.GLEAMING_SALAD_BLOCK.get(),
			ModItems.RICE_ROLL_MEDLEY_BLOCK.get()
		));
		tag(ModTags.Items.PIES).addAll(keys(
			Items.PUMPKIN_PIE,
			ModItems.APPLE_PIE.get(),
			ModItems.SWEET_BERRY_CHEESECAKE.get(),
			ModItems.CHOCOLATE_PIE.get()
		));
		tag(ModTags.Items.KNIVES).addAll(keys(ModItems.FLINT_KNIFE.get(), ModItems.IRON_KNIFE.get(), ModItems.DIAMOND_KNIFE.get(), ModItems.GOLDEN_KNIFE.get(), ModItems.NETHERITE_KNIFE.get()));
		tag(ModTags.Items.KNIFE_ENCHANTABLE).addTag(ModTags.Items.KNIVES);
		tag(ModTags.Items.STRAW_HARVESTERS).addTag(ModTags.Items.KNIVES);
		tag(ModTags.Items.CANVAS_SIGNS)
			.addAll(keys(ModItems.CANVAS_SIGN.get()))
			.addAll(keys(ModItems.WHITE_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.ORANGE_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.MAGENTA_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.LIGHT_BLUE_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.YELLOW_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.LIME_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.PINK_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.GRAY_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.LIGHT_GRAY_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.CYAN_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.PURPLE_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.BLUE_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.BROWN_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.GREEN_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.RED_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.BLACK_CANVAS_SIGN.get()));
		tag(ModTags.Items.HANGING_CANVAS_SIGNS)
			.addAll(keys(ModItems.HANGING_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.WHITE_HANGING_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.ORANGE_HANGING_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.MAGENTA_HANGING_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.LIGHT_BLUE_HANGING_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.YELLOW_HANGING_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.LIME_HANGING_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.PINK_HANGING_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.GRAY_HANGING_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.LIGHT_GRAY_HANGING_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.CYAN_HANGING_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.PURPLE_HANGING_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.BLUE_HANGING_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.BROWN_HANGING_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.GREEN_HANGING_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.RED_HANGING_CANVAS_SIGN.get()))
			.addAll(keys(ModItems.BLACK_HANGING_CANVAS_SIGN.get()));
//		copy(ModTags.Blocks.CABINETS, ModTags.Items.CABINETS);
//		copy(ModTags.Blocks.CABINETS_WOODEN, ModTags.Items.CABINETS_WOODEN);
		tag(ModTags.Items.CABINETS_WOODEN)
			.addAll(keys(ModItems.OAK_CABINET.get()))
			.addAll(keys(ModItems.SPRUCE_CABINET.get()))
			.addAll(keys(ModItems.BIRCH_CABINET.get()))
			.addAll(keys(ModItems.JUNGLE_CABINET.get()))
			.addAll(keys(ModItems.ACACIA_CABINET.get()))
			.addAll(keys(ModItems.DARK_OAK_CABINET.get()))
			.addAll(keys(ModItems.MANGROVE_CABINET.get()))
			.addAll(keys(ModItems.CHERRY_CABINET.get()))
			.addAll(keys(ModItems.BAMBOO_CABINET.get()))
			.addAll(keys(ModItems.CRIMSON_CABINET.get()))
			.addAll(keys(ModItems.WARPED_CABINET.get()));
		tag(ModTags.Items.CABINETS).addTag(ModTags.Items.CABINETS_WOODEN);

//		copy(ModTags.Blocks.MUSHROOM_COLONIES, ModTags.Items.MUSHROOM_COLONIES);
		tag(ModTags.Items.MUSHROOM_COLONIES)
			.addAll(keys(ModItems.BROWN_MUSHROOM_COLONY.get()))
			.addAll(keys(ModItems.RED_MUSHROOM_COLONY.get()));

		tag(ModTags.Items.FLINT_TOOL_MATERIALS).add(key(Items.FLINT));
		tag(ModTags.Items.SERVING_CONTAINERS).addAll(keys(Items.BOWL, Items.GLASS_BOTTLE, Items.BUCKET));
		tag(ModTags.Items.FLAT_ON_CUTTING_BOARD).addAll(keys(Items.TRIDENT, Items.SPYGLASS))
			.add(TagEntry.optionalElement(Identifier.parse("supplementaries:quiver")))
			.add(TagEntry.optionalElement(Identifier.parse("autumnity:turkey")))
			.add(TagEntry.optionalElement(Identifier.parse("autumnity:cooked_turkey")));
	}

	@SuppressWarnings("unchecked")
	private void registerNeoForgeTags() {
		// Add our custom tags to "common" tag groups
		tag(Tags.Items.CROPS)
			.addTag(CommonTags.Items.CROPS_GRAIN);
		tag(Tags.Items.DRINKS)
			.addTag(ModTags.Items.DRINKS);
		tag(Tags.Items.FOODS)
			.addAll(keys(ModItems.TOMATO_SAUCE.get()))
			.addAll(keys(ModItems.PIE_CRUST.get()))
			.addAll(keys(ModItems.PUMPKIN_SLICE.get()))
			.addAll(keys(ModItems.HAM.get()))
			.addAll(keys(ModItems.SMOKED_HAM.get()))
			.addAll(keys(ModItems.DOG_FOOD.get()))
			.addTag(ModTags.Items.SNACKS)
			.addTag(ModTags.Items.MEALS)
			.addTag(ModTags.Items.SWEETS)
			.addTag(CommonTags.Items.FOODS_LEAFY_GREEN)
			.addTag(CommonTags.Items.FOODS_DOUGH)
			.addTag(CommonTags.Items.FOODS_PASTA)
			.addTag(CommonTags.Items.FOODS_COOKED_EGG);

		tag(Tags.Items.FENCES).addAll(keys(ModItems.ROPE_FENCE.get()));
		tag(Tags.Items.FENCE_GATES).addAll(keys(ModItems.ROPE_FENCE_GATE.get()));

		tag(Tags.Items.DRINKS_MILK).addAll(keys(ModItems.MILK_BOTTLE.get()));

		tag(Tags.Items.FOODS_VEGETABLE).addAll(keys(ModItems.ONION.get(), ModItems.TOMATO.get()));
		tag(Tags.Items.FOODS_COOKIE).addAll(keys(ModItems.HONEY_COOKIE.get(), ModItems.SWEET_BERRY_COOKIE.get()));
		tag(Tags.Items.FOODS_DOUGH).addTag(CommonTags.Items.FOODS_DOUGH_WHEAT);
		tag(Tags.Items.FOODS_RAW_MEAT).addTags(CommonTags.Items.FOODS_RAW_CHICKEN, CommonTags.Items.FOODS_RAW_PORK, CommonTags.Items.FOODS_RAW_BEEF, CommonTags.Items.FOODS_RAW_MUTTON);
		tag(Tags.Items.FOODS_RAW_FISH).addTags(CommonTags.Items.FOODS_RAW_COD, CommonTags.Items.FOODS_RAW_SALMON);
		tag(Tags.Items.FOODS_COOKED_MEAT).addTags(CommonTags.Items.FOODS_COOKED_CHICKEN, CommonTags.Items.FOODS_COOKED_PORK, CommonTags.Items.FOODS_COOKED_BEEF, CommonTags.Items.FOODS_COOKED_MUTTON);
		tag(Tags.Items.FOODS_COOKED_FISH).addTags(CommonTags.Items.FOODS_COOKED_COD, CommonTags.Items.FOODS_COOKED_SALMON);
		tag(Tags.Items.FOODS_FOOD_POISONING).addAll(keys(
			ModItems.WHEAT_DOUGH.get(),
			ModItems.RAW_PASTA.get(),
			ModItems.CHICKEN_CUTS.get(),
			ModItems.NETHER_SALAD.get()
		));
		tag(Tags.Items.FOODS_EDIBLE_WHEN_PLACED)
			.addAll(keys(ModItems.APPLE_PIE.get()))
			.addAll(keys(ModItems.SWEET_BERRY_CHEESECAKE.get()))
			.addAll(keys(ModItems.CHOCOLATE_PIE.get()))
			.addTag(ModTags.Items.FEASTS);
		tag(Tags.Items.FOODS_SOUP)
			.addAll(keys(ModItems.BONE_BROTH.get()))
			.addAll(keys(ModItems.BEEF_STEW.get()))
			.addAll(keys(ModItems.VEGETABLE_SOUP.get()))
			.addAll(keys(ModItems.CHICKEN_SOUP.get()))
			.addAll(keys(ModItems.FISH_STEW.get()))
			.addAll(keys(ModItems.PUMPKIN_SOUP.get()))
			.addAll(keys(ModItems.BAKED_COD_STEW.get()))
			.addAll(keys(ModItems.NOODLE_SOUP.get()));
		tag(Tags.Items.FOODS_PIE)
			.addAll(keys(ModItems.APPLE_PIE_SLICE.get()))
			.addAll(keys(ModItems.SWEET_BERRY_CHEESECAKE_SLICE.get()))
			.addAll(keys(ModItems.CHOCOLATE_PIE_SLICE.get()))
			.addAll(keys(ModItems.PUMPKIN_PIE_SLICE.get()));

		tag(Tags.Items.TOOLS).addTag(CommonTags.Items.TOOLS_KNIFE);
		tag(Tags.Items.ROPES).addAll(keys(ModItems.ROPE.get()));
		tag(Tags.Items.SEEDS).addAll(keys(ModItems.CABBAGE_SEEDS.get(), ModItems.RICE.get(), ModItems.TOMATO_SEEDS.get()));
		tag(Tags.Items.CROPS).addTags(CommonTags.Items.CROPS_CABBAGE, CommonTags.Items.CROPS_ONION, CommonTags.Items.CROPS_RICE, CommonTags.Items.CROPS_TOMATO);
		tag(Tags.Items.STORAGE_BLOCKS).addTags(
			CommonTags.Items.STORAGE_BLOCKS_CARROT,
			CommonTags.Items.STORAGE_BLOCKS_POTATO,
			CommonTags.Items.STORAGE_BLOCKS_BEETROOT,
			CommonTags.Items.STORAGE_BLOCKS_CABBAGE,
			CommonTags.Items.STORAGE_BLOCKS_TOMATO,
			CommonTags.Items.STORAGE_BLOCKS_ONION,
			CommonTags.Items.STORAGE_BLOCKS_RICE,
			CommonTags.Items.STORAGE_BLOCKS_RICE_PANICLE,
			CommonTags.Items.STORAGE_BLOCKS_STRAW
		);
	}

	public void registerCommonTags() {
		tag(CommonTags.Items.CROPS_CABBAGE).addAll(keys(ModItems.CABBAGE.get(), ModItems.CABBAGE_LEAF.get()));
		tag(CommonTags.Items.CROPS_ONION).addAll(keys(ModItems.ONION.get()));
		tag(CommonTags.Items.CROPS_TOMATO).addAll(keys(ModItems.TOMATO.get()));
		tag(CommonTags.Items.CROPS_RICE).addAll(keys(ModItems.RICE.get()));

		tag(CommonTags.Items.FOODS_CABBAGE).addAll(keys(ModItems.CABBAGE.get(), ModItems.CABBAGE_LEAF.get()));
		tag(CommonTags.Items.FOODS_TOMATO).addAll(keys(ModItems.TOMATO.get()));
		tag(CommonTags.Items.FOODS_ONION).addAll(keys(ModItems.ONION.get()));

		tag(CommonTags.Items.FOODS_DOUGH_WHEAT).addAll(keys(ModItems.WHEAT_DOUGH.get()));
		tag(CommonTags.Items.CROPS_GRAIN).addAll(keys(Items.WHEAT, ModItems.RICE.get()));
		tag(CommonTags.Items.FOODS_PASTA).addAll(keys(ModItems.RAW_PASTA.get()));
		tag(CommonTags.Items.FOODS_LEAFY_GREEN).addTag(CommonTags.Items.FOODS_CABBAGE);

		tag(CommonTags.Items.FOODS_RAW_BACON).addAll(keys(ModItems.BACON.get()));
		tag(CommonTags.Items.FOODS_RAW_BEEF).addAll(keys(Items.BEEF, ModItems.MINCED_BEEF.get()));
		tag(CommonTags.Items.FOODS_RAW_CHICKEN).addAll(keys(Items.CHICKEN, ModItems.CHICKEN_CUTS.get()));
		tag(CommonTags.Items.FOODS_RAW_PORK).addAll(keys(Items.PORKCHOP)).addTag(CommonTags.Items.FOODS_RAW_BACON);
		tag(CommonTags.Items.FOODS_RAW_MUTTON).addAll(keys(Items.MUTTON, ModItems.MUTTON_CHOPS.get()));
		tag(CommonTags.Items.FOODS_RAW_COD).addAll(keys(Items.COD, ModItems.COD_SLICE.get()));
		tag(CommonTags.Items.FOODS_RAW_SALMON).addAll(keys(Items.SALMON, ModItems.SALMON_SLICE.get()));
		tag(CommonTags.Items.FOODS_SAFE_RAW_FISH).addTag(Tags.Items.FOODS_RAW_FISH).remove(key(Items.PUFFERFISH));

		tag(CommonTags.Items.FOODS_COOKED_BACON).addAll(keys(ModItems.COOKED_BACON.get()));
		tag(CommonTags.Items.FOODS_COOKED_BEEF).addAll(keys(Items.COOKED_BEEF, ModItems.BEEF_PATTY.get()));
		tag(CommonTags.Items.FOODS_COOKED_CHICKEN).addAll(keys(Items.COOKED_CHICKEN, ModItems.COOKED_CHICKEN_CUTS.get()));
		tag(CommonTags.Items.FOODS_COOKED_PORK).addAll(keys(Items.COOKED_PORKCHOP)).addTag(CommonTags.Items.FOODS_COOKED_BACON);
		tag(CommonTags.Items.FOODS_COOKED_MUTTON).addAll(keys(Items.COOKED_MUTTON, ModItems.COOKED_MUTTON_CHOPS.get()));
		tag(CommonTags.Items.FOODS_COOKED_COD).addAll(keys(Items.COOKED_COD, ModItems.COOKED_COD_SLICE.get()));
		tag(CommonTags.Items.FOODS_COOKED_SALMON).addAll(keys(Items.COOKED_SALMON, ModItems.COOKED_SALMON_SLICE.get()));
		tag(CommonTags.Items.FOODS_COOKED_EGG).addAll(keys(ModItems.FRIED_EGG.get()));

		tag(CommonTags.Items.STORAGE_BLOCKS_CARROT).addAll(keys(ModItems.CARROT_CRATE.get()));
		tag(CommonTags.Items.STORAGE_BLOCKS_POTATO).addAll(keys(ModItems.POTATO_CRATE.get()));
		tag(CommonTags.Items.STORAGE_BLOCKS_BEETROOT).addAll(keys(ModItems.BEETROOT_CRATE.get()));
		tag(CommonTags.Items.STORAGE_BLOCKS_CABBAGE).addAll(keys(ModItems.CABBAGE_CRATE.get()));
		tag(CommonTags.Items.STORAGE_BLOCKS_TOMATO).addAll(keys(ModItems.TOMATO_CRATE.get()));
		tag(CommonTags.Items.STORAGE_BLOCKS_ONION).addAll(keys(ModItems.ONION_CRATE.get()));
		tag(CommonTags.Items.STORAGE_BLOCKS_RICE).addAll(keys(ModItems.RICE_BAG.get()));
		tag(CommonTags.Items.STORAGE_BLOCKS_RICE_PANICLE).addAll(keys(ModItems.RICE_BALE.get()));
		tag(CommonTags.Items.STORAGE_BLOCKS_STRAW).addAll(keys(ModItems.STRAW_BALE.get()));

		tag(CommonTags.Items.TOOLS_KNIFE).addAll(keys(ModItems.FLINT_KNIFE.get(), ModItems.IRON_KNIFE.get(), ModItems.DIAMOND_KNIFE.get(), ModItems.GOLDEN_KNIFE.get(), ModItems.NETHERITE_KNIFE.get()));
	}

	public void registerCompatibilityTags() {
		tag(CompatibilityTags.CREATE_UPRIGHT_ON_BELT)
			.addTag(ModTags.Items.MEALS)
			.addTag(ModTags.Items.DRINKS)
			.addTag(ModTags.Items.FEASTS)
			.addAll(keys(ModItems.TOMATO_SAUCE.get()))
			.addAll(keys(ModItems.DOG_FOOD.get()))
			.addAll(keys(ModItems.FRUIT_SALAD.get()))
			.addAll(keys(ModItems.NETHER_SALAD.get()))
			.addAll(keys(ModItems.PIE_CRUST.get()))
			.addAll(keys(ModItems.APPLE_PIE.get()))
			.addAll(keys(ModItems.SWEET_BERRY_CHEESECAKE.get()))
			.addAll(keys(ModItems.CHOCOLATE_PIE.get()));

		tag(CompatibilityTags.CREATE_CA_PLANT_FOODS)
			.addAll(keys(ModItems.PUMPKIN_SLICE.get()))
			.addAll(keys(ModItems.ROTTEN_TOMATO.get()))
			.addAll(keys(ModItems.RICE_PANICLE.get()));
		tag(CompatibilityTags.CREATE_CA_PLANTS)
			.addAll(keys(ModItems.SANDY_SHRUB.get()))
			.addAll(keys(ModItems.BROWN_MUSHROOM_COLONY.get()))
			.addAll(keys(ModItems.RED_MUSHROOM_COLONY.get()));

		tag(CompatibilityTags.ORIGINS_MEAT)
			.addAll(keys(ModItems.FRIED_EGG.get()))
			.addAll(keys(ModItems.COD_SLICE.get()))
			.addAll(keys(ModItems.COOKED_COD_SLICE.get()))
			.addAll(keys(ModItems.SALMON_SLICE.get()))
			.addAll(keys(ModItems.COOKED_SALMON_SLICE.get()))
			.addAll(keys(ModItems.BACON_AND_EGGS.get()));

		tag(CompatibilityTags.SERENE_SEASONS_AUTUMN_CROPS)
			.addAll(keys(ModItems.CABBAGE_SEEDS.get()))
			.addAll(keys(ModItems.ONION.get()))
			.addAll(keys(ModItems.RICE.get()));
		tag(CompatibilityTags.SERENE_SEASONS_SPRING_CROPS)
			.addAll(keys(ModItems.ONION.get()));
		tag(CompatibilityTags.SERENE_SEASONS_SUMMER_CROPS)
			.addAll(keys(ModItems.TOMATO_SEEDS.get()))
			.addAll(keys(ModItems.RICE.get()));
		tag(CompatibilityTags.SERENE_SEASONS_WINTER_CROPS)
			.addAll(keys(ModItems.CABBAGE_SEEDS.get()));

		tag(CompatibilityTags.TINKERS_CONSTRUCT_SEEDS).addAll(keys(ModItems.ONION.get()));
	}

	private static Stream<ResourceKey<Item>> keys(Item... elements) {
		return Arrays.stream(elements).map(ItemTags::key);
	}

	private static ResourceKey<Item> key(Item element) {
		return BuiltInRegistries.ITEM.getResourceKey(element).orElseThrow();
	}
}
