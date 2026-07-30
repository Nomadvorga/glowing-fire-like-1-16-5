package dev.vorga.glowingfirelike1165.client.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.util.math.MathHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class FireOutlineConfig {
	private static final Logger LOGGER = LoggerFactory.getLogger("Glowing Fire Like 1.16.5");
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("glowingfirelike1165.json");

	private static boolean customColor;
	private static boolean hideVanillaOutlineWhenBurning;
	private static int red = 255;
	private static int green = 255;
	private static int blue = 255;

	private FireOutlineConfig() {
	}

	public static void load() {
		if (!Files.isRegularFile(PATH)) {
			return;
		}

		try (Reader reader = Files.newBufferedReader(PATH)) {
			JsonObject root = JsonParser.parseReader(reader).getAsJsonObject();
			customColor = getBoolean(root, "customColor", false);
			hideVanillaOutlineWhenBurning = getBoolean(root, "hideVanillaOutlineWhenBurning", false);
			red = getInt(root, "red", 255, 0, 255);
			green = getInt(root, "green", 255, 0, 255);
			blue = getInt(root, "blue", 255, 0, 255);
		} catch (RuntimeException | IOException exception) {
			LOGGER.warn("Could not load fire outline config; keeping 1.16.5 defaults", exception);
		}
	}

	public static void save() {
		JsonObject root = new JsonObject();
		root.addProperty("customColor", customColor);
		root.addProperty("hideVanillaOutlineWhenBurning", hideVanillaOutlineWhenBurning);
		root.addProperty("red", red);
		root.addProperty("green", green);
		root.addProperty("blue", blue);

		try {
			Files.createDirectories(PATH.getParent());
			try (Writer writer = Files.newBufferedWriter(PATH)) {
				GSON.toJson(root, writer);
			}
		} catch (IOException exception) {
			LOGGER.warn("Could not save fire outline config", exception);
		}
	}

	public static boolean hasCustomColor() {
		return customColor;
	}

	public static void setCustomColor(boolean value) {
		customColor = value;
	}

	public static boolean shouldHideVanillaOutlineWhenBurning() {
		return hideVanillaOutlineWhenBurning;
	}

	public static void setHideVanillaOutlineWhenBurning(boolean value) {
		hideVanillaOutlineWhenBurning = value;
	}

	public static int getRed() {
		return red;
	}

	public static void setRed(int value) {
		red = MathHelper.clamp(value, 0, 255);
	}

	public static int getGreen() {
		return green;
	}

	public static void setGreen(int value) {
		green = MathHelper.clamp(value, 0, 255);
	}

	public static int getBlue() {
		return blue;
	}

	public static void setBlue(int value) {
		blue = MathHelper.clamp(value, 0, 255);
	}

	private static boolean getBoolean(JsonObject root, String name, boolean fallback) {
		return root.has(name) ? root.get(name).getAsBoolean() : fallback;
	}

	private static int getInt(JsonObject root, String name, int fallback, int min, int max) {
		return root.has(name) ? MathHelper.clamp(root.get(name).getAsInt(), min, max) : fallback;
	}

}
