package dev.vorga.glowingfirelike1165.client.mixin;

import dev.vorga.glowingfirelike1165.client.render.FireOutlineFramebuffer;
import com.mojang.blaze3d.resource.CrossFrameResourcePool;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
abstract class GameRendererMixin {
	@Shadow
	@Final
	private CrossFrameResourcePool resourcePool;

	@Inject(method = "renderLevel", at = @At("RETURN"))
	private void glowingfirelike1165$compositeFireOutlineAfterHand(DeltaTracker deltaTracker, CallbackInfo ci) {
		FireOutlineFramebuffer.composite(this.resourcePool);
	}
}
