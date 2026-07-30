package dev.vorga.glowingfirelike1165.client.render;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.vorga.glowingfirelike1165.client.mixin.FramebufferInvoker;
import java.io.IOException;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.PostEffectProcessor;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class FireOutlineFramebuffer {
	private static final Logger LOGGER = LoggerFactory.getLogger("Glowing Fire Like 1.16.5");
	private static final Identifier EFFECT = Identifier.of(
		"glowingfirelike1165",
		"shaders/post/legacy_fire_outline.json"
	);

	private static Framebuffer maskFramebuffer;
	private static SimpleFramebuffer lateFireFramebuffer;
	private static PostEffectProcessor processor;
	private static ResourceManager resources;
	private static boolean maskWritten;
	private static boolean lateFireWritten;
	private static boolean lateFirePrepared;

	private FireOutlineFramebuffer() {
	}

	public static void reload(ResourceManager resourceManager) {
		if (processor != null) {
			processor.close();
		}
		processor = null;
		maskFramebuffer = null;
		if (lateFireFramebuffer != null) {
			lateFireFramebuffer.delete();
			lateFireFramebuffer = null;
		}
		resources = resourceManager;
	}

	public static void beginFrame() {
		maskWritten = false;
		lateFireWritten = false;
		lateFirePrepared = false;
		Framebuffer framebuffer = ensureFramebuffer();
		if (framebuffer == null) {
			return;
		}

		framebuffer.setClearColor(0.0F, 0.0F, 0.0F, 0.0F);
		framebuffer.clear(MinecraftClient.IS_SYSTEM_MAC);
		MinecraftClient.getInstance().getFramebuffer().beginWrite(true);
	}

	public static void beginWrite() {
		Framebuffer framebuffer = ensureFramebuffer();
		if (framebuffer != null) {
			maskWritten = true;
			framebuffer.beginWrite(true);
		}
	}

	public static void endWrite() {
		MinecraftClient.getInstance().getFramebuffer().beginWrite(true);
	}

	public static void beginLateFireWrite() {
		MinecraftClient client = MinecraftClient.getInstance();
		SimpleFramebuffer framebuffer = ensureLateFireFramebuffer();
		if (framebuffer == null) {
			return;
		}

		if (!lateFirePrepared) {
			framebuffer.setClearColor(0.0F, 0.0F, 0.0F, 0.0F);
			framebuffer.clear(MinecraftClient.IS_SYSTEM_MAC);
			framebuffer.copyDepthFrom(client.getFramebuffer());
			lateFirePrepared = true;
		}
		lateFireWritten = true;
		framebuffer.beginWrite(true);
	}

	public static void endLateFireWrite() {
		MinecraftClient.getInstance().getFramebuffer().beginWrite(true);
	}

	public static void composite(float tickDelta) {
		MinecraftClient client = MinecraftClient.getInstance();
		if (!maskWritten && !lateFireWritten) {
			return;
		}

		Framebuffer outlinedFire = null;
		if (maskWritten && maskFramebuffer != null && processor != null) {
			processor.render(tickDelta);
			outlinedFire = processor.getSecondaryTarget("final");
		}

		if (lateFireWritten && lateFireFramebuffer != null) {
			draw(client, lateFireFramebuffer);
		}
		if (outlinedFire != null) {
			draw(client, outlinedFire);
		}
		RenderSystem.disableBlend();
		RenderSystem.defaultBlendFunc();
	}

	private static void draw(MinecraftClient client, Framebuffer framebuffer) {
		client.getFramebuffer().beginWrite(true);
		enableAlphaBlend();
		((FramebufferInvoker)framebuffer).glowingfirelike1165$drawInternal(
			client.getWindow().getFramebufferWidth(),
			client.getWindow().getFramebufferHeight(),
			false
		);
	}

	private static void enableAlphaBlend() {
		RenderSystem.enableBlend();
		RenderSystem.blendFuncSeparate(
			GlStateManager.SrcFactor.SRC_ALPHA,
			GlStateManager.DstFactor.ONE_MINUS_SRC_ALPHA,
			GlStateManager.SrcFactor.ZERO,
			GlStateManager.DstFactor.ONE
		);
	}

	private static Framebuffer ensureFramebuffer() {
		MinecraftClient client = MinecraftClient.getInstance();
		int width = client.getWindow().getFramebufferWidth();
		int height = client.getWindow().getFramebufferHeight();
		if (width <= 0 || height <= 0) {
			return null;
		}

		PostEffectProcessor currentProcessor = ensureProcessor();
		if (currentProcessor == null) {
			return null;
		}
		if (maskFramebuffer == null
			|| maskFramebuffer.textureWidth != width
			|| maskFramebuffer.textureHeight != height) {
			currentProcessor.setupDimensions(width, height);
			maskFramebuffer = currentProcessor.getSecondaryTarget("final");
			if (maskFramebuffer != null) {
				maskFramebuffer.setClearColor(0.0F, 0.0F, 0.0F, 0.0F);
			}
		}
		return maskFramebuffer;
	}

	private static SimpleFramebuffer ensureLateFireFramebuffer() {
		MinecraftClient client = MinecraftClient.getInstance();
		int width = client.getWindow().getFramebufferWidth();
		int height = client.getWindow().getFramebufferHeight();
		if (width <= 0 || height <= 0) {
			return null;
		}

		if (lateFireFramebuffer == null) {
			lateFireFramebuffer = new SimpleFramebuffer(width, height, true, MinecraftClient.IS_SYSTEM_MAC);
			lateFireFramebuffer.setClearColor(0.0F, 0.0F, 0.0F, 0.0F);
		} else if (lateFireFramebuffer.textureWidth != width || lateFireFramebuffer.textureHeight != height) {
			lateFireFramebuffer.resize(width, height, MinecraftClient.IS_SYSTEM_MAC);
		}
		return lateFireFramebuffer;
	}

	private static PostEffectProcessor ensureProcessor() {
		if (processor != null) {
			return processor;
		}
		if (resources == null) {
			return null;
		}

		MinecraftClient client = MinecraftClient.getInstance();
		try {
			processor = new PostEffectProcessor(
				client.getTextureManager(),
				resources,
				client.getFramebuffer(),
				EFFECT
			);
			processor.setupDimensions(
				client.getWindow().getFramebufferWidth(),
				client.getWindow().getFramebufferHeight()
			);
			maskFramebuffer = processor.getSecondaryTarget("final");
		} catch (IOException | RuntimeException exception) {
			LOGGER.error("Could not load the legacy fire outline post effect", exception);
			processor = null;
			maskFramebuffer = null;
		}
		return processor;
	}
}
