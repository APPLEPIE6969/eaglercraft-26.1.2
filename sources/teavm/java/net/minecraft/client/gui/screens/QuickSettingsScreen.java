package net.minecraft.client.gui.screens;

import com.mojang.blaze3d.vertex.PoseStack;

import net.lax1dude.eaglercraft.v2_6.adapter.EaglerGuiImpl;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Options;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.options.AccessibilityOptionsScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;

/**
 * In-game quick access to ordinary visual and accessibility settings.
 * Open or close it with Right Shift.
 */
public class QuickSettingsScreen extends Screen {

        private final Options options;

        public QuickSettingsScreen(Options options) {
                this.options = options;
        }

        @Override
        protected void init() {
                int centerX = this.width / 2;
                int top = this.height / 2 - 42;
                this.addRenderableWidget(new Button(centerX - 88, top, 80, Button.HEIGHT,
                                "Decrease FOV", button -> this.changeFov(-5)));
                this.addRenderableWidget(new Button(centerX + 8, top, 80, Button.HEIGHT,
                                "Increase FOV", button -> this.changeFov(5)));
                this.addRenderableWidget(new Button(centerX - 88, top + 28, 176,
                                Button.HEIGHT, "Accessibility...", button -> {
                                        if (this.minecraft != null) {
                                                this.minecraft.setScreen(
                                                                new AccessibilityOptionsScreen(this, this.options));
                                        }
                                }));
                this.addRenderableWidget(new Button(centerX - 88, top + 52, 176,
                                Button.HEIGHT, "Options...", button -> {
                                        if (this.minecraft != null) {
                                                this.minecraft.setScreen(new OptionsScreen(
                                                                this, this.options, false));
                                        }
                                }));
                this.addRenderableWidget(new Button(centerX - 88, top + 76, 176,
                                Button.HEIGHT, "Back to Game", button -> this.onClose()));
        }

        private void changeFov(int delta) {
                this.options.setFov(this.options.getFov() + delta);
                this.options.save();
        }

        @Override
        public void render(PoseStack poseStack, int mouseX, int mouseY, float partialTick) {
                EaglerGuiImpl.fillRect(0, 0, this.width, this.height, 0x80000000);
                String title = "Quick Settings";
                EaglerGuiImpl.drawText(title,
                                this.width / 2 - EaglerGuiImpl.widthOf(title) / 2.0f,
                                this.height / 2 - 66, 0xFFFFFFFF, true);
                String fov = "Field of View: " + this.options.getFov();
                EaglerGuiImpl.drawText(fov,
                                this.width / 2 - EaglerGuiImpl.widthOf(fov) / 2.0f,
                                this.height / 2 - 17, 0xFFFFFFFF, true);
                super.render(poseStack, mouseX, mouseY, partialTick);
        }

        @Override
        public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
                if (keyCode == KeyMapping.SCAN_RSHIFT || keyCode == KeyMapping.SCAN_ESCAPE) {
                        this.onClose();
                        return true;
                }
                return super.keyPressed(keyCode, scanCode, modifiers);
        }

        @Override
        public boolean isPauseScreen() {
                return true;
        }
}
