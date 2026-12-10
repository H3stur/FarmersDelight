package vectorwing.farmersdelight.client.gui;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.HangingSignEditScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import org.joml.Vector3f;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignTextSlot;
import org.joml.Vector3fc;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.block.state.CanvasSign;

public class HangingCanvasSignEditScreen extends HangingSignEditScreen
{
	private static final Vector3fc TEXT_SCALE = new Vector3f(0.9F, 0.9F, 0.9F);

	private final Identifier texture;

	public HangingCanvasSignEditScreen(SignBlockEntity sign, SignTextSlot slot, boolean shouldFilter) {
		super(sign, slot, shouldFilter);
		String dyeName = sign.getBlockState().getBlock() instanceof CanvasSign canvasSign && canvasSign.getBackgroundColor() != null
			? "_" + canvasSign.getBackgroundColor().getName() : "";
		this.texture = FarmersDelight.id("textures/gui/hanging_signs/canvas" + dyeName + ".png");
	}

	@Override
	protected void extractSignBackground(GuiGraphicsExtractor graphics) {
		graphics.pose().translate(0.0F, -13.0F);
		graphics.pose().scale(MAGIC_BACKGROUND_SCALE, MAGIC_BACKGROUND_SCALE);
		graphics.blit(RenderPipelines.GUI_TEXTURED, this.texture, -8, -8, 0.0F, 0.0F, 16, 16, 16, 16);
	}

	@Override
	protected Vector3fc getSignTextScale() {
		return TEXT_SCALE;
	}
}
