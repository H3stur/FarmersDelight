package vectorwing.farmersdelight.data;

import net.minecraft.world.entity.EntityTypes;
import java.util.stream.Stream;
import java.util.Arrays;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.world.entity.EntityType;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.tag.ModTags;

import java.util.concurrent.CompletableFuture;

public class EntityTags extends EntityTypeTagsProvider
{
	public EntityTags(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
		super(output, lookupProvider, FarmersDelight.MODID);
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		this.tag(ModTags.EntityTypes.DOG_FOOD_USERS).addAll(keys(EntityTypes.WOLF));
		this.tag(ModTags.EntityTypes.HORSE_FEED_USERS).addAll(keys(
			EntityTypes.HORSE,
			EntityTypes.SKELETON_HORSE,
			EntityTypes.ZOMBIE_HORSE,
			EntityTypes.DONKEY,
			EntityTypes.MULE,
			EntityTypes.LLAMA));
		this.tag(ModTags.EntityTypes.HORSE_FEED_TEMPTED).addAll(keys(
			EntityTypes.HORSE,
			EntityTypes.DONKEY,
			EntityTypes.MULE));
	}

	private static Stream<ResourceKey<EntityType<?>>> keys(EntityType<?>... elements) {
		return Arrays.stream(elements).map(EntityTags::key);
	}

	private static ResourceKey<EntityType<?>> key(EntityType<?> element) {
		return BuiltInRegistries.ENTITY_TYPE.getResourceKey(element).orElseThrow();
	}
}
