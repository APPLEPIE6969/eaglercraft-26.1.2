package net.minecraft.client.gui.screens;

import com.mojang.blaze3d.vertex.PoseStack;

import net.lax1dude.eaglercraft.v2_6.adapter.EaglerGuiImpl;
import net.lax1dude.eaglercraft.v2_6.internal.teavm.ClientMain;
import net.minecraft.client.gui.components.Button;

/**
 * Jester Client title screen for the Minecraft 26.1.2 browser port.
 */
public class TitleScreen extends Screen {

        /** The name of the world the Singleplayer button creates/loads. */
        public static final String DEFAULT_WORLD_NAME = "New World";

        public TitleScreen() {
                super();
        }

        @Override
        protected void init() {
                int centerX = this.width / 2;
                int panelWidth = Math.max(1, Math.min(440, this.width - 16));
                int panelHeight = Math.max(1, Math.min(220, this.height - 16));
                int panelY = (this.height - panelHeight) / 2;
                int buttonGap = 8;
                int buttonWidth = Math.max(1, Math.min(200, (panelWidth - 32 - buttonGap) / 2));
                int leftX = centerX - buttonWidth - buttonGap / 2;
                int rightX = centerX + buttonGap / 2;
                int firstRowY = panelY + 52;

                this.addMenuButton("Singleplayer", leftX, firstRowY, buttonWidth, button -> {
                        if (this.minecraft != null) {
                                ClientMain.log("[TitleScreen] Singleplayer pressed -> SelectWorldScreen");
                                this.minecraft.setScreen(new SelectWorldScreen(this));
                        }
                });
                this.addMenuButton("Multiplayer", rightX, firstRowY, buttonWidth, button -> {
                        if (this.minecraft != null) {
                                ClientMain.log("[TitleScreen] Multiplayer pressed -> JoinMultiplayerScreen");
                                this.minecraft.setScreen(
                                                new net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen(
                                                                this));
                        }
                });
                this.addMenuButton("Friends", leftX, firstRowY + 24, buttonWidth, button -> {
                        this.openInfo("FRIENDS", "Your Jester friends list will appear here.",
                                        "Account syncing is not connected yet.");
                });
                this.addMenuButton("Sign In", rightX, firstRowY + 24, buttonWidth, button -> {
                        this.openInfo("SIGN IN", "Jester account services are not connected yet.",
                                        "No credentials are collected or stored.");
                });
                this.addMenuButton("Sign Up", leftX, firstRowY + 48, buttonWidth, button -> {
                        this.openInfo("SIGN UP", "Jester account services are not connected yet.",
                                        "No credentials are collected or stored.");
                });
                this.addMenuButton("Options", rightX, firstRowY + 48, buttonWidth, button -> {
                        if (this.minecraft != null) {
                                this.minecraft.setScreen(new net.minecraft.client.gui.screens.options.OptionsScreen(
                                                this, this.minecraft.getOptions(), false));
                        }
                });

                int quitY = panelY + panelHeight - Button.HEIGHT - 8;
                this.addMenuButton("Quit Game", centerX - buttonWidth / 2, quitY, buttonWidth, button -> {
                        ClientMain.log("[TitleScreen] Quit pressed -> reloading page");
                        ClientMain.reloadPage();
                });
        }

        private void addMenuButton(String label, int x, int y, int width, Button.OnPress action) {
                this.addRenderableWidget(new Button(x, y, width, Button.HEIGHT, label, action));
        }

        private void openInfo(String heading, String firstLine, String secondLine) {
                if (this.minecraft != null) {
                        this.minecraft.setScreen(new JesterInfoScreen(heading, firstLine, secondLine, this));
                }
        }

        @Override
        public void render(PoseStack poseStack, int mouseX, int mouseY, float partialTick) {
                int panelWidth = Math.max(1, Math.min(440, this.width - 16));
                int panelHeight = Math.max(1, Math.min(220, this.height - 16));
                int panelX = (this.width - panelWidth) / 2;
                int panelY = (this.height - panelHeight) / 2;
                int centerX = this.width / 2;
                EaglerGuiImpl.fillRect(panelX, panelY, panelWidth, panelHeight, 0xD90C0D16);
                EaglerGuiImpl.fillRect(panelX, panelY, panelWidth, 2, 0xFF9A5BD5);
                EaglerGuiImpl.fillRect(centerX - 56, panelY + 12, 12, 12, 0xFF9A5BD5);
                EaglerGuiImpl.fillRect(centerX - 52, panelY + 8, 4, 4, 0xFFFFC857);
                EaglerGuiImpl.fillRect(centerX - 52, panelY + 24, 4, 4, 0xFFEF6A8A);
                String brand = "JESTER CLIENT";
                EaglerGuiImpl.drawText(brand, centerX - 38, panelY + 14, 0xFFFFFFFF, true);
                String version = "MINECRAFT 26.1.2";
                EaglerGuiImpl.drawText(version, centerX - EaglerGuiImpl.widthOf(version) / 2.0f,
                                panelY + 33, 0xFFB7AFC4, false);
                String tagline = "A custom browser client";
                EaglerGuiImpl.drawText(tagline, centerX - EaglerGuiImpl.widthOf(tagline) / 2.0f,
                                panelY + 43, 0xFF887F98, false);
                super.render(poseStack, mouseX, mouseY, partialTick);
        }

        @Override
        public boolean isPauseScreen() {
                return true;
        }

        /** Keep the sharp panorama visible behind Jester's custom title card. */
        @Override
        public boolean shouldBlurBackground() {
                return false;
        }

        @Override
        public boolean shouldCloseOnEsc() {
                return false;
        }

}
