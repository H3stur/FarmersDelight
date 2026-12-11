package vectorwing.farmersdelight.common.world;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.Tags;
import vectorwing.farmersdelight.common.registry.ModBlocks;
import vectorwing.farmersdelight.common.registry.ModDataComponents;

import java.util.List;

/**
 * Applies the yield of plants to what they drop when harvested.
 */
public class CropHarvest
{
	/**
	 * Whether breaking or picking this plant counts as a harvest. Wild crops never do, as they're a source of seeds.
	 */
	public static boolean isRipe(BlockState state) {
		return switch (state.getBlock()) {
			case CropBlock crop -> crop.isMaxAge(state);
			case NetherWartBlock ignored -> state.getValue(NetherWartBlock.AGE) >= NetherWartBlock.MAX_AGE;
			case CocoaBlock ignored -> state.getValue(CocoaBlock.AGE) >= CocoaBlock.MAX_AGE;
			case SweetBerryBushBlock ignored -> state.getValue(SweetBerryBushBlock.AGE) > 1;
			case PitcherCropBlock ignored -> state.getValue(PitcherCropBlock.AGE) >= PitcherCropBlock.MAX_AGE;
			case CaveVines ignored -> CaveVines.hasGlowBerries(state);
			default -> state.is(Blocks.MELON) || state.is(Blocks.PUMPKIN) || state.is(Blocks.TORCHFLOWER) || state.is(Blocks.PITCHER_PLANT);
		};
	}

	/**
	 * Adds an item to the harvest, or removes the harvest entirely, depending on the plant's yield. Other drops are left alone.
	 * Does nothing to unripe plants, nor to those which were placed ripe, as that would allow duplicating them.
	 *
	 * @param state The plant, as it was when it was harvested
	 */
	public static void applyYield(Level level, BlockPos pos, BlockState state, List<ItemStack> drops) {
		if (!(level instanceof ServerLevel serverLevel) || !isRipe(state)) {
			return;
		}
		PlantedCropStats.getForHarvest(serverLevel, pos, state).ifPresent(stats -> {
			RandomSource random = level.getRandom();
			if (random.nextFloat() < stats.extraHarvestChance()) {
				drops.stream().filter(drop -> isHarvest(state, drop)).findFirst().ifPresent(drop -> drop.grow(1));
			} else if (random.nextFloat() < stats.harvestLossChance()) {
				loseHarvest(state, drops);
			}
		});
	}

	private static void loseHarvest(BlockState state, List<ItemStack> drops) {
		ItemStack seed = drops.stream().filter(drop -> isHarvest(state, drop)).findFirst().map(drop -> drop.copyWithCount(1)).orElse(ItemStack.EMPTY);
		drops.removeIf(drop -> isHarvest(state, drop));
		if (!seed.isEmpty() && isOwnSeed(state, seed)) {
			drops.add(seed);
		}
	}

	/**
	 * Seeds aren't part of the harvest, except for rice, which comes directly from its panicles when using a knife.
	 */
	private static boolean isHarvest(BlockState state, ItemStack drop) {
		return drop.has(ModDataComponents.CROP_STATS.get()) && (!drop.is(Tags.Items.SEEDS) || state.is(ModBlocks.RICE_CROP_PANICLES.get()));
	}

	/**
	 * Crops such as carrots have no separate seeds. Losing the harvest still returns the one which was planted, as if the crop was unripe.
	 */
	private static boolean isOwnSeed(BlockState state, ItemStack drop) {
		return (state.getBlock() instanceof CropBlock || state.getBlock() instanceof NetherWartBlock || state.getBlock() instanceof CocoaBlock)
				&& drop.is(state.getBlock().asItem());
	}
}
