package dev.vorga.glowingfirelike1165.client;

import dev.vorga.glowingfirelike1165.client.config.FireOutlineConfig;
import net.fabricmc.api.ClientModInitializer;

public final class GlowingFireLike1165Client implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		FireOutlineConfig.load();
		GlowingFireOnlinePresence.start();
	}
}
