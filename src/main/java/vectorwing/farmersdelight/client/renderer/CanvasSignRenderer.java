package vectorwing.farmersdelight.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.StandingSignRenderer;
import net.minecraft.client.renderer.blockentity.state.StandingSignRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;

public class CanvasSignRenderer extends StandingSignRenderer
{
	private final Font font;

	public CanvasSignRenderer(BlockEntityRendererProvider.Context context) {
		super(context);
		this.font = context.font();
	}

	@Override
	public void submit(StandingSignRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
		CanvasSignTextRenderer.submit(state, this.font, poseStack, submitNodeCollector);
	}
}
