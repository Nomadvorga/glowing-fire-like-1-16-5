package dev.vorga.glowingfirelike1165.client.mixin;

import dev.vorga.glowingfirelike1165.client.render.FireOutlineState;
import dev.vorga.glowingfirelike1165.client.render.LegacyFireOverlayRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.command.OrderedRenderCommandQueueImpl;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(OrderedRenderCommandQueueImpl.class)
abstract class OrderedRenderCommandQueueMixin {
	@Inject(method = "submitFire", at = @At("HEAD"), cancellable = true)
	private void glowingfirelike1165$submitOutlinedFire(
		MatrixStack matrices,
		EntityRenderState renderState,
		Quaternionf rotation,
		CallbackInfo ci
	) {
		if (!(renderState instanceof FireOutlineState fireOutlineState)
			|| fireOutlineState.glowingfirelike1165$getOriginalOutlineColor() == EntityRenderState.NO_OUTLINE) {
			return;
		}

		LegacyFireOverlayRenderer.submit(
			matrices,
			(OrderedRenderCommandQueue)(Object)this,
			renderState,
			rotation
		);
		ci.cancel();
	}
}
