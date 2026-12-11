package vectorwing.farmersdelight.common.world;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.chunk.LevelChunk;
import vectorwing.farmersdelight.common.item.component.CropStats;
import vectorwing.farmersdelight.common.registry.ModAttachmentTypes;
import vectorwing.farmersdelight.common.registry.ModDataComponents;
import vectorwing.farmersdelight.common.tag.ModTags;

import javax.annotation.Nullable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * The stats of every plant in a chunk, stored as a chunk attachment.
 * <p>
 * A plant with nothing stored has CropStats.DEFAULT, unless it's in the HAS_RANDOM_CROP_STATS tag. Those are assumed to be wild:
 * their stats are rolled the first time they're needed, and stored from then on. This is why they're always stored when placed, even if default.
 * <p>
 * Breaking a plant leaves its entry behind, because players remove a block before its drops are rolled.
 * Leftovers are cleared when something new is planted there, or when the chunk is next loaded.
 * <p>
 * This only exists on the server.
 */
public class PlantedCropStats
{
	/**
	 * @param placedRipe Whether this was placed as something ready to harvest, such as a pumpkin, instead of growing into it
	 */
	private record Plant(CropStats stats, boolean placedRipe)
	{
	}

	private record Entry(BlockPos pos, CropStats stats, boolean placedRipe)
	{
		private static final Codec<Entry> CODEC = RecordCodecBuilder.create(instance -> instance.group(
				BlockPos.CODEC.fieldOf("pos").forGetter(Entry::pos),
				CropStats.CODEC.fieldOf("stats").forGetter(Entry::stats),
				Codec.BOOL.optionalFieldOf("placed_ripe", false).forGetter(Entry::placedRipe)
		).apply(instance, Entry::new));
	}

	public static final MapCodec<PlantedCropStats> CODEC = Entry.CODEC.listOf().fieldOf("plants").xmap(PlantedCropStats::new, PlantedCropStats::entries);

	private final Map<BlockPos, Plant> plants = new HashMap<>();

	public PlantedCropStats() {
	}

	private PlantedCropStats(List<Entry> entries) {
		entries.forEach(entry -> this.plants.put(entry.pos(), new Plant(entry.stats(), entry.placedRipe())));
	}

	private List<Entry> entries() {
		return this.plants.entrySet().stream().map(entry -> new Entry(entry.getKey(), entry.getValue().stats(), entry.getValue().placedRipe())).toList();
	}

	public boolean isEmpty() {
		return this.plants.isEmpty();
	}

	/**
	 * The stats of the plant at this position, or empty if the block there isn't one.
	 */
	public static Optional<CropStats> get(ServerLevel level, BlockPos pos) {
		BlockState state = level.getBlockState(pos);
		return state.is(ModTags.Blocks.HAS_CROP_STATS) ? Optional.of(getOrRoll(level, pos, state)) : Optional.empty();
	}

	/**
	 * Sets the stats of the plant at this position. Does nothing if the block there isn't one.
	 */
	public static void set(Level level, BlockPos pos, CropStats stats) {
		set(level, pos, stats, false);
	}

	private static void set(Level level, BlockPos pos, CropStats stats, boolean placedRipe) {
		BlockState state = level.getBlockState(pos);
		if (!(level instanceof ServerLevel) || !state.is(ModTags.Blocks.HAS_CROP_STATS)) {
			return;
		}
		LevelChunk chunk = level.getChunkAt(pos);
		if (stats.equals(CropStats.DEFAULT) && !state.is(ModTags.Blocks.HAS_RANDOM_CROP_STATS)) {
			clear(chunk, pos);
		} else {
			store(chunk, pos, new Plant(stats, placedRipe));
		}
	}

	/**
	 * Passes the stats of a seed or crop item to the plant which was just placed from it.
	 */
	public static void plant(Level level, BlockPos pos, ItemStack stack) {
		CropStats.of(stack).ifPresent(stats -> {
			BlockState state = level.getBlockState(pos);
			boolean placedRipe = CropHarvest.isRipe(state);
			set(level, pos, stats, placedRipe);
			if (state.hasProperty(BlockStateProperties.DOUBLE_BLOCK_HALF) && level.getBlockState(pos.above()).is(state.getBlock())) {
				set(level, pos.above(), stats, placedRipe);
			}
		});
	}

