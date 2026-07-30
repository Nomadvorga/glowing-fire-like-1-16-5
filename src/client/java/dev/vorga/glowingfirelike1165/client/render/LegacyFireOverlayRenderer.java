package dev.vorga.glowingfirelike1165.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.vorga.glowingfirelike1165.client.config.FireOutlineConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.data.AtlasIds;
import net.minecraft.resources.Identifier;
import org.joml.Quaternionf;

public final class LegacyFireOverlayRenderer {
	private static final Identifier FIRE_0 = Identifier.withDefaultNamespace("block/fire_0");
	private static final Identifier FIRE_1 = Identifier.withDefaultNamespace("block/fire_1");
	private static final float LAYER_DROP = 0.45F;
	private static final float WIDTH_SHRINK = 0.9F;
	private static final float DEPTH_STEP = -0.03F;

	private LegacyFireOverlayRenderer() {
	}

	public static void submit(
		PoseStack poseStack,
		OrderedSubmitNodeCollector collector,
		EntityRenderState renderState,
		Quaternionf rotation
	) {
		TextureAtlas atlas = Minecraft.getInstance()
			.getAtlasManager()
			.getAtlasOrThrow(AtlasIds.BLOCKS);
		TextureAtlasSprite fire0 = atlas.getSprite(FIRE_0);
		TextureAtlasSprite fire1 = atlas.getSprite(FIRE_1);

		float scale = renderState.boundingBoxWidth * 1.4F;
		if (scale <= 0.0F) {
			scale = 1.0F;
		}

		poseStack.pushPose();
		poseStack.scale(scale, scale, scale);
		poseStack.mulPose(rotation);

		float height = renderState.boundingBoxHeight / scale;
		poseStack.translate(0.0F, 0.0F, 0.3F - (float)((int)height) * 0.02F);

		int outlineColor = FireOutlineConfig.hasCustomColor()
			? 0xFF000000
				| FireOutlineConfig.getRed() << 16
				| FireOutlineConfig.getGreen() << 8
				| FireOutlineConfig.getBlue()
			: ((FireOutlineState)renderState).glowingfirelike1165$getOriginalOutlineColor();

		FireOutlineFramebuffer.markMaskWritten();
		collector.submitCustomGeometry(
			poseStack,
			GlowingFireRenderLayer.fireMask(),
			(pose, vertices) -> renderFireStack(pose, vertices, fire0, fire1, height, outlineColor, true)
		);
		collector.submitCustomGeometry(
			poseStack,
			RenderTypes.entityCutout(TextureAtlas.LOCATION_BLOCKS, false),
			(pose, vertices) -> renderFireStack(pose, vertices, fire0, fire1, height, 0xFFFFFFFF, false)
		);
		poseStack.popPose();
	}

	private static void renderFireStack(
		PoseStack.Pose pose,
		VertexConsumer vertices,
		TextureAtlasSprite fire0,
		TextureAtlasSprite fire1,
		float remainingHeight,
		int color,
		boolean mask
	) {
		float halfWidth = 0.5F;
		float y = 0.0F;
		float depth = 0.0F;
		int layerIndex = 0;

		while (remainingHeight > 0.0F) {
			TextureAtlasSprite sprite = (layerIndex & 1) == 0 ? fire0 : fire1;
			float minU = sprite.getU0();
			float maxU = sprite.getU1();
			float minV = sprite.getV0();
			float maxV = sprite.getV1();
			if (((layerIndex / 2) & 1) == 0) {
				float swap = maxU;
				maxU = minU;
				minU = swap;
			}

			vertex(pose, vertices, -halfWidth, y, depth, maxU, maxV, color, mask);
			vertex(pose, vertices, halfWidth, y, depth, minU, maxV, color, mask);
			vertex(pose, vertices, halfWidth, 1.4F + y, depth, minU, minV, color, mask);
			vertex(pose, vertices, -halfWidth, 1.4F + y, depth, maxU, minV, color, mask);

			remainingHeight -= LAYER_DROP;
			y += LAYER_DROP;
			halfWidth *= WIDTH_SHRINK;
			depth += DEPTH_STEP;
			layerIndex++;
		}
	}

	private static void vertex(
		PoseStack.Pose pose,
		VertexConsumer vertices,
		float x,
		float y,
		float z,
		float u,
		float v,
		int color,
		boolean mask
	) {
		vertices.addVertex(pose, x, y, z).setUv(u, v).setColor(color);
		if (!mask) {
			vertices.setOverlay(OverlayTexture.NO_OVERLAY)
				.setLight(0x00F000F0)
				.setNormal(pose, 0.0F, 1.0F, 0.0F);
		}
	}
}
