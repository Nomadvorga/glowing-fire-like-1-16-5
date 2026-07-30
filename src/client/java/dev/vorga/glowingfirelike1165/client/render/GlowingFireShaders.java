package dev.vorga.glowingfirelike1165.client.render;

import net.fabricmc.fabric.api.client.rendering.v1.CoreShaderRegistrationCallback;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;

public final class GlowingFireShaders {
	private static ShaderProgram fireGlowOutline;

	private GlowingFireShaders() {
	}

	public static void register() {
		CoreShaderRegistrationCallback.EVENT.register(context -> context.register(
			Identifier.of("glowingfirelike1165", "fire_glow_outline"),
			VertexFormats.POSITION_TEXTURE_COLOR,
			program -> fireGlowOutline = program
		));
	}

	public static ShaderProgram fireGlowOutline() {
		return fireGlowOutline;
	}
}
