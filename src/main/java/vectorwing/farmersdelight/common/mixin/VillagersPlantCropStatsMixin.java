package vectorwing.farmersdelight.common.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.behavior.HarvestFarmland;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import vectorwing.farmersdelight.common.world.PlantedCropStats;

/**
 * Passes crop stats from seeds to the plants placed by Farmer villagers, who don't place them as players do.
 */
@Mixin(HarvestFarmland.class)
public class VillagersPlantCropStatsMixin
{
	@WrapOperation(method = "tick(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/npc/villager/Villager;J)V",
		at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerLevel;setBlockAndUpdate(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)Z"))
	private boolean plantCropStats(ServerLevel level, BlockPos pos, BlockState state, Operation<Boolean> original, @Local ItemStack seeds) {
		boolean placed = original.call(level, pos, state);
		PlantedCropStats.plant(level, pos, seeds);
		return placed;
	}
}
