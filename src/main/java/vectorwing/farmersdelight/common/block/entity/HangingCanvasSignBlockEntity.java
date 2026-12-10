package vectorwing.farmersdelight.common.block.entity;

import net.minecraft.world.level.block.entity.SignText;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.HangingSignBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import vectorwing.farmersdelight.common.block.state.CanvasSign;
import vectorwing.farmersdelight.common.registry.ModBlockEntityTypes;

public class HangingCanvasSignBlockEntity extends HangingSignBlockEntity
{
	public HangingCanvasSignBlockEntity(BlockPos pos, BlockState state) {
		super(pos, state);
		this.applyDefaultTextColor();
	}

	/**
	 * Blank text defaults to white on dark canvas, so it remains readable.
	 */
	private void applyDefaultTextColor() {
		if (this.getBlockState().getBlock() instanceof CanvasSign canvasSign && canvasSign.isDarkBackground()) {
			SignText whiteText = SignText.EMPTY.asMutable().setColor(DyeColor.WHITE).asImmutable();
			if (this.frontText == SignText.EMPTY) this.frontText = whiteText;
			if (this.backText == SignText.EMPTY) this.backText = whiteText;
		}
	}

	@Override
	protected void applyImplicitComponents(DataComponentGetter components) {
		super.applyImplicitComponents(components);
		this.applyDefaultTextColor();
	}

	@Override
	public BlockEntityType<?> getType() {
		return ModBlockEntityTypes.HANGING_CANVAS_SIGN.get();
	}

	@Override
	public boolean isValidBlockState(BlockState state) {
		return this.getType().isValid(state);
	}

	public int getTextLineHeight() {
		return 9;
	}

	public int getMaxTextLineWidth() {
		return 60;
	}
}
