package dev.vorga.glowingfirelike1165.client.render;

/**
 * Render-state extension shared by the entity mixins and the fire renderer.
 *
 * This interface intentionally lives outside the mixin package: classes in a
 * configured mixin package are transformation metadata and may not be loaded
 * directly by normal game code.
 */
public interface FireOutlineState {
	int glowingfirelike1165$getOriginalOutlineColor();

	void glowingfirelike1165$setOriginalOutlineColor(int color);
}
