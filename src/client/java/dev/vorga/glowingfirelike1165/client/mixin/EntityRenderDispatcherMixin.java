package dev.vorga.glowingfirelike1165.client.mixin;

import dev.vorga.glowingfirelike1165.client.config.FireOutlineConfig;
import dev.vorga.glowingfirelike1165.client.render.FireOutlineState;
import dev.vorga.glowingfirelike1165.client.render.LegacyFireOverlayRenderer;
import dev.vorga.glowingfirelike1165.client.render.VanillaOutlineSuppression;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderDispatcher.class)
abstract class EntityRenderDispatcherMixin {
	@Inject(
		method = "render(Lnet/minecraft/entity/Entity;DDDFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
		at = @At("HEAD")
	)
	private void glowingfirelike1165$beginVanillaOutlineSuppression(
		Entity entity,
		double x,
		double y,
		double z,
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

	@Inject(
		method = "render(Lnet/minecraft/entity/Entity;DDDFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
		at = @At("RETURN")
	)
	private void glowingfirelike1165$endVanillaOutlineSuppression(
		Entity entity,
		double x,
		double y,
		double z,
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

	@Inject(method = "renderFire", at = @At("HEAD"), cancellable = true)
	private void glowingfirelike1165$renderLegacyStyleFire(
		MatrixStack matrices,
		VertexConsumerProvider vertexConsumers,
		EntityRenderState renderState,
		Quaternionf rotation,
		CallbackInfo ci
	) {
		if (!(renderState instanceof LivingEntityRenderState)
			|| !(renderState instanceof FireOutlineState fireOutlineState)
			|| fireOutlineState.glowingfirelike1165$getOriginalOutlineColor() == 0) {
			return;
		}

		LegacyFireOverlayRenderer.render(matrices, vertexConsumers, renderState, rotation);
		ci.cancel();
	}
}
