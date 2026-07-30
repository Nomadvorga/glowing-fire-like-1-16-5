package dev.vorga.glowingfirelike1165.client.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderPhase;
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
		1536,
		false,
		false,
		FIRE_MASK_PIPELINE,
		RenderLayer.MultiPhaseParameters.builder()
			.texture(RenderPhase.BLOCK_ATLAS_TEXTURE)
			.target(RenderPhase.OUTLINE_TARGET)
			.build(RenderLayer.OutlineMode.IS_OUTLINE)
	);
	private static final RenderLayer FIRE_TEXTURE = RenderLayer.of(
		"glowing_fire_visible_texture",
		1536,
		false,
		false,
		RenderPipelines.ENTITY_CUTOUT,
		RenderLayer.MultiPhaseParameters.builder()
			.texture(new RenderPhase.Texture(SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE, false))
			.lightmap(RenderPhase.ENABLE_LIGHTMAP)
			.overlay(RenderPhase.ENABLE_OVERLAY_COLOR)
			.build(false)
	);

	private GlowingFireRenderLayer() {
	}

	public static RenderLayer fireMask() {
		return FIRE_MASK;
	}

	public static RenderLayer fireTexture() {
		return FIRE_TEXTURE;
	}
}
