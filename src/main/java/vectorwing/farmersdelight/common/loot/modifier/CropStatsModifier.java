package vectorwing.farmersdelight.common.loot.modifier;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;
import org.jetbrains.annotations.NotNull;
import vectorwing.farmersdelight.common.item.component.CropStats;
import vectorwing.farmersdelight.common.registry.ModDataComponents;
import vectorwing.farmersdelight.common.tag.ModTags;
import vectorwing.farmersdelight.common.world.CropHarvest;
import vectorwing.farmersdelight.common.world.PlantedCropStats;

import javax.annotation.Nullable;
import java.util.Optional;

/**
 * Passes the stats of a plant to the seeds and crops it drops, whether it was broken or picked, and applies its yield to them.
 * Seeds found in the wild, by breaking other blocks such as grass or with the help of a Sniffer, get random stats instead.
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

		if (state != null && state.is(ModTags.Blocks.HAS_CROP_STATS)) {
			if (origin != null) {
				BlockPos pos = BlockPos.containing(origin);
				generatedLoot.forEach(stack -> PlantedCropStats.applyToDrop(context.getLevel(), pos, state, stack));
				CropHarvest.applyYield(context.getLevel(), pos, state, generatedLoot);
			}
		} else if (isForaging(state, context)) {
			CropStats stats = CropStats.random(context.getRandom());
			generatedLoot.stream().filter(CropStats::isSeed).forEach(stack -> stack.set(ModDataComponents.CROP_STATS.get(), stats));
		}
		return generatedLoot;
	}

	/**
	 * Blocks with block entities are excluded, as they may be dropping seeds which were stored in them.
	 */
	private static boolean isForaging(@Nullable BlockState state, LootContext context) {
		return state != null ? !state.hasBlockEntity() : context.getQueriedLootTableId().equals(BuiltInLootTables.SNIFFER_DIGGING.identifier());
	}

	@Override
	public @NotNull MapCodec<? extends IGlobalLootModifier> codec() {
		return CODEC;
	}
}
