package vectorwing.farmersdelight.client.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.SignEditScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.PlainSignBlock;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignTextSlot;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.block.state.CanvasSign;

public class CanvasSignEditScreen extends SignEditScreen
{
	private final Identifier texture;
	private final int displayedHeight;

	public CanvasSignEditScreen(SignBlockEntity sign, SignTextSlot slot, boolean shouldFilter) {
		super(sign, slot, shouldFilter);
		String dyeName = sign.getBlockState().getBlock() instanceof CanvasSign canvasSign && canvasSign.getBackgroundColor() != null
			? "_" + canvasSign.getBackgroundColor().getName() : "";
		this.texture = FarmersDelight.id("textures/gui/signs/canvas" + dyeName + ".png");
		boolean isWallSign = PlainSignBlock.getAttachmentPoint(sign.getBlockState()) == PlainSignBlock.Attachment.WALL;
		this.displayedHeight = isWallSign ? 12 : 26;
	}

	@Override
	protected void extractSignBackground(GuiGraphicsExtractor graphics) {
		graphics.pose().translate(0.0F, 27.0F);
		graphics.pose().scale(MAGIC_BACKGROUND_SCALE, MAGIC_BACKGROUND_SCALE);
		graphics.blit(RenderPipelines.GUI_TEXTURED, this.texture, -12, -13, 0.0F, 0.0F, 24, this.displayedHeight, 24, 26);
	}
}
