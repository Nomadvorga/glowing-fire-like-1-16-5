package dev.vorga.glowingfirelike1165.client.render;

import net.minecraft.client.gl.Defines;
import net.minecraft.client.gl.ShaderProgramKey;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;

public final class GlowingFireShaderKeys {
	public static final ShaderProgramKey FIRE_GLOW_OUTLINE = new ShaderProgramKey(
		Identifier.of("glowingfirelike1165", "core/fire_glow_outline"),
		VertexFormats.POSITION_TEXTURE_COLOR,
		Defines.EMPTY
	);

	private GlowingFireShaderKeys() {
	}
}
