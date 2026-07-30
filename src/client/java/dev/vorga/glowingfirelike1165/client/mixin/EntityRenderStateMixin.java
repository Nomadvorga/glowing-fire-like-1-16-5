package dev.vorga.glowingfirelike1165.client.mixin;

import dev.vorga.glowingfirelike1165.client.render.FireOutlineState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(EntityRenderState.class)
abstract class EntityRenderStateMixin implements FireOutlineState {
	@Unique
	private int glowingfirelike1165$originalOutlineColor;

	@Override
	public int glowingfirelike1165$getOriginalOutlineColor() {
		return this.glowingfirelike1165$originalOutlineColor;
	}

	@Override
	public void glowingfirelike1165$setOriginalOutlineColor(int color) {
		this.glowingfirelike1165$originalOutlineColor = color;
	}
}
