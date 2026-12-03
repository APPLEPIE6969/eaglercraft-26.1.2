package net.minecraft.client.gui.screens;

import com.mojang.blaze3d.vertex.PoseStack;

import net.lax1dude.eaglercraft.v2_6.adapter.EaglerGuiImpl;
import net.minecraft.client.gui.components.Button;

/**
 * Branded placeholder for Jester features that need an account service.
 * It intentionally does not collect or persist credentials.
 */
public class JesterInfoScreen extends Screen {

        private final String heading;
        private final String firstLine;
        private final String secondLine;
        private final Screen lastScreen;

        public JesterInfoScreen(String heading, String firstLine, String secondLine, Screen lastScreen) {
                this.heading = heading;
                this.firstLine = firstLine;
                this.secondLine = secondLine;
                this.lastScreen = lastScreen;
        }

        @Override
        protected void init() {
                int panelHeight = Math.max(1, Math.min(150, this.height - 24));
                int panelY = (this.height - panelHeight) / 2;
                this.addRenderableWidget(new Button(this.width / 2 - 100, panelY + panelHeight - 28, 200,
                                Button.HEIGHT, "Back", button -> this.onClose()));
        }

        @Override
        public void render(PoseStack poseStack, int mouseX, int mouseY, float partialTick) {
                int panelWidth = Math.max(1, Math.min(420, this.width - 24));
                int panelHeight = Math.max(1, Math.min(150, this.height - 24));
                int panelX = (this.width - panelWidth) / 2;
                int panelY = (this.height - panelHeight) / 2;
                EaglerGuiImpl.fillRect(panelX, panelY, panelWidth, panelHeight, 0xE10C0D16);
                EaglerGuiImpl.fillRect(panelX, panelY, panelWidth, 2, 0xFF9A5BD5);
                int headingWidth = EaglerGuiImpl.widthOf(this.heading);
                EaglerGuiImpl.drawText(this.heading, this.width / 2 - headingWidth / 2.0f,
                                panelY + 22, 0xFFFFFFFF, true);
                int firstWidth = EaglerGuiImpl.widthOf(this.firstLine);
                EaglerGuiImpl.drawText(this.firstLine, this.width / 2 - firstWidth / 2.0f,
                                panelY + 52, 0xFFCBC4D7, false);
                int secondWidth = EaglerGuiImpl.widthOf(this.secondLine);
                EaglerGuiImpl.drawText(this.secondLine, this.width / 2 - secondWidth / 2.0f,
                                panelY + 68, 0xFF91889F, false);
                super.render(poseStack, mouseX, mouseY, partialTick);
        }

        @Override
        public void onClose() {
                if (this.minecraft != null) {
                        this.minecraft.setScreen(this.lastScreen);
                }
        }

        @Override
        public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
                if (keyCode == 1) {
                        this.onClose();
                        return true;
                }
                return super.keyPressed(keyCode, scanCode, modifiers);
        }
}
