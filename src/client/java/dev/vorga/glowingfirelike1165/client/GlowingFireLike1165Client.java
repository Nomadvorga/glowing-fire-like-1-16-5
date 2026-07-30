package dev.vorga.glowingfirelike1165.client;

import dev.vorga.glowingfirelike1165.client.config.FireOutlineConfig;
import dev.vorga.glowingfirelike1165.client.render.FireOutlineFramebuffer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;

public final class GlowingFireLike1165Client implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		FireOutlineConfig.load();
		GlowingFireOnlinePresence.start();
		ClientLifecycleEvents.CLIENT_STOPPING.register(client -> FireOutlineFramebuffer.close());
	}
}
