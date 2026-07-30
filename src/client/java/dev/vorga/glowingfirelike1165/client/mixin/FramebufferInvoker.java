package dev.vorga.glowingfirelike1165.client.mixin;

import net.minecraft.client.gl.Framebuffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Framebuffer.class)
public interface FramebufferInvoker {
	@Invoker("drawInternal")
	void glowingfirelike1165$drawInternal(int width, int height, boolean disableBlend);
}
