package dev.vorga.glowingfirelike1165.client.mixin;

import dev.vorga.glowingfirelike1165.client.config.FireOutlineConfig;
import dev.vorga.glowingfirelike1165.client.render.FireOutlineState;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderer.class)
abstract class EntityRendererMixin {
	@Inject(
		method = "extractRenderState(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/client/renderer/entity/state/EntityRenderState;F)V",
		at = @At("TAIL")
	)
	private void glowingfirelike1165$hideBurningEntityOutline(
		Entity entity,
		EntityRenderState renderState,
		float tickDelta,
		CallbackInfo ci
	) {
		int originalOutlineColor = renderState.outlineColor;
		((FireOutlineState)renderState).glowingfirelike1165$setOriginalOutlineColor(originalOutlineColor);

		if (originalOutlineColor != EntityRenderState.NO_OUTLINE
			&& renderState.displayFireAnimation
			&& FireOutlineConfig.shouldHideVanillaOutlineWhenBurning()) {
			renderState.outlineColor = EntityRenderState.NO_OUTLINE;
		}
	}
}
