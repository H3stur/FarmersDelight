package vectorwing.farmersdelight.common.event;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AttachedStemBlock;
import net.minecraft.world.level.block.CaveVines;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.ChunkEvent;
import net.neoforged.neoforge.event.level.block.CropGrowEvent;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.world.PlantedCropStats;

@EventBusSubscriber(modid = FarmersDelight.MODID)
public class CropStatsEvents
{
	/**
	 * Vanilla plants which grow into other blocks. This mod's own plants handle it in their classes.
	 */
	@SubscribeEvent
	public static void onCropGrow(CropGrowEvent.Post event) {
		if (!(event.getLevel() instanceof Level level)) {
			return;
		}
		BlockPos pos = event.getPos();
		BlockState state = event.getState();

		if (state.getBlock() instanceof AttachedStemBlock) {
			PlantedCropStats.spread(level, pos, pos.relative(state.getValue(AttachedStemBlock.FACING)));
		} else if (state.getBlock() instanceof CaveVines) {
			PlantedCropStats.spread(level, pos.above(), pos);
		}
	}

	@SubscribeEvent
	public static void onChunkLoad(ChunkEvent.Load event) {
		PlantedCropStats.removeLeftovers(event.getChunk());
	}
}
