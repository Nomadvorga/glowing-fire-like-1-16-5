package dev.vorga.glowingfirelike1165.client.render;

public final class VanillaOutlineSuppression {
	private static int depth;

	private VanillaOutlineSuppression() {
	}

	public static void begin() {
		depth++;
	}

	public static void end() {
		if (depth > 0) {
			depth--;
		}
	}

	public static boolean isActive() {
		return depth > 0;
	}
}
