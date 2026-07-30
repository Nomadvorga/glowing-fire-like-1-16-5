package dev.vorga.glowingfirelike1165.client.config;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class FireOutlineConfigScreen extends Screen {
	private final Screen parent;
	private Button colorModeButton;
	private Button vanillaOutlineButton;
	private ColorSlider redSlider;
	private ColorSlider greenSlider;
	private ColorSlider blueSlider;

	public FireOutlineConfigScreen(Screen parent) {
		super(Component.literal("Glowing Fire Like 1.16.5"));
		this.parent = parent;
	}

	@Override
	protected void init() {
		int centerX = this.width / 2;
		int top = this.height / 2 - 75;

		this.colorModeButton = this.addRenderableWidget(Button.builder(Component.empty(), button -> {
			FireOutlineConfig.setCustomColor(!FireOutlineConfig.hasCustomColor());
			this.refreshColorControls();
		}).bounds(centerX - 100, top, 200, 20).build());

		this.redSlider = this.addRenderableWidget(new ColorSlider(centerX - 100, top + 24, "Красный", FireOutlineConfig.getRed()) {
			@Override
			protected void setColor(int color) {
				FireOutlineConfig.setRed(color);
			}
		});
		this.greenSlider = this.addRenderableWidget(new ColorSlider(centerX - 100, top + 48, "Зелёный", FireOutlineConfig.getGreen()) {
			@Override
			protected void setColor(int color) {
				FireOutlineConfig.setGreen(color);
			}
		});
		this.blueSlider = this.addRenderableWidget(new ColorSlider(centerX - 100, top + 72, "Синий", FireOutlineConfig.getBlue()) {
			@Override
			protected void setColor(int color) {
				FireOutlineConfig.setBlue(color);
			}
		});
		this.vanillaOutlineButton = this.addRenderableWidget(Button.builder(Component.empty(), button -> {
			FireOutlineConfig.setHideVanillaOutlineWhenBurning(
				!FireOutlineConfig.shouldHideVanillaOutlineWhenBurning()
			);
			this.refreshColorControls();
		}).bounds(centerX - 100, top + 96, 200, 20).build());
		this.addRenderableWidget(Button.builder(Component.literal("Готово"), button -> this.onClose())
			.bounds(centerX - 100, top + 126, 200, 20)
			.build());
		this.refreshColorControls();
	}

	@Override
	public void onClose() {
		FireOutlineConfig.save();
		this.minecraft.setScreenAndShow(this.parent);
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float deltaTicks) {
		graphics.centeredText(this.font, this.title, this.width / 2, this.height / 2 - 105, 0xFFFFFFFF);
		graphics.centeredText(
			this.font,
			Component.literal("По умолчанию используется точный профиль 1.16.5"),
			this.width / 2,
			this.height / 2 - 91,
			0xFFA0A0A0
		);
		int previewColor = 0xFF000000
			| FireOutlineConfig.getRed() << 16
			| FireOutlineConfig.getGreen() << 8
			| FireOutlineConfig.getBlue();
		graphics.fill(this.width / 2 + 106, this.height / 2 - 73, this.width / 2 + 124, this.height / 2 - 57, previewColor);
		super.extractRenderState(graphics, mouseX, mouseY, deltaTicks);
	}

	private void refreshColorControls() {
		boolean custom = FireOutlineConfig.hasCustomColor();
		this.colorModeButton.setMessage(Component.literal(custom ? "Цвет: свой" : "Цвет: как у сущности"));
		this.redSlider.active = custom;
		this.greenSlider.active = custom;
		this.blueSlider.active = custom;
		this.vanillaOutlineButton.setMessage(Component.literal(
			FireOutlineConfig.shouldHideVanillaOutlineWhenBurning()
				? "Контур сущности при горении: скрыт"
				: "Контур сущности при горении: виден"
		));
	}

	private abstract static class ColorSlider extends AbstractSliderButton {
		private final String label;

		private ColorSlider(int x, int y, String label, int color) {
			super(x, y, 200, 20, Component.empty(), color / 255.0D);
			this.label = label;
			this.updateMessage();
		}

		@Override
		protected void updateMessage() {
			this.setMessage(Component.literal(this.label + ": " + Math.round(this.value * 255.0D)));
		}

		@Override
		protected void applyValue() {
			this.setColor((int)Math.round(this.value * 255.0D));
			this.updateMessage();
		}

		protected abstract void setColor(int color);
	}

}
