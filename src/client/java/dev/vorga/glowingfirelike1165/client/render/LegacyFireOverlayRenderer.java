package dev.vorga.glowingfirelike1165.client.render;

import dev.vorga.glowingfirelike1165.client.config.FireOutlineConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.joml.Quaternionf;

public final class LegacyFireOverlayRenderer {
	private static final Identifier BLOCK_ATLAS = Identifier.ofVanilla("blocks");
	private static final Identifier FIRE_0 = Identifier.ofVanilla("block/fire_0");
	private static final Identifier FIRE_1 = Identifier.ofVanilla("block/fire_1");
	private static final float LAYER_DROP = 0.45F;
	private static final float WIDTH_SHRINK = 0.9F;
	private static final float DEPTH_STEP = -0.03F;

	private LegacyFireOverlayRenderer() {
	}

	public static void submit(
		MatrixStack matrices,
		OrderedRenderCommandQueue queue,
		EntityRenderState renderState,
		Quaternionf rotation
	) {
		SpriteAtlasTexture atlas = MinecraftClient.getInstance()
			.getAtlasManager()
			.getAtlasTexture(BLOCK_ATLAS);
		Sprite fire0 = atlas.getSprite(FIRE_0);
		Sprite fire1 = atlas.getSprite(FIRE_1);

		float scale = renderState.width * 1.4F;
		if (scale <= 0.0F) {
			scale = 1.0F;
		}

		matrices.push();
		matrices.scale(scale, scale, scale);
		matrices.multiply(rotation);

		float height = renderState.height / scale;
		matrices.translate(0.0F, 0.0F, 0.3F - (float)((int)height) * 0.02F);

		int outlineColor = FireOutlineConfig.hasCustomColor()
			? 0xFF000000
				| FireOutlineConfig.getRed() << 16
				| FireOutlineConfig.getGreen() << 8
				| FireOutlineConfig.getBlue()
			: ((FireOutlineState)renderState).glowingfirelike1165$getOriginalOutlineColor();

		queue.submitCustom(
			matrices,
			GlowingFireRenderLayer.fireMask(),
			(entry, vertices) -> renderFireStack(entry, vertices, fire0, fire1, height, outlineColor, true)
		);
		queue.submitCustom(
			matrices,
			RenderLayers.entityCutout(SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE),
			(entry, vertices) -> renderFireStack(entry, vertices, fire0, fire1, height, 0xFFFFFFFF, false)
		);
		matrices.pop();
	}

	private static void renderFireStack(
		MatrixStack.Entry entry,
		VertexConsumer vertices,
		Sprite fire0,
		Sprite fire1,
		float remainingHeight,
		int color,
		boolean mask
	) {
		float halfWidth = 0.5F;
		float y = 0.0F;
		float depth = 0.0F;
		int layerIndex = 0;

		while (remainingHeight > 0.0F) {
			Sprite sprite = (layerIndex & 1) == 0 ? fire0 : fire1;
			float minU = sprite.getMinU();
			float maxU = sprite.getMaxU();
			float minV = sprite.getMinV();
			float maxV = sprite.getMaxV();
			if (((layerIndex / 2) & 1) == 0) {
				float swap = maxU;
				maxU = minU;
				minU = swap;
			}

			vertex(entry, vertices, -halfWidth, y, depth, maxU, maxV, color, mask);
			vertex(entry, vertices, halfWidth, y, depth, minU, maxV, color, mask);
			vertex(entry, vertices, halfWidth, 1.4F + y, depth, minU, minV, color, mask);
			vertex(entry, vertices, -halfWidth, 1.4F + y, depth, maxU, minV, color, mask);

			remainingHeight -= LAYER_DROP;
			y += LAYER_DROP;
			halfWidth *= WIDTH_SHRINK;
			depth += DEPTH_STEP;
			layerIndex++;
		}
	}

	private static void vertex(
		MatrixStack.Entry entry,
		VertexConsumer vertices,
		float x,
		float y,
		float z,
		float u,
		float v,
		int color,
		boolean mask
	) {
		vertices.vertex(entry, x, y, z).texture(u, v).color(color);
		if (!mask) {
			vertices.overlay(OverlayTexture.DEFAULT_UV)
				.light(LightmapTextureManager.MAX_LIGHT_COORDINATE)
				.normal(entry, 0.0F, 1.0F, 0.0F);
		}
	}
}