	/**
	 * Passes the stats of a plant to another one which has just grown out of it.
	 */
	public static void spread(Level level, BlockPos from, BlockPos to) {
		if (level instanceof ServerLevel serverLevel) {
			get(serverLevel, from).ifPresent(stats -> set(level, to, stats));
		}
	}

	/**
	 * Passes the stats of a plant to an item dropped by it, if that item can have stats.
	 * The plant may have been removed already, as long as nothing else was planted there.
	 *
	 * @param state The plant, as it was when it dropped the item
	 */
	public static void applyToDrop(Level level, BlockPos pos, BlockState state, ItemStack drop) {
		if (level instanceof ServerLevel serverLevel && drop.has(ModDataComponents.CROP_STATS.get())) {
			drop.set(ModDataComponents.CROP_STATS.get(), getOrRoll(serverLevel, pos, state));
		}
	}

	/**
	 * How fast the plant at this position grows, compared to usual. Wild plants grow as usual until their stats are rolled.
	 */
	public static float getGrowthSpeed(ServerLevel level, BlockPos pos, BlockState state) {
		if (!state.is(ModTags.Blocks.HAS_CROP_STATS)) {
			return 1.0F;
		}
		Plant plant = getStored(level.getChunkAt(pos), pos);
		return plant == null ? 1.0F : plant.stats().growthSpeed();
	}

	/**
	 * The stats of a plant which is being harvested, or empty if it didn't grow there, but was placed in a state which is already ripe.
	 * The plant may have been removed already, as long as nothing else was planted there.
	 *
	 * @param state The plant, as it was when it was harvested
	 */
	static Optional<CropStats> getForHarvest(ServerLevel level, BlockPos pos, BlockState state) {
		Plant plant = getStored(level.getChunkAt(pos), pos);
		return plant != null && plant.placedRipe() ? Optional.empty() : Optional.of(getOrRoll(level, pos, state));
	}

	/**
	 * Forgets leftover stats when a plant appears where there was none before, so it doesn't inherit them.
	 */
	public static void onBlockChange(LevelChunk chunk, BlockPos pos, BlockState newState) {
		if (chunk.hasData(ModAttachmentTypes.PLANTED_CROP_STATS)
				&& newState.is(ModTags.Blocks.HAS_CROP_STATS)
				&& !chunk.getBlockState(pos).is(ModTags.Blocks.HAS_CROP_STATS)) {
			clear(chunk, pos);
		}
	}

	/**
	 * Forgets the stats of every plant in the chunk which no longer exists.
	 */
	public static void removeLeftovers(LevelChunk chunk) {
		PlantedCropStats data = chunk.getExistingDataOrNull(ModAttachmentTypes.PLANTED_CROP_STATS);
		if (data != null) {
			data.plants.keySet().removeIf(pos -> !chunk.getBlockState(pos).is(ModTags.Blocks.HAS_CROP_STATS));
		}
	}

	private static CropStats getOrRoll(ServerLevel level, BlockPos pos, BlockState state) {
		LevelChunk chunk = level.getChunkAt(pos);
		Plant stored = getStored(chunk, pos);
		if (stored != null) {
			return stored.stats();
		}
		if (!state.is(ModTags.Blocks.HAS_RANDOM_CROP_STATS)) {
			return CropStats.DEFAULT;
		}
		CropStats rolled = CropStats.random(level.getRandom());
		store(chunk, pos, new Plant(rolled, false));
		return rolled;
	}

	@Nullable
	private static Plant getStored(LevelChunk chunk, BlockPos pos) {
		PlantedCropStats data = chunk.getExistingDataOrNull(ModAttachmentTypes.PLANTED_CROP_STATS);
		return data == null ? null : data.plants.get(pos);
	}

	private static void store(LevelChunk chunk, BlockPos pos, Plant plant) {
		chunk.getData(ModAttachmentTypes.PLANTED_CROP_STATS).plants.put(pos.immutable(), plant);
		chunk.markUnsaved();
	}

	private static void clear(LevelChunk chunk, BlockPos pos) {
		PlantedCropStats data = chunk.getExistingDataOrNull(ModAttachmentTypes.PLANTED_CROP_STATS);
		if (data != null && data.plants.remove(pos) != null) {
			chunk.markUnsaved();
		}
	}
}
