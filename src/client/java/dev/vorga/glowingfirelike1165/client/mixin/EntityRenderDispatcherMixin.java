package dev.vorga.glowingfirelike1165.client.mixin;

import dev.vorga.glowingfirelike1165.client.config.FireOutlineConfig;
import dev.vorga.glowingfirelike1165.client.render.LegacyFireOverlayRenderer;
import dev.vorga.glowingfirelike1165.client.render.VanillaOutlineSuppression;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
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

	@Inject(method = "renderFire", at = @At("HEAD"), cancellable = true)
	private void glowingfirelike1165$renderLegacyStyleFire(
		MatrixStack matrices,
		VertexConsumerProvider vertexConsumers,
		Entity entity,
		Quaternionf rotation,
		CallbackInfo ci
	) {
		if (!MinecraftClient.getInstance().hasOutline(entity)) {
			return;
		}

		LegacyFireOverlayRenderer.render(matrices, vertexConsumers, entity, rotation);
		ci.cancel();
	}
}
