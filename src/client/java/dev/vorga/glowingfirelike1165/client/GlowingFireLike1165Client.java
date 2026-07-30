package dev.vorga.glowingfirelike1165.client;

import dev.vorga.glowingfirelike1165.client.config.FireOutlineConfig;
import dev.vorga.glowingfirelike1165.client.render.FireOutlineFramebuffer;
import dev.vorga.glowingfirelike1165.client.render.GlowingFireShaders;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourceType;
import net.minecraft.util.Identifier;

public final class GlowingFireLike1165Client implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		FireOutlineConfig.load();
		GlowingFireOnlinePresence.start();
		GlowingFireShaders.register();
		ResourceManagerHelper.get(ResourceType.CLIENT_RESOURCES).registerReloadListener(
			new SimpleSynchronousResourceReloadListener() {
				@Override
				public Identifier getFabricId() {
					return Identifier.of("glowingfirelike1165", "fire_outline");
				}

				@Override
				public void reload(ResourceManager manager) {
					FireOutlineFramebuffer.reload(manager);
				}
			}
		);
	}
}
