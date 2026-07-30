package dev.vorga.glowingfirelike1165.client.render;

import dev.vorga.glowingfirelike1165.client.config.FireOutlineConfig;
import dev.vorga.glowingfirelike1165.client.mixin.OutlineVertexConsumerProviderAccessor;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.OutlineVertexConsumerProvider;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.model.ModelBaker;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Quaternionf;

public final class LegacyFireOverlayRenderer {
	private static final float LAYER_DROP = 0.45F;
	private static final float WIDTH_SHRINK = 0.9F;
	private static final float DEPTH_STEP = -0.03F;

	private LegacyFireOverlayRenderer() {
	}

	public static void render(
		MatrixStack matrices,
		VertexConsumerProvider vertexConsumers,
		EntityRenderState renderState,
		Quaternionf rotation
	) {
		Sprite fire0 = ModelBaker.FIRE_0.getSprite();
		Sprite fire1 = ModelBaker.FIRE_1.getSprite();
		float scale = renderState.width * 1.4F;
		if (scale <= 0.0F) {
			scale = 1.0F;
		}

		matrices.push();
		matrices.scale(scale, scale, scale);
		matrices.multiply(rotation);
		float height = renderState.height / scale;
		matrices.translate(0.0F, 0.0F, 0.3F - (float)((int)height) * 0.02F);
		MatrixStack.Entry entry = matrices.peek();

		int originalOutlineColor = ((FireOutlineState)renderState).glowingfirelike1165$getOriginalOutlineColor();
		int red = originalOutlineColor >> 16 & 255;
		int green = originalOutlineColor >> 8 & 255;
		int blue = originalOutlineColor & 255;
		int alpha = 255;

		if (vertexConsumers instanceof OutlineVertexConsumerProvider
			&& vertexConsumers instanceof OutlineVertexConsumerProviderAccessor outline) {
			if (FireOutlineConfig.hasCustomColor()) {
				red = FireOutlineConfig.getRed();
				green = FireOutlineConfig.getGreen();
				blue = FireOutlineConfig.getBlue();
			}
			VertexConsumer mask = outline.glowingfirelike1165$getPlainDrawer()
				.getBuffer(GlowingFireRenderLayer.fireMask());
			renderFireStack(entry, mask, fire0, fire1, height, red, green, blue, alpha, true);
		}

		VertexConsumer visible = vertexConsumers.getBuffer(GlowingFireRenderLayer.fireTexture());
		renderFireStack(entry, visible, fire0, fire1, height, 255, 255, 255, 255, false);
		matrices.pop();
	}

	private static void renderFireStack(
		MatrixStack.Entry entry,
		VertexConsumer vertices,
		Sprite fire0,
		Sprite fire1,
		float remainingHeight,
		int red,
		int green,
		int blue,
		int alpha,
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

			vertex(entry, vertices, -halfWidth, y, depth, maxU, maxV, red, green, blue, alpha, mask);
			vertex(entry, vertices, halfWidth, y, depth, minU, maxV, red, green, blue, alpha, mask);
			vertex(entry, vertices, halfWidth, 1.4F + y, depth, minU, minV, red, green, blue, alpha, mask);
			vertex(entry, vertices, -halfWidth, 1.4F + y, depth, maxU, minV, red, green, blue, alpha, mask);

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
		int red,
		int green,
		int blue,
		int alpha,
		boolean mask
	) {
		vertices.vertex(entry, x, y, z).color(red, green, blue, alpha).texture(u, v);
		if (!mask) {
			vertices.overlay(OverlayTexture.DEFAULT_UV)
				.light(LightmapTextureManager.MAX_LIGHT_COORDINATE)
				.normal(entry, 0.0F, 1.0F, 0.0F);
		}
	}
}
