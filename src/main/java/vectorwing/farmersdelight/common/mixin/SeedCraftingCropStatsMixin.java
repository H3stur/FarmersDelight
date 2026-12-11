package vectorwing.farmersdelight.common.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.ShapelessRecipe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import vectorwing.farmersdelight.common.item.component.CropStats;

import java.util.List;

/**
 * Passes crop stats from a crop to the seeds crafted out of it. Only applies to recipes with a single ingredient.
 */
@Mixin(ShapelessRecipe.class)
public class SeedCraftingCropStatsMixin
{
	@ModifyReturnValue(method = "assemble(Lnet/minecraft/world/item/crafting/CraftingInput;)Lnet/minecraft/world/item/ItemStack;", at = @At("RETURN"))
	private ItemStack passCropStats(ItemStack result, @Local(argsOnly = true) CraftingInput input) {
		if (input.ingredientCount() == 1 && CropStats.isSeed(result)) {
			input.items().stream().filter(stack -> !stack.isEmpty()).findFirst().ifPresent(crop -> CropStats.passToResults(crop, List.of(result)));
		}
		return result;
	}
}
