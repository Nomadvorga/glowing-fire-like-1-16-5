package dev.vorga.glowingfirelike1165.client.config;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.text.Text;

public final class FireOutlineConfigScreen extends Screen {
	private final Screen parent;
	private ButtonWidget colorModeButton;
	private ButtonWidget vanillaOutlineButton;
	private ColorSlider redSlider;
	private ColorSlider greenSlider;
	private ColorSlider blueSlider;

	public FireOutlineConfigScreen(Screen parent) {
		super(Text.literal("Glowing Fire Like 1.16.5"));
		this.parent = parent;
	}

	@Override
	protected void init() {
		int centerX = this.width / 2;
		int top = this.height / 2 - 75;

		this.colorModeButton = this.addDrawableChild(ButtonWidget.builder(Text.empty(), button -> {
			FireOutlineConfig.setCustomColor(!FireOutlineConfig.hasCustomColor());
			this.refreshColorControls();
		}).dimensions(centerX - 100, top, 200, 20).build());

		this.redSlider = this.addDrawableChild(new ColorSlider(centerX - 100, top + 24, "Красный", FireOutlineConfig.getRed()) {
			@Override
			protected void setColor(int color) {
				FireOutlineConfig.setRed(color);
			}
		});
		this.greenSlider = this.addDrawableChild(new ColorSlider(centerX - 100, top + 48, "Зелёный", FireOutlineConfig.getGreen()) {
			@Override
			protected void setColor(int color) {
				FireOutlineConfig.setGreen(color);
			}
		});
		this.blueSlider = this.addDrawableChild(new ColorSlider(centerX - 100, top + 72, "Синий", FireOutlineConfig.getBlue()) {
			@Override
			protected void setColor(int color) {
				FireOutlineConfig.setBlue(color);
			}
		});
		this.vanillaOutlineButton = this.addDrawableChild(ButtonWidget.builder(Text.empty(), button -> {
			FireOutlineConfig.setHideVanillaOutlineWhenBurning(
				!FireOutlineConfig.shouldHideVanillaOutlineWhenBurning()
			);
			this.refreshColorControls();
		}).dimensions(centerX - 100, top + 96, 200, 20).build());
		this.addDrawableChild(ButtonWidget.builder(Text.literal("Готово"), button -> this.close())
			.dimensions(centerX - 100, top + 126, 200, 20)
			.build());
		this.refreshColorControls();
	}

	@Override
	public void close() {
		FireOutlineConfig.save();
		this.client.setScreen(this.parent);
	}

	@Override
	public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
		this.renderBackground(context);
		context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, this.height / 2 - 105, 0xFFFFFF);
		context.drawCenteredTextWithShadow(
			this.textRenderer,
			Text.literal("По умолчанию используется точный профиль 1.16.5"),
			this.width / 2,
			this.height / 2 - 91,
			0xA0A0A0
		);
		int previewColor = 0xFF000000
			| FireOutlineConfig.getRed() << 16
			| FireOutlineConfig.getGreen() << 8
			| FireOutlineConfig.getBlue();
		context.fill(this.width / 2 + 106, this.height / 2 - 73, this.width / 2 + 124, this.height / 2 - 57, previewColor);
		super.render(context, mouseX, mouseY, deltaTicks);
	}

	private void refreshColorControls() {
		boolean custom = FireOutlineConfig.hasCustomColor();
		this.colorModeButton.setMessage(Text.literal(custom ? "Цвет: свой" : "Цвет: как у сущности"));
		this.redSlider.active = custom;
		this.greenSlider.active = custom;
		this.blueSlider.active = custom;
		this.vanillaOutlineButton.setMessage(Text.literal(
			FireOutlineConfig.shouldHideVanillaOutlineWhenBurning()
				? "Контур сущности при горении: скрыт"
				: "Контур сущности при горении: виден"
		));
	}

	private abstract static class ColorSlider extends SliderWidget {
		private final String label;

		private ColorSlider(int x, int y, String label, int color) {
			super(x, y, 200, 20, Text.empty(), color / 255.0D);
			this.label = label;
			this.updateMessage();
		}

		@Override
		protected void updateMessage() {
			this.setMessage(Text.literal(this.label + ": " + Math.round(this.value * 255.0D)));
		}

		@Override
		protected void applyValue() {
			this.setColor((int)Math.round(this.value * 255.0D));
			this.updateMessage();
		}

		protected abstract void setColor(int color);
	}

}
