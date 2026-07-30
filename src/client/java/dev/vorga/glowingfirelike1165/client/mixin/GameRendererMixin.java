package dev.vorga.glowingfirelike1165.client.mixin;

import dev.vorga.glowingfirelike1165.client.render.FireOutlineFramebuffer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
abstract class GameRendererMixin {
	@Inject(method = "renderWorld", at = @At("RETURN"))
	private void glowingfirelike1165$compositeFireOutlineAfterHand(RenderTickCounter tickCounter, CallbackInfo ci) {
		FireOutlineFramebuffer.composite(tickCounter.getTickDelta(false));
	}
}
