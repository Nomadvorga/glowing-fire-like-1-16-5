package dev.vorga.glowingfirelike1165.client.mixin;

import dev.vorga.glowingfirelike1165.client.config.FireOutlineConfig;
import dev.vorga.glowingfirelike1165.client.render.FireOutlineState;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
abstract class LivingEntityRendererMixin {
	@Inject(
		method = "updateRenderState(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;F)V",
		at = @At("TAIL")
	)
	private void glowingfirelike1165$hideBurningEntityOutline(
		LivingEntity entity,
		LivingEntityRenderState renderState,
		float tickDelta,
		CallbackInfo ci
	) {
		int originalOutlineColor = renderState.hasOutline
			? 0xFF000000 | entity.getTeamColorValue()
			: 0;
		((FireOutlineState)renderState).glowingfirelike1165$setOriginalOutlineColor(originalOutlineColor);

		if (originalOutlineColor != 0
			&& renderState.onFire
			&& FireOutlineConfig.shouldHideVanillaOutlineWhenBurning()) {
			renderState.hasOutline = false;
		}
	}
}
