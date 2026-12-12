package net.minecraft.client.gui.screens.options;

import com.mojang.blaze3d.vertex.PoseStack;

import net.lax1dude.eaglercraft.v2_6.adapter.EaglerGuiImpl;
import net.minecraft.client.EaglerMods;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;

/** In-game settings screen for the browser-client mod suite. */
public class ModsScreen extends Screen {

        private static final int GRID_WIDTH = 308;
        private static final int BUTTON_WIDTH = 150;
        private static final int ROW_GAP = 4;

        private final Screen lastScreen;

        public ModsScreen(Screen lastScreen) {
                this.lastScreen = lastScreen;
        }

        @Override
        protected void init() {
                EaglerMods mods = this.minecraft.getMods();
                int gridX = this.width / 2 - GRID_WIDTH / 2;
                int rowY = 30;

                addToggle(gridX, rowY, "Armor HUD", mods.isArmorHudEnabled(),
                                mods::toggleArmorHud);
                addToggle(gridX + BUTTON_WIDTH + 8, rowY, "Totem Counter",
                                mods.isTotemCounterEnabled(), mods::toggleTotemCounter);

                addToggle(gridX, rowY + (Button.HEIGHT + ROW_GAP), "Low Shield",
                                mods.isLowShieldWarningEnabled(),
                                mods::toggleLowShieldWarning);
                addToggle(gridX + BUTTON_WIDTH + 8,
                                rowY + (Button.HEIGHT + ROW_GAP), "Fire Indicator",
                                mods.isFireIndicatorEnabled(), mods::toggleFireIndicator);

                addToggle(gridX, rowY + 2 * (Button.HEIGHT + ROW_GAP),
                                "Small Items", mods.isSmallItemsEnabled(),
                                mods::toggleSmallItems);
                addToggle(gridX + BUTTON_WIDTH + 8,
                                rowY + 2 * (Button.HEIGHT + ROW_GAP),
                                "Compass", mods.isCompassEnabled(), mods::toggleCompass);

                addToggle(gridX, rowY + 3 * (Button.HEIGHT + ROW_GAP),
                                "FPS", mods.isFpsEnabled(), mods::toggleFps);
                addToggle(gridX + BUTTON_WIDTH + 8,
                                rowY + 3 * (Button.HEIGHT + ROW_GAP),
                                "Potion Effects", mods.isPotionEffectsEnabled(),
                                mods::togglePotionEffects);

                addToggle(gridX, rowY + 4 * (Button.HEIGHT + ROW_GAP),
                                "Coordinates", mods.isCoordinatesEnabled(),
                                mods::toggleCoordinates);
                addToggle(gridX + BUTTON_WIDTH + 8,
                                rowY + 4 * (Button.HEIGHT + ROW_GAP),
                                "Freecam", mods.isFreecamEnabled(), mods::toggleFreecam);

                addToggle(gridX, rowY + 5 * (Button.HEIGHT + ROW_GAP),
                                "Auto Totem", mods.isAutoTotemEnabled(),
                                mods::toggleAutoTotem);

                this.addRenderableWidget(new Button(gridX + BUTTON_WIDTH + 8,
                                rowY + 5 * (Button.HEIGHT + ROW_GAP), BUTTON_WIDTH,
                                Button.HEIGHT, "Item Scale "
                                                + Math.round(mods.getItemScale() * 100.0F) + "%",
                                button -> {
                                        mods.cycleItemScale();
                                        button.setMessage("Item Scale "
                                                        + Math.round(mods.getItemScale() * 100.0F) + "%");
                                }));

                this.addRenderableWidget(new Button(gridX,
                                rowY + 6 * (Button.HEIGHT + ROW_GAP), BUTTON_WIDTH,
                                Button.HEIGHT, "Reach " + mods.getReachDistance(),
                                button -> {
                                        mods.cycleReachDistance();
                                        button.setMessage("Reach " + mods.getReachDistance());
                                }));

                int doneY = this.height - 33 + 6;
                this.addRenderableWidget(new Button(this.width / 2 - 100, doneY,
                                200, Button.HEIGHT, "Done", button -> this.onClose()));
        }

        private void addToggle(int x, int y, String label, boolean enabled,
                        Runnable toggle) {
                Button button = new Button(x, y, BUTTON_WIDTH, Button.HEIGHT,
                                label + ": " + (enabled ? "ON" : "OFF"),
                                b -> {
                                        toggle.run();
                                        b.setMessage(label + ": "
                                                        + (enabledState(label) ? "ON" : "OFF"));
                                });
                this.addRenderableWidget(button);
        }

        private boolean enabledState(String label) {
                EaglerMods mods = this.minecraft.getMods();
                if ("Armor HUD".equals(label)) return mods.isArmorHudEnabled();
                if ("Totem Counter".equals(label)) return mods.isTotemCounterEnabled();
                if ("Low Shield".equals(label)) return mods.isLowShieldWarningEnabled();
                if ("Fire Indicator".equals(label)) return mods.isFireIndicatorEnabled();
                if ("Small Items".equals(label)) return mods.isSmallItemsEnabled();
                if ("Compass".equals(label)) return mods.isCompassEnabled();
                if ("FPS".equals(label)) return mods.isFpsEnabled();
                if ("Potion Effects".equals(label)) return mods.isPotionEffectsEnabled();
                if ("Coordinates".equals(label)) return mods.isCoordinatesEnabled();
                if ("Freecam".equals(label)) return mods.isFreecamEnabled();
                if ("Auto Totem".equals(label)) return mods.isAutoTotemEnabled();
                return false;
        }

        @Override
        public void render(PoseStack poseStack, int mouseX, int mouseY,
                        float partialTick) {
                EaglerGuiImpl.drawSpriteTiled("gui/menu_background",
                                0, 0, this.width, this.height, 0, 0, 32);
                String title = "Eaglercraft Mods";
                float width = EaglerGuiImpl.widthOf(title);
                EaglerGuiImpl.drawText(title,
                                this.width / 2.0F - width / 2.0F, 8.0F,
                                0xFFFFFFFF, true);
                super.render(poseStack, mouseX, mouseY, partialTick);
        }

        @Override
        public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
                if (keyCode == 1 && this.shouldCloseOnEsc()) {
                        this.onClose();
                        return true;
                }
                return super.keyPressed(keyCode, scanCode, modifiers);
        }

        @Override
        public void onClose() {
                if (this.minecraft != null) {
                        this.minecraft.setScreen(this.lastScreen);
                }
        }
}
