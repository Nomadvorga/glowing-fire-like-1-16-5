package dev.vorga.glowingfirelike1165.client.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.OutputTarget;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.util.Identifier;

public final class GlowingFireRenderLayer {
	private static final RenderPipeline FIRE_MASK_PIPELINE = RenderPipelines.register(
		RenderPipeline.builder(RenderPipelines.RENDERTYPE_OUTLINE_SNIPPET)
			.withLocation(Identifier.of("glowingfirelike1165", "pipeline/fire_glow_outline"))
			.withFragmentShader(Identifier.of("glowingfirelike1165", "core/fire_glow_outline"))
			.withCull(false)
			.build()
	);
	private static final RenderLayer FIRE_MASK = RenderLayer.of(
		"glowing_fire_outline_mask",
		RenderSetup.builder(FIRE_MASK_PIPELINE)
			.texture("Sampler0", SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE)
			.outputTarget(OutputTarget.OUTLINE_TARGET)
			.expectedBufferSize(1536)
			.build()
	);

	private GlowingFireRenderLayer() {
	}

	public static RenderLayer fireMask() {
		return FIRE_MASK;
	}
}
