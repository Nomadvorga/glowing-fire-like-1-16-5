package dev.vorga.glowingfirelike1165.client.mixin;

import dev.vorga.glowingfirelike1165.client.render.FireOutlineFramebuffer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
abstract class WorldRendererMixin {
	@Inject(method = "render", at = @At("HEAD"))
	private void glowingfirelike1165$beginFireOutline(
		MatrixStack matrices,
		float tickDelta,
		long limitTime,
		boolean renderBlockOutline,
		Camera camera,
		GameRenderer gameRenderer,
		LightmapTextureManager lightmapTextureManager,
		Matrix4f projectionMatrix,
		CallbackInfo ci
	) {
		FireOutlineFramebuffer.beginFrame();
	}

	@ModifyArg(
		method = "loadEntityOutlinePostProcessor",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/gl/PostEffectProcessor;<init>(Lnet/minecraft/client/texture/TextureManager;Lnet/minecraft/resource/ResourceManager;Lnet/minecraft/client/gl/Framebuffer;Lnet/minecraft/util/Identifier;)V"
		),
		index = 3
	)
	private Identifier glowingfirelike1165$useLegacyEntityOutline(Identifier effect) {
		return Identifier.of("glowingfirelike1165", "shaders/post/legacy_entity_outline.json");
	}
}
