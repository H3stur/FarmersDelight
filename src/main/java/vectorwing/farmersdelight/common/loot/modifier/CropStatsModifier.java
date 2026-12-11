package vectorwing.farmersdelight.common.loot.modifier;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;
import org.jetbrains.annotations.NotNull;
import vectorwing.farmersdelight.common.tag.ModTags;
import vectorwing.farmersdelight.common.world.PlantedCropStats;

import java.util.Optional;

/**
 * Passes the stats of a plant to the seeds and crops it drops, whether it was broken or picked.
 */
public class CropStatsModifier extends LootModifier
{
	public static final MapCodec<CropStatsModifier> CODEC = RecordCodecBuilder.mapCodec(instance -> codecStart(instance).apply(instance, CropStatsModifier::new));

	// Lower priorities run later. This should see the items added by every other modifier.
	public static final int PRIORITY = 0;

	public CropStatsModifier(Optional<Holder<LootItemCondition>> conditions, int priority) {
		super(conditions, priority);
	}

	@Override
	protected @NotNull ObjectArrayList<ItemStack> doApply(@NotNull ObjectArrayList<ItemStack> generatedLoot, @NotNull LootContext context) {
		BlockState state = context.getOptional(LootContextParams.BLOCK_STATE);
		Vec3 origin = context.getOptional(LootContextParams.ORIGIN);

		if (state != null && origin != null && state.is(ModTags.Blocks.HAS_CROP_STATS)) {
			BlockPos pos = BlockPos.containing(origin);
			generatedLoot.forEach(stack -> PlantedCropStats.applyToDrop(context.getLevel(), pos, stack));
		}
		return generatedLoot;
	}

	@Override
	public @NotNull MapCodec<? extends IGlobalLootModifier> codec() {
		return CODEC;
	}
}
