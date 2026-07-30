package dev.vorga.glowingfirelike1165.client.mixin;

import dev.vorga.glowingfirelike1165.client.render.GlowingFireRenderLayer;
import dev.vorga.glowingfirelike1165.client.render.VanillaOutlineSuppression;
import net.minecraft.client.render.OutlineVertexConsumerProvider;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(OutlineVertexConsumerProvider.class)
abstract class OutlineVertexConsumerProviderMixin {
	@Shadow
	@Final
	private VertexConsumerProvider.Immediate parent;

	@Inject(method = "getBuffer", at = @At("HEAD"), cancellable = true)
	private void glowingfirelike1165$skipBurningEntityOutline(
		RenderLayer layer,
		CallbackInfoReturnable<VertexConsumer> cir
	) {
		if (VanillaOutlineSuppression.isActive()) {
			cir.setReturnValue(this.parent.getBuffer(layer));
		}
	}

	@Inject(method = "draw", at = @At("RETURN"))
	private void glowingfirelike1165$drawFireMaskAfterEntityMask(CallbackInfo ci) {
		GlowingFireRenderLayer.flushDeferredFireGlowMask();
	}
}
