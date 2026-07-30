package dev.vorga.glowingfirelike1165.client.render;

import dev.vorga.glowingfirelike1165.client.config.FireOutlineConfig;
import dev.vorga.glowingfirelike1165.client.mixin.OutlineVertexConsumerProviderAccessor;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.OutlineVertexConsumerProvider;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4f;

public final class LegacyFireOverlayRenderer {
	private static final Identifier FIRE_0 = Identifier.of("minecraft", "block/fire_0");
	private static final Identifier FIRE_1 = Identifier.of("minecraft", "block/fire_1");
	private static final float LAYER_DROP = 0.45F;
	private static final float WIDTH_SHRINK = 0.9F;
	private static final float DEPTH_STEP = 0.03F;
	private static final VertexConsumerProvider.Immediate MASK_VERTEX_CONSUMERS =
		VertexConsumerProvider.immediate(new BufferBuilder(1536));
	private static final VertexConsumerProvider.Immediate LATE_FIRE_VERTEX_CONSUMERS =
		VertexConsumerProvider.immediate(new BufferBuilder(1536));

	private LegacyFireOverlayRenderer() {
	}

	public static void renderMask(
		MatrixStack matrices,
		VertexConsumerProvider vertexConsumers,
		Entity entity
	) {
		SpriteAtlasTexture atlas = MinecraftClient.getInstance()
			.getBakedModelManager()
			.getAtlas(SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE);
		Sprite fire0 = atlas.getSprite(FIRE_0);
		Sprite fire1 = atlas.getSprite(FIRE_1);

		matrices.push();

		float scale = entity.getWidth() * 1.4F;
		if (scale <= 0.0F) {
			scale = 1.0F;
		}

		matrices.scale(scale, scale, scale);
		matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(
			-MinecraftClient.getInstance().gameRenderer.getCamera().getYaw()
		));

		float height = entity.getHeight() / scale;
		matrices.translate(0.0F, 0.0F, -0.3F + (float)((int)height) * 0.02F);
		MatrixStack.Entry entry = matrices.peek();

		int red = 255;
		int green = 255;
		int blue = 255;
		int alpha = 255;
		if (vertexConsumers instanceof OutlineVertexConsumerProvider
			&& vertexConsumers instanceof OutlineVertexConsumerProviderAccessor color) {
			red = color.glowingfirelike1165$getRed();
			green = color.glowingfirelike1165$getGreen();
			blue = color.glowingfirelike1165$getBlue();
			alpha = color.glowingfirelike1165$getAlpha();
		}
		if (FireOutlineConfig.hasCustomColor()) {
			red = FireOutlineConfig.getRed();
			green = FireOutlineConfig.getGreen();
			blue = FireOutlineConfig.getBlue();
		}

