package vectorwing.farmersdelight.data;

import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.BlockTransformer;
import net.minecraft.data.PackOutput;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.component.BlockTransformers;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.BlockTransformAppender;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;
import org.jetbrains.annotations.NotNull;
import vectorwing.farmersdelight.common.registry.ModBlocks;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class DataMaps extends DataMapProvider
{
	protected DataMaps(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
		super(packOutput, lookupProvider);
	}

	@Override
	protected void gather(HolderLookup.@NotNull Provider provider) {
		builder(NeoForgeDataMaps.BLOCK_TRANSFORM_APPENDERS)
			.add(BlockTransformers.HOE, new BlockTransformAppender(List.of(
				BlockTransformer.BlockTransformData.builder(
						BlockPredicate.allOf(
							BlockPredicate.matchesBlocks(ModBlocks.RICH_SOIL.get()),
							BlockPredicate.matchesTag(Direction.UP, BlockTags.AIR)
						),
						ModBlocks.RICH_SOIL_FARMLAND.get())
					.sound(SoundEvents.HOE_TILL)
					.disallowedFaces(List.of(Direction.DOWN))
					.build()
			)), false);
	}
}
