package dev.vorga.glowingfirelike1165.client.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.vorga.glowingfirelike1165.client.render.FireOutlineState;
import dev.vorga.glowingfirelike1165.client.render.LegacyFireOverlayRenderer;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SubmitNodeStorage.class)
abstract class SubmitNodeStorageMixin {
	@Inject(method = "submitFlame", at = @At("HEAD"), cancellable = true)
	private void glowingfirelike1165$submitOutlinedFire(
		PoseStack poseStack,
		EntityRenderState renderState,
		Quaternionf rotation,
		CallbackInfo ci
	) {
		if (!(renderState instanceof FireOutlineState fireOutlineState)
			|| fireOutlineState.glowingfirelike1165$getOriginalOutlineColor() == EntityRenderState.NO_OUTLINE) {
			return;
		}

		LegacyFireOverlayRenderer.submit(
			poseStack,
			(OrderedSubmitNodeCollector)(Object)this,
			renderState,
			rotation
		);
		ci.cancel();
	}
}
