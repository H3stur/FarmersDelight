package vectorwing.farmersdelight.common.registry;

import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.world.PlantedCropStats;

import java.util.function.Supplier;

public class ModAttachmentTypes
{
	public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, FarmersDelight.MODID);

	// Chunks
	public static final Supplier<AttachmentType<PlantedCropStats>> PLANTED_CROP_STATS = ATTACHMENT_TYPES.register("planted_crop_stats",
			() -> AttachmentType.builder(() -> new PlantedCropStats()).serialize(PlantedCropStats.CODEC, stats -> !stats.isEmpty()).build());
}
