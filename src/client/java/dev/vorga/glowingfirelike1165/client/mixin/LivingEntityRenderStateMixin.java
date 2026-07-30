package dev.vorga.glowingfirelike1165.client.mixin;

import dev.vorga.glowingfirelike1165.client.render.FireOutlineState;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(LivingEntityRenderState.class)
abstract class LivingEntityRenderStateMixin implements FireOutlineState {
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
