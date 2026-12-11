package vectorwing.farmersdelight.common.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vectorwing.farmersdelight.common.world.PlantedCropStats;

/**
 * Prevents new plants from inheriting the stats of whichever plant was in the same place before.
 */
@Mixin(LevelChunk.class)
public class ClearCropStatsMixin
{
	@Inject(method = "setBlockState", at = @At("HEAD"))
	private void clearCropStats(BlockPos pos, BlockState state, int flags, CallbackInfoReturnable<BlockState> cir) {
		PlantedCropStats.onBlockChange((LevelChunk) (Object) this, pos, state);
	}
}
