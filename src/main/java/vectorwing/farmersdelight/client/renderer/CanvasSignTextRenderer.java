package vectorwing.farmersdelight.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.state.SignRenderState;
import net.minecraft.util.ARGB;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.entity.SignText;

import java.util.List;

/**
 * Canvas Signs use baked block models like any other sign, but their text is brighter than vanilla when not glowing.
 */
final class CanvasSignTextRenderer
{
	private static final int BLACK_TEXT_OUTLINE_COLOR = -988212;
	private static final float GLOWING_OUTLINE_BRIGHTNESS = 0.4F;
	private static final float TEXT_BRIGHTNESS = 0.6F;

	private CanvasSignTextRenderer() {
	}

	static void submit(SignRenderState state, Font font, PoseStack poseStack, SubmitNodeCollector submitNodeCollector) {
		if (state.frontText != null) {
			poseStack.pushPose();
			poseStack.mulPose(state.transformations.frontText());
			submitText(state, state.frontText, font, poseStack, submitNodeCollector);
			poseStack.popPose();
		}
		if (state.backText != null) {
			poseStack.pushPose();
			poseStack.mulPose(state.transformations.backText());
			submitText(state, state.backText, font, poseStack, submitNodeCollector);
			poseStack.popPose();
		}
	}

	private static void submitText(SignRenderState state, SignText text, Font font, PoseStack poseStack, SubmitNodeCollector submitNodeCollector) {
		FormattedCharSequence[] lines = text.getRenderMessages(state.isTextFilteringEnabled, (input) -> {
			List<FormattedCharSequence> components = font.split(input, state.maxTextLineWidth);
			return components.isEmpty() ? FormattedCharSequence.EMPTY : components.getFirst();
		});

		int dyeColor = text.getColor().getTextColor();
		boolean isBlack = dyeColor == DyeColor.BLACK.getTextColor();
		int textColor;
		int outlineColor = 0;
		int light;
		if (text.hasGlowingText()) {
			textColor = dyeColor;
			light = LightCoordsUtil.FULL_BRIGHT;
			if (isBlack || state.drawOutline) {
				outlineColor = isBlack ? BLACK_TEXT_OUTLINE_COLOR : ARGB.scaleRGB(dyeColor, GLOWING_OUTLINE_BRIGHTNESS);
			}
		} else {
			textColor = ARGB.scaleRGB(dyeColor, TEXT_BRIGHTNESS);
			light = state.lightCoords;
		}

		int midpoint = 4 * state.textLineHeight / 2;
		for (int i = 0; i < lines.length; ++i) {
			float x = (float) (-font.width(lines[i]) / 2);
			submitNodeCollector.submitText(poseStack, x, i * state.textLineHeight - midpoint, lines[i], false, Font.DisplayMode.POLYGON_OFFSET, light, textColor, 0, outlineColor);
		}
	}
}
