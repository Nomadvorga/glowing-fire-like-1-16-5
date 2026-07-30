package dev.vorga.glowingfirelike1165.client.render;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.resource.GraphicsResourceAllocator;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.resources.Identifier;
import org.joml.Vector4f;

public final class FireOutlineFramebuffer {
	private static final Identifier EFFECT = Identifier.fromNamespaceAndPath(
		"glowingfirelike1165",
		"legacy_fire_outline"
	);
	private static final Vector4f TRANSPARENT = new Vector4f(0.0F);

	private static TextureTarget maskTarget;
	private static boolean maskWritten;

	private FireOutlineFramebuffer() {
	}

	public static void beginFrame() {
		maskWritten = false;
		RenderTarget target = getRenderTarget();
		if (target != null) {
			CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
			encoder.clearColorTexture(target.getColorTexture(), TRANSPARENT);
			encoder.submit();
		}
	}

	public static void markMaskWritten() {
		maskWritten = true;
	}

	public static RenderTarget getRenderTarget() {
		Minecraft minecraft = Minecraft.getInstance();
		RenderTarget mainTarget = minecraft.gameRenderer.mainRenderTarget();
		if (mainTarget == null) {
			return null;
		}

		int width = mainTarget.width;
		int height = mainTarget.height;
		if (width <= 0 || height <= 0) {
			return null;
		}

		if (maskTarget == null) {
			maskTarget = new TextureTarget(
				"Glowing Fire Outline",
				width,
				height,
				false,
				GpuFormat.RGBA8_UNORM
			);
		} else if (maskTarget.width != width || maskTarget.height != height) {
			maskTarget.resize(width, height);
		}
		return maskTarget;
	}

	public static void composite(GraphicsResourceAllocator allocator) {
		Minecraft minecraft = Minecraft.getInstance();
		if (!maskWritten || maskTarget == null || minecraft.player == null) {
			return;
		}

		PostChain postChain = minecraft.getShaderManager()
			.getPostChain(EFFECT, Set.of(PostChain.MAIN_TARGET_ID));
		if (postChain != null) {
			postChain.process(maskTarget, allocator);
			RenderTarget mainTarget = minecraft.gameRenderer.mainRenderTarget();
			maskTarget.blitAndBlendToTexture(
				mainTarget.getColorTextureView(),
				mainTarget.getDepthTextureView()
			);
		}
	}

	public static void close() {
		if (maskTarget != null) {
			maskTarget.destroyBuffers();
			maskTarget = null;
		}
		maskWritten = false;
	}
}
