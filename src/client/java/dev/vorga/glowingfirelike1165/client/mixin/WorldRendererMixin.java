package dev.vorga.glowingfirelike1165.client.mixin;

import dev.vorga.glowingfirelike1165.client.render.FireOutlineFramebuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.resource.GraphicsResourceAllocator;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4fc;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelRenderer.class)
abstract class WorldRendererMixin {
	private static final Identifier VANILLA_ENTITY_OUTLINE = Identifier.withDefaultNamespace("entity_outline");
	private static final Identifier LEGACY_ENTITY_OUTLINE = Identifier.fromNamespaceAndPath(
		"glowingfirelike1165",
		"legacy_entity_outline"
	);

	@Inject(method = "render", at = @At("HEAD"))
	private void glowingfirelike1165$beginFireOutline(
		GraphicsResourceAllocator allocator,
		DeltaTracker tickCounter,
		boolean renderBlockOutline,
		CameraRenderState camera,
		Matrix4fc positionMatrix,
		GpuBufferSlice fogBuffer,
		Vector4f fogColor,
		boolean renderSky,
		CallbackInfo ci
	) {
		FireOutlineFramebuffer.beginFrame();
	}

	@ModifyArg(
		method = "render",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/renderer/ShaderManager;getPostChain(Lnet/minecraft/resources/Identifier;Ljava/util/Set;)Lnet/minecraft/client/renderer/PostChain;"
		),
		index = 0
	)
	private Identifier glowingfirelike1165$useLegacyEntityOutline(Identifier effect) {
		return VANILLA_ENTITY_OUTLINE.equals(effect) ? LEGACY_ENTITY_OUTLINE : effect;
	}

}
