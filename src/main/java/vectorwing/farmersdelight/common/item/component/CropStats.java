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
