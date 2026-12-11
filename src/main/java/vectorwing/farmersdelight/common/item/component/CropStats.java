package vectorwing.farmersdelight.common.item.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;
import net.neoforged.neoforge.common.Tags;
import vectorwing.farmersdelight.common.registry.ModDataComponents;
import vectorwing.farmersdelight.common.utility.TextUtils;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

/**
 * The stats of a seed or crop. Values outside MIN to MAX are clamped, no matter where they come from.
 */
public record CropStats(int growth, int yield, int robustness) implements TooltipProvider
{
	public static final int MIN = 1;
	public static final int MAX = 100;
	public static final int DEFAULT_VALUE = 50;

	// How fast plants grow at MIN and MAX growth, compared to usual. DEFAULT_VALUE is always the usual speed.
	private static final float MIN_GROWTH_SPEED = 0.5F;
	private static final float MAX_GROWTH_SPEED = 2.0F;

	// The chance of losing a harvest at MIN yield, and of getting one more item at MAX yield. Neither happens at DEFAULT_VALUE.
	private static final float MAX_HARVEST_LOSS_CHANCE = 0.5F;
	private static final float MAX_EXTRA_HARVEST_CHANCE = 1.0F;

	public static final CropStats DEFAULT = new CropStats(DEFAULT_VALUE, DEFAULT_VALUE, DEFAULT_VALUE);

	public static final Codec<CropStats> CODEC = RecordCodecBuilder.create(instance -> instance.group(
			Codec.INT.optionalFieldOf("growth", DEFAULT_VALUE).forGetter(CropStats::growth),
			Codec.INT.optionalFieldOf("yield", DEFAULT_VALUE).forGetter(CropStats::yield),
			Codec.INT.optionalFieldOf("robustness", DEFAULT_VALUE).forGetter(CropStats::robustness)
	).apply(instance, CropStats::new));

	public static final StreamCodec<ByteBuf, CropStats> STREAM_CODEC = StreamCodec.composite(
			ByteBufCodecs.VAR_INT, CropStats::growth,
			ByteBufCodecs.VAR_INT, CropStats::yield,
			ByteBufCodecs.VAR_INT, CropStats::robustness,
			CropStats::new
	);

	public CropStats {
		growth = Mth.clamp(growth, MIN, MAX);
		yield = Mth.clamp(yield, MIN, MAX);
		robustness = Mth.clamp(robustness, MIN, MAX);
	}

	/**
	 * How fast the plant grows, compared to usual.
	 */
	public float growthSpeed() {
		return growth < DEFAULT_VALUE
				? Mth.map(growth, MIN, DEFAULT_VALUE, MIN_GROWTH_SPEED, 1.0F)
				: Mth.map(growth, DEFAULT_VALUE, MAX, 1.0F, MAX_GROWTH_SPEED);
	}

	/**
	 * The chance of a harvest being lost. Zero at DEFAULT_VALUE and above.
	 */
	public float harvestLossChance() {
		return yield < DEFAULT_VALUE ? Mth.map(yield, MIN, DEFAULT_VALUE, MAX_HARVEST_LOSS_CHANCE, 0.0F) : 0.0F;
	}

	/**
	 * The chance of a harvest having one more item. Zero at DEFAULT_VALUE and below.
	 */
	public float extraHarvestChance() {
		return yield > DEFAULT_VALUE ? Mth.map(yield, DEFAULT_VALUE, MAX, 0.0F, MAX_EXTRA_HARVEST_CHANCE) : 0.0F;
	}

	/**
	 * Rolls each stat separately, with every value from MIN to MAX being equally likely.
	 */
	public static CropStats random(RandomSource random) {
		return new CropStats(random.nextIntBetweenInclusive(MIN, MAX), random.nextIntBetweenInclusive(MIN, MAX), random.nextIntBetweenInclusive(MIN, MAX));
	}

	@Override
	public void addToTooltip(Item.TooltipContext context, Consumer<Component> consumer, TooltipFlag flag, DataComponentGetter components) {
		consumer.accept(TextUtils.tooltip("crop_stats.growth", growth).withStyle(ChatFormatting.GRAY));
		consumer.accept(TextUtils.tooltip("crop_stats.yield", yield).withStyle(ChatFormatting.GRAY));
		consumer.accept(TextUtils.tooltip("crop_stats.robustness", robustness).withStyle(ChatFormatting.GRAY));
	}

	/**
	 * The stats of a seed or crop item, or empty if the item has none.
	 */
	public static Optional<CropStats> of(ItemStack stack) {
		return Optional.ofNullable(stack.get(ModDataComponents.CROP_STATS.get()));
	}

	/**
	 * Whether this item can have stats, and is meant to be planted. This includes crops which are their own seeds, such as carrots.
	 */
	public static boolean isSeed(ItemStack stack) {
		return stack.has(ModDataComponents.CROP_STATS.get()) && (stack.is(Tags.Items.SEEDS) || stack.is(ItemTags.VILLAGER_PLANTABLE_SEEDS));
	}

	/**
	 * Passes the stats of a crop to whatever a recipe made out of it, such as seeds or slices. Results which can't have stats are left alone.
	 */
	public static void passToResults(ItemStack crop, List<ItemStack> results) {
		of(crop).ifPresent(stats -> results.stream()
				.filter(result -> result.has(ModDataComponents.CROP_STATS.get()))
				.forEach(result -> result.set(ModDataComponents.CROP_STATS.get(), stats)));
	}
}
