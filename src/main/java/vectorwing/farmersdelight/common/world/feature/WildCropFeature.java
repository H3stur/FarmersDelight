package vectorwing.farmersdelight.common.world.feature;

import net.minecraft.world.level.chunk.ChunkGenerator;
import com.mojang.serialization.MapCodec;
import java.util.Objects;
import java.util.stream.Stream;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import vectorwing.farmersdelight.common.world.configuration.WildCropConfiguration;

public record WildCropFeature(WildCropConfiguration config) implements Feature
{
	public static final MapCodec<WildCropFeature> CODEC = WildCropConfiguration.CODEC.xmap(WildCropFeature::new, WildCropFeature::config);

	@Override
	public MapCodec<WildCropFeature> codec() {
		return CODEC;
	}

	@Override
	public Stream<Holder<Feature>> getSubFeatures() {
		return Stream.of(config.primaryFeature(), config.secondaryFeature(), config.floorFeature())
			.filter(Objects::nonNull)
			.flatMap((feature) -> feature.value().getFeatures());
	}

	@Override
	public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin) {

		int i = 0;
		int tries = config.tries();
		int xzSpread = config.xzSpread() + 1;
		int ySpread = config.ySpread() + 1;

		BlockPos.MutableBlockPos mutablePos = new BlockPos.MutableBlockPos();

		Holder<PlacedFeature> floorFeature = config.floorFeature();
		if (floorFeature != null) {
			for (int j = 0; j < tries; ++j) {
				mutablePos.setWithOffset(origin, random.nextInt(xzSpread) - random.nextInt(xzSpread), random.nextInt(ySpread) - random.nextInt(ySpread), random.nextInt(xzSpread) - random.nextInt(xzSpread));
				if (config.floorFeature().value().place(level, chunkGenerator, random, mutablePos)) {
					++i;
				}
			}
		}

		for (int k = 0; k < tries; ++k) {
			int shorterXZ = xzSpread - 2;
			mutablePos.setWithOffset(origin, random.nextInt(shorterXZ) - random.nextInt(shorterXZ), random.nextInt(ySpread) - random.nextInt(ySpread), random.nextInt(shorterXZ) - random.nextInt(shorterXZ));
			if (config.primaryFeature().value().place(level, chunkGenerator, random, mutablePos)) {
				++i;
			}
		}

		for (int l = 0; l < tries; ++l) {
			mutablePos.setWithOffset(origin, random.nextInt(xzSpread) - random.nextInt(xzSpread), random.nextInt(ySpread) - random.nextInt(ySpread), random.nextInt(xzSpread) - random.nextInt(xzSpread));
			if (config.secondaryFeature().value().place(level, chunkGenerator, random, mutablePos)) {
				++i;
			}
		}

		return i > 0;
	}
}
