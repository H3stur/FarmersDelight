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

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * The stats of every plant in a chunk, stored as a chunk attachment. Only plants which differ from CropStats.DEFAULT are stored.
 * <p>
 * Breaking a plant leaves its entry behind, because players remove a block before its drops are rolled.
 * Leftovers are cleared when something new is planted there, or when the chunk is next loaded.
 * <p>
 * This only exists on the server.
 */
public class PlantedCropStats
{
	private record Entry(BlockPos pos, CropStats stats)
	{
		private static final Codec<Entry> CODEC = RecordCodecBuilder.create(instance -> instance.group(
				BlockPos.CODEC.fieldOf("pos").forGetter(Entry::pos),
				CropStats.CODEC.fieldOf("stats").forGetter(Entry::stats)
		).apply(instance, Entry::new));
	}

	public static final MapCodec<PlantedCropStats> CODEC = Entry.CODEC.listOf().fieldOf("plants").xmap(PlantedCropStats::new, PlantedCropStats::entries);

	private final Map<BlockPos, CropStats> plants = new HashMap<>();

	public PlantedCropStats() {
	}

	private PlantedCropStats(List<Entry> entries) {
		entries.forEach(entry -> this.plants.put(entry.pos(), entry.stats()));
	}

	private List<Entry> entries() {
		return this.plants.entrySet().stream().map(entry -> new Entry(entry.getKey(), entry.getValue())).toList();
	}

	public boolean isEmpty() {
		return this.plants.isEmpty();
	}

	/**
	 * The stats of the plant at this position, or empty if the block there isn't one.
	 */
	public static Optional<CropStats> get(ServerLevel level, BlockPos pos) {
		return level.getBlockState(pos).is(ModTags.Blocks.HAS_CROP_STATS) ? Optional.of(getStored(level, pos)) : Optional.empty();
	}

	/**
	 * Sets the stats of the plant at this position. Does nothing if the block there isn't one.
	 */
	public static void set(Level level, BlockPos pos, CropStats stats) {
		if (!(level instanceof ServerLevel) || !level.getBlockState(pos).is(ModTags.Blocks.HAS_CROP_STATS)) {
			return;
		}
		LevelChunk chunk = level.getChunkAt(pos);
		if (stats.equals(CropStats.DEFAULT)) {
			clear(chunk, pos);
		} else {
			chunk.getData(ModAttachmentTypes.PLANTED_CROP_STATS).plants.put(pos.immutable(), stats);
			chunk.markUnsaved();
		}
	}

	/**
	 * Passes the stats of a seed or crop item to the plant which was just placed from it.
	 */
	public static void plant(Level level, BlockPos pos, ItemStack stack) {
		CropStats.of(stack).ifPresent(stats -> {
			set(level, pos, stats);
			if (level.getBlockState(pos).hasProperty(BlockStateProperties.DOUBLE_BLOCK_HALF) && level.getBlockState(pos.above()).is(level.getBlockState(pos).getBlock())) {
				set(level, pos.above(), stats);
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
	 */
	public static void applyToDrop(Level level, BlockPos pos, ItemStack drop) {
		if (level instanceof ServerLevel serverLevel && drop.has(ModDataComponents.CROP_STATS.get())) {
			drop.set(ModDataComponents.CROP_STATS.get(), getStored(serverLevel, pos));
		}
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

	private static CropStats getStored(ServerLevel level, BlockPos pos) {
		PlantedCropStats data = level.getChunkAt(pos).getExistingDataOrNull(ModAttachmentTypes.PLANTED_CROP_STATS);
		return data == null ? CropStats.DEFAULT : data.plants.getOrDefault(pos, CropStats.DEFAULT);
	}

	private static void clear(LevelChunk chunk, BlockPos pos) {
		PlantedCropStats data = chunk.getExistingDataOrNull(ModAttachmentTypes.PLANTED_CROP_STATS);
		if (data != null && data.plants.remove(pos) != null) {
			chunk.markUnsaved();
		}
	}
}
