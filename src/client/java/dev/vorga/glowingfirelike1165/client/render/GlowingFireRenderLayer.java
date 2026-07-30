package dev.vorga.glowingfirelike1165.client.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.OutputTarget;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.Identifier;

public final class GlowingFireRenderLayer {
	private static final RenderPipeline FIRE_MASK_PIPELINE = RenderPipelines.register(
		RenderPipeline.builder(RenderPipelines.OUTLINE_SNIPPET)
			.withLocation(Identifier.fromNamespaceAndPath("glowingfirelike1165", "pipeline/fire_glow_outline"))
			.withFragmentShader(Identifier.fromNamespaceAndPath("glowingfirelike1165", "core/fire_glow_outline"))
			.withCull(false)
			.build()
	);
	private static final OutputTarget FIRE_MASK_TARGET = new OutputTarget(
		"glowing_fire_outline",
		FireOutlineFramebuffer::getRenderTarget
	);
	private static final RenderType FIRE_MASK = RenderType.create(
		"glowing_fire_outline_mask",
		RenderSetup.builder(FIRE_MASK_PIPELINE)
			.withTexture("Sampler0", TextureAtlas.LOCATION_BLOCKS)
			.setOutputTarget(FIRE_MASK_TARGET)
			.createRenderSetup()
	);

	private GlowingFireRenderLayer() {
	}

	public static RenderType fireMask() {
		return FIRE_MASK;
	}
}
