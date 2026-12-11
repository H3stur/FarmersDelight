package vectorwing.farmersdelight.common.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import vectorwing.farmersdelight.common.world.PlantedCropStats;

/**
 * Makes plants skip some of their random ticks, or receive additional ones, depending on their growth stat.
 */
@Mixin(ServerLevel.class)
public class CropGrowthSpeedMixin
{
	@WrapOperation(method = "tickChunk",
		at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;randomTick(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/util/RandomSource;)V"))
	private void applyGrowthSpeed(BlockState state, ServerLevel level, BlockPos pos, RandomSource random, Operation<Void> original) {
		float speed = PlantedCropStats.getGrowthSpeed(level, pos, state);

		if (speed >= 1.0F || random.nextFloat() < speed) {
			original.call(state, level, pos, random);
		}
		if (speed > 1.0F && random.nextFloat() < speed - 1.0F) {
			BlockState newState = level.getBlockState(pos);
			if (newState.is(state.getBlock()) && newState.isRandomlyTicking()) {
				original.call(newState, level, pos, random);
			}
		}
	}
}
