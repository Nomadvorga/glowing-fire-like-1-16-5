package dev.vorga.glowingfirelike1165.client;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import dev.vorga.glowingfirelike1165.client.config.FireOutlineConfigScreen;

public final class GlowingFireLike1165ModMenu implements ModMenuApi {
	@Override
	public ConfigScreenFactory<?> getModConfigScreenFactory() {
		return FireOutlineConfigScreen::new;
	}
}
