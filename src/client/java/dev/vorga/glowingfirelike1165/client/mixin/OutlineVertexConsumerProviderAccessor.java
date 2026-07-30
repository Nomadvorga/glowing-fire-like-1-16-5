package dev.vorga.glowingfirelike1165.client.mixin;

import net.minecraft.client.render.OutlineVertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(OutlineVertexConsumerProvider.class)
public interface OutlineVertexConsumerProviderAccessor {
	@Accessor("parent")
	VertexConsumerProvider.Immediate glowingfirelike1165$getParent();

	@Accessor("plainDrawer")
	VertexConsumerProvider.Immediate glowingfirelike1165$getPlainDrawer();

	@Accessor("red")
	int glowingfirelike1165$getRed();

	@Accessor("green")
	int glowingfirelike1165$getGreen();

	@Accessor("blue")
	int glowingfirelike1165$getBlue();

	@Accessor("alpha")
	int glowingfirelike1165$getAlpha();
}