		VertexConsumer maskVertices = MASK_VERTEX_CONSUMERS.getBuffer(
			GlowingFireRenderLayer.fireGlowMask()
		);
		renderFireMaskStack(entry, maskVertices, fire0, fire1, height, red, green, blue, alpha);
		MASK_VERTEX_CONSUMERS.draw();
		matrices.pop();
	}

	public static void renderLateTexture(MatrixStack matrices, Entity entity) {
		SpriteAtlasTexture atlas = MinecraftClient.getInstance()
			.getBakedModelManager()
			.getAtlas(SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE);
		Sprite fire0 = atlas.getSprite(FIRE_0);
		Sprite fire1 = atlas.getSprite(FIRE_1);

		matrices.push();
		float scale = entity.getWidth() * 1.4F;
		if (scale <= 0.0F) {
			scale = 1.0F;
		}
		matrices.scale(scale, scale, scale);
		matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(
			-MinecraftClient.getInstance().gameRenderer.getCamera().getYaw()
		));

		float height = entity.getHeight() / scale;
		matrices.translate(0.0F, 0.0F, -0.3F + (float)((int)height) * 0.02F);
		VertexConsumer vertices = LATE_FIRE_VERTEX_CONSUMERS.getBuffer(
			GlowingFireRenderLayer.fireTextureLateOverlay()
		);
		renderLateFireStack(matrices.peek(), vertices, fire0, fire1, height);
		LATE_FIRE_VERTEX_CONSUMERS.draw();
		matrices.pop();
	}

	private static int renderFireMaskStack(
		MatrixStack.Entry entry,
		VertexConsumer vertices,
		Sprite fire0,
		Sprite fire1,
		float height,
		int red,
		int green,
		int blue,
		int alpha
	) {
		float halfWidth = 0.5F;
		float y = 0.0F;
		float depth = 0.0F;
		int layerIndex = 0;

		while (height > 0.0F) {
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
			renderMaskLayer(
				entry,
				vertices,
				-halfWidth,
				y,
				depth,
				halfWidth,
				1.4F + y,
				minU,
				maxU,
				minV,
				maxV,
				red,
				green,
				blue,
				alpha
			);

			height -= LAYER_DROP;
			y += LAYER_DROP;
			halfWidth *= WIDTH_SHRINK;
			depth += DEPTH_STEP;
			layerIndex++;
		}
		return layerIndex;
	}

	private static void renderMaskLayer(
		MatrixStack.Entry entry,
		VertexConsumer vertices,
		float minX,
		float minY,
		float z,
		float maxX,
		float maxY,
		float minU,
		float maxU,
		float minV,
		float maxV,
		int red,
		int green,
		int blue,
		int alpha
	) {
		Matrix4f positionMatrix = entry.getPositionMatrix();

		maskVertex(vertices, positionMatrix, maxX, minY, z, maxU, maxV, red, green, blue, alpha);
		maskVertex(vertices, positionMatrix, minX, minY, z, minU, maxV, red, green, blue, alpha);
		maskVertex(vertices, positionMatrix, minX, maxY, z, minU, minV, red, green, blue, alpha);
		maskVertex(vertices, positionMatrix, maxX, maxY, z, maxU, minV, red, green, blue, alpha);
	}

	private static void renderLateFireStack(
		MatrixStack.Entry entry,
		VertexConsumer vertices,
		Sprite fire0,
		Sprite fire1,
		float height
	) {
		float halfWidth = 0.5F;
		float y = 0.0F;
		float depth = 0.0F;
		int layerIndex = 0;

		while (height > 0.0F) {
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

			renderLateLayer(
				entry,
				vertices,
				-halfWidth,
				y,
				depth,
				halfWidth,
				1.4F + y,
				minU,
				maxU,
				minV,
				maxV
			);
			height -= LAYER_DROP;
			y += LAYER_DROP;
			halfWidth *= WIDTH_SHRINK;
			depth += DEPTH_STEP;
			layerIndex++;
		}
	}

	private static void renderLateLayer(
		MatrixStack.Entry entry,
		VertexConsumer vertices,
		float minX,
		float minY,
		float z,
		float maxX,
		float maxY,
		float minU,
		float maxU,
		float minV,
		float maxV
	) {
		Matrix4f positionMatrix = entry.getPositionMatrix();
		lateVertex(vertices, positionMatrix, maxX, minY, z, maxU, maxV);
		lateVertex(vertices, positionMatrix, minX, minY, z, minU, maxV);
		lateVertex(vertices, positionMatrix, minX, maxY, z, minU, minV);
		lateVertex(vertices, positionMatrix, maxX, maxY, z, maxU, minV);
	}

	private static void maskVertex(
		VertexConsumer vertices,
		Matrix4f positionMatrix,
		float x,
		float y,
		float z,
		float u,
		float v,
		int red,
		int green,
		int blue,
		int alpha
	) {
		vertices.vertex(positionMatrix, x, y, z)
			.texture(u, v)
			.color(red, green, blue, alpha)
			.next();
	}

	private static void lateVertex(
		VertexConsumer vertices,
		Matrix4f positionMatrix,
		float x,
		float y,
		float z,
		float u,
		float v
	) {
		vertices.vertex(positionMatrix, x, y, z)
			.color(255, 255, 255, 255)
			.texture(u, v)
			.overlay(OverlayTexture.DEFAULT_UV)
			.light(LightmapTextureManager.MAX_LIGHT_COORDINATE)
			.normal(0.0F, 1.0F, 0.0F)
			.next();
	}
}
