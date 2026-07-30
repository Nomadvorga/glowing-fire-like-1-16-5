package dev.vorga.glowingfirelike1165.client.mixin;

import net.minecraft.client.render.WorldRenderer;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(WorldRenderer.class)
abstract class WorldRendererMixin {
	private static final Identifier VANILLA_ENTITY_OUTLINE = Identifier.ofVanilla("entity_outline");
	private static final Identifier LEGACY_ENTITY_OUTLINE = Identifier.of("glowingfirelike1165", "legacy_entity_outline");

	@ModifyArg(
		method = "render",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/gl/ShaderLoader;loadPostEffect(Lnet/minecraft/util/Identifier;Ljava/util/Set;)Lnet/minecraft/client/gl/PostEffectProcessor;"
		),
		index = 0
	)
	private Identifier glowingfirelike1165$useLegacyEntityOutline(Identifier effect) {
		return VANILLA_ENTITY_OUTLINE.equals(effect) ? LEGACY_ENTITY_OUTLINE : effect;
	}

}
