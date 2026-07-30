package dev.vorga.glowingfirelike1165.client;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

final class GlowingFireOnlinePresence {
	private static final ScheduledExecutorService EXECUTOR =
		Executors.newSingleThreadScheduledExecutor(task -> {
			Thread thread = new Thread(task, "Glowing Fire Online");
			thread.setDaemon(true);
			return thread;
		});
	private static final HttpClient HTTP = HttpClient.newBuilder()
		.connectTimeout(Duration.ofSeconds(5))
		.executor(EXECUTOR)
		.build();
	private static final AtomicBoolean STARTED = new AtomicBoolean();
	private static final String CLIENT_ID = loadClientId();
	private static final URI ENDPOINT = URI.create(
		System.getProperty("glowingfire.online.api", "https://phazeclient.ru")
			.replaceAll("/+$", "") + "/api/glowing-fire/heartbeat"
	);

	private GlowingFireOnlinePresence() {
	}

	static void start() {
		if (!STARTED.compareAndSet(false, true)) return;
		EXECUTOR.execute(GlowingFireOnlinePresence::heartbeat);
		EXECUTOR.scheduleAtFixedRate(
			GlowingFireOnlinePresence::heartbeat,
			30, 30, TimeUnit.MINUTES
		);
	}

	private static void heartbeat() {
		try {
			MinecraftClient client = MinecraftClient.getInstance();
			String username = client.getSession() == null
				? null
				: client.getSession().getUsername();
			String modVersion = FabricLoader.getInstance()
				.getModContainer("glowingfirelike1165")
				.map(container -> container.getMetadata().getVersion().getFriendlyString())
				.orElse(null);
			String gameVersion = FabricLoader.getInstance()
				.getModContainer("minecraft")
				.map(container -> container.getMetadata().getVersion().getFriendlyString())
				.orElse(null);
			String body = "{"
				+ "\"clientId\":" + json(CLIENT_ID) + ","
				+ "\"username\":" + json(username) + ","
				+ "\"modVersion\":" + json(modVersion) + ","
				+ "\"gameVersion\":" + json(gameVersion)
				+ "}";
			HttpRequest request = HttpRequest.newBuilder(ENDPOINT)
				.timeout(Duration.ofSeconds(8))
				.header("Content-Type", "application/json")
				.header("User-Agent", "GlowingFireLike1165/" + (modVersion == null ? "unknown" : modVersion))
				.POST(HttpRequest.BodyPublishers.ofString(body, StandardCharsets.UTF_8))
				.build();
			HTTP.sendAsync(request, HttpResponse.BodyHandlers.discarding())
				.exceptionally(ignored -> null);
		} catch (Throwable ignored) {
			// Presence is optional and must never affect game startup/rendering.
		}
	}

	private static String loadClientId() {
		try {
			Path file = FabricLoader.getInstance().getConfigDir()
				.resolve("glowingfirelike1165")
				.resolve("presence-id.txt");
			if (Files.isRegularFile(file)) {
				String existing = Files.readString(file).trim();
				UUID.fromString(existing);
				return existing.toLowerCase();
			}
			Files.createDirectories(file.getParent());
			String created = UUID.randomUUID().toString();
			Files.writeString(file, created, StandardCharsets.UTF_8);
			return created;
		} catch (Exception ignored) {
			return UUID.randomUUID().toString();
		}
	}

	private static String json(String value) {
		if (value == null) return "null";
		String escaped = value
			.replace("\\", "\\\\")
			.replace("\"", "\\\"")
			.replace("\r", "\\r")
			.replace("\n", "\\n");
		return "\"" + escaped + "\"";
	}
}
