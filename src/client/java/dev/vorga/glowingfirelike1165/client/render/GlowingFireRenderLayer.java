package dev.vorga.glowingfirelike1165.client.render;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderPhase;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;

public final class GlowingFireRenderLayer extends RenderLayer {
	private static final RenderPhase.ShaderProgram FIRE_GLOW_PROGRAM =
		new RenderPhase.ShaderProgram(GlowingFireShaders::fireGlowOutline);
	private static final RenderLayer FIRE_GLOW_MASK = new GlowingFireRenderLayer(
		"glowing_fire_like_1165/fire_glow_mask",
		VertexFormats.POSITION_TEXTURE_COLOR,
		1536,
		GlowingFireRenderLayer::startFireGlowMask,
		GlowingFireRenderLayer::endFireGlowMask
	);
	private static final RenderLayer FIRE_TEXTURE_OVER_ENTITY = new GlowingFireRenderLayer(
		"glowing_fire_like_1165/fire_texture_over_entity",
		VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL,
		1536,
		GlowingFireRenderLayer::startFireTextureOverEntity,
		GlowingFireRenderLayer::endFireTextureOverEntity
	);
	private static final RenderLayer FIRE_TEXTURE_LATE_OVERLAY = new GlowingFireRenderLayer(
		"glowing_fire_like_1165/fire_texture_late_overlay",
		VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL,
		1536,
		GlowingFireRenderLayer::startFireTextureLateOverlay,
		GlowingFireRenderLayer::endFireTextureLateOverlay
	);
	private GlowingFireRenderLayer(
		String name,
		VertexFormat vertexFormat,
		int expectedBufferSize,
		Runnable startAction,
		Runnable endAction
	) {
		super(
			name,
			vertexFormat,
			VertexFormat.DrawMode.QUADS,
			expectedBufferSize,
			false,
			false,
			startAction,
			endAction
		);
	}

	public static RenderLayer fireGlowMask() {
		return FIRE_GLOW_MASK;
	}

	public static RenderLayer fireTextureOverEntity() {
		return FIRE_TEXTURE_OVER_ENTITY;
	}

	public static RenderLayer fireTextureLateOverlay() {
		return FIRE_TEXTURE_LATE_OVERLAY;
	}

	private static void startFireGlowMask() {
		BLOCK_ATLAS_TEXTURE.startDrawing();
		FIRE_GLOW_PROGRAM.startDrawing();
		NO_TRANSPARENCY.startDrawing();
		ALWAYS_DEPTH_TEST.startDrawing();
		DISABLE_CULLING.startDrawing();
		NO_LAYERING.startDrawing();
		FireOutlineFramebuffer.beginWrite();
		DEFAULT_TEXTURING.startDrawing();
		COLOR_MASK.startDrawing();
	}

	private static void endFireGlowMask() {
		COLOR_MASK.endDrawing();
		DEFAULT_TEXTURING.endDrawing();
		FireOutlineFramebuffer.endWrite();
		NO_LAYERING.endDrawing();
		DISABLE_CULLING.endDrawing();
		ALWAYS_DEPTH_TEST.endDrawing();
		NO_TRANSPARENCY.endDrawing();
		FIRE_GLOW_PROGRAM.endDrawing();
		BLOCK_ATLAS_TEXTURE.endDrawing();
	}

	private static void startFireTextureOverEntity() {
		BLOCK_ATLAS_TEXTURE.startDrawing();
		ENTITY_CUTOUT_PROGRAM.startDrawing();
		NO_TRANSPARENCY.startDrawing();
		LEQUAL_DEPTH_TEST.startDrawing();
		DISABLE_CULLING.startDrawing();
		VIEW_OFFSET_Z_LAYERING.startDrawing();
		DEFAULT_TEXTURING.startDrawing();
		ENABLE_LIGHTMAP.startDrawing();
		ENABLE_OVERLAY_COLOR.startDrawing();
		COLOR_MASK.startDrawing();
	}

	private static void endFireTextureOverEntity() {
		COLOR_MASK.endDrawing();
		ENABLE_OVERLAY_COLOR.endDrawing();
		ENABLE_LIGHTMAP.endDrawing();
		DEFAULT_TEXTURING.endDrawing();
		VIEW_OFFSET_Z_LAYERING.endDrawing();
		DISABLE_CULLING.endDrawing();
		LEQUAL_DEPTH_TEST.endDrawing();
		NO_TRANSPARENCY.endDrawing();
		ENTITY_CUTOUT_PROGRAM.endDrawing();
		BLOCK_ATLAS_TEXTURE.endDrawing();
	}

	private static void startFireTextureLateOverlay() {
		BLOCK_ATLAS_TEXTURE.startDrawing();
		ENTITY_CUTOUT_PROGRAM.startDrawing();
		NO_TRANSPARENCY.startDrawing();
		LEQUAL_DEPTH_TEST.startDrawing();
		DISABLE_CULLING.startDrawing();
		VIEW_OFFSET_Z_LAYERING.startDrawing();
		FireOutlineFramebuffer.beginLateFireWrite();
		DEFAULT_TEXTURING.startDrawing();
		ENABLE_LIGHTMAP.startDrawing();
		ENABLE_OVERLAY_COLOR.startDrawing();
		COLOR_MASK.startDrawing();
	}

	private static void endFireTextureLateOverlay() {
		COLOR_MASK.endDrawing();
		ENABLE_OVERLAY_COLOR.endDrawing();
		ENABLE_LIGHTMAP.endDrawing();
		DEFAULT_TEXTURING.endDrawing();
		FireOutlineFramebuffer.endLateFireWrite();
		VIEW_OFFSET_Z_LAYERING.endDrawing();
		DISABLE_CULLING.endDrawing();
		LEQUAL_DEPTH_TEST.endDrawing();
		NO_TRANSPARENCY.endDrawing();
		ENTITY_CUTOUT_PROGRAM.endDrawing();
		BLOCK_ATLAS_TEXTURE.endDrawing();
	}

}
