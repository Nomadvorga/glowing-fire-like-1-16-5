package dev.vorga.glowingfirelike1165.client.mixin;

import dev.vorga.glowingfirelike1165.client.config.FireOutlineConfig;
import dev.vorga.glowingfirelike1165.client.render.GlowingFireRenderLayer;
import dev.vorga.glowingfirelike1165.client.render.LegacyFireOverlayRenderer;
import dev.vorga.glowingfirelike1165.client.render.VanillaOutlineSuppression;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.OutlineVertexConsumerProvider;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderDispatcher.class)
abstract class EntityRenderDispatcherMixin {
	@Inject(method = "render", at = @At("HEAD"))
	private <E extends Entity> void glowingfirelike1165$beginVanillaOutlineSuppression(
		E entity,
		double x,
		double y,
		double z,
		float yaw,
		float tickDelta,
		MatrixStack matrices,
		VertexConsumerProvider vertexConsumers,
		int light,
		CallbackInfo ci
	) {
		if (FireOutlineConfig.shouldHideVanillaOutlineWhenBurning() && entity.doesRenderOnFire()) {
			VanillaOutlineSuppression.begin();
		}
	}

	@Inject(method = "render", at = @At("RETURN"))
	private <E extends Entity> void glowingfirelike1165$endVanillaOutlineSuppression(
		E entity,
		double x,
		double y,
		double z,
		float yaw,
		float tickDelta,
		MatrixStack matrices,
		VertexConsumerProvider vertexConsumers,
		int light,
		CallbackInfo ci
	) {
		if (FireOutlineConfig.shouldHideVanillaOutlineWhenBurning() && entity.doesRenderOnFire()) {
			VanillaOutlineSuppression.end();
		}
	}

	@Inject(method = "renderFire", at = @At("HEAD"))
	private void glowingfirelike1165$renderLegacyStyleFire(
		MatrixStack matrices,
		VertexConsumerProvider vertexConsumers,
		Entity entity,
		CallbackInfo ci
	) {
		if (MinecraftClient.getInstance().hasOutline(entity)) {
			LegacyFireOverlayRenderer.renderMask(matrices, vertexConsumers, entity);
			LegacyFireOverlayRenderer.renderLateTexture(matrices, entity);
		}
	}

	@Redirect(
		method = "renderFire",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/render/VertexConsumerProvider;getBuffer(Lnet/minecraft/client/render/RenderLayer;)Lnet/minecraft/client/render/VertexConsumer;"
		)
	)
	private VertexConsumer glowingfirelike1165$keepVanillaFireOutOfEntityOutline(
		VertexConsumerProvider vertexConsumers,
		RenderLayer layer
	) {
		if (vertexConsumers instanceof OutlineVertexConsumerProvider
			&& vertexConsumers instanceof OutlineVertexConsumerProviderAccessor outlineProvider) {
			return outlineProvider.glowingfirelike1165$getParent()
				.getBuffer(GlowingFireRenderLayer.fireTextureOverEntity());
		}
		return vertexConsumers.getBuffer(layer);
	}
}
