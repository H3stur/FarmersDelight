package vectorwing.farmersdelight.common.mixin;

import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vectorwing.farmersdelight.common.Configuration;
import vectorwing.farmersdelight.common.registry.ModItems;

@Mixin(Item.class)
public class PlacePumpkinPieMixin
{
	@Inject(
			method = "useOn",
			at = @At("TAIL"),
			cancellable = true)
	private void usePumpkinPie(UseOnContext context, CallbackInfoReturnable<InteractionResult> cir) {
		if (!context.getItemInHand().is(Items.PUMPKIN_PIE))
			return;

		Player player = context.getPlayer();
		if (Configuration.ENABLE_PUMPKIN_PIE_SNEAK_TO_PLACE.get() && (player == null || !player.isSecondaryUseActive()))
			return;

		// Calling useOn() here would also attempt to consume the placeholder item.
		InteractionResult result = ((BlockItem) ModItems.DEBUG_PUMPKIN_PIE.get()).place(new BlockPlaceContext(context));
		if (result.consumesAction()) {
			cir.setReturnValue(result);
		}
	}
}
