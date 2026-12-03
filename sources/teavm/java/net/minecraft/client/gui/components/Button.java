package net.minecraft.client.gui.components;

import com.mojang.blaze3d.vertex.PoseStack;

import net.lax1dude.eaglercraft.v2_6.adapter.EaglerFont;
import net.lax1dude.eaglercraft.v2_6.adapter.EaglerGuiImpl;

/**
 * EaglerCraft 26.1.2 browser override for the MC {@code Button}.
 *
 * <p>Uses the Jester Client dark-violet button theme and fires
 * {@link OnPress} when left-clicked. Rendering goes through
 * {@link EaglerGuiImpl}'s batched 2D pipeline.</p>
 *
 * <p>Vanilla button dimensions and interaction semantics are retained;
 * only the visual treatment is customized.</p>
 */
public class Button extends AbstractWidget {

        /** Vanilla small button width (GUI pixels). */
        public static final int SMALL_WIDTH = 120;

        /** Vanilla default button width (GUI pixels). */
        public static final int DEFAULT_WIDTH = 150;

        /** Vanilla big button width (GUI pixels). */
        public static final int BIG_WIDTH = 200;

        /** Vanilla button height (GUI pixels). */
        public static final int HEIGHT = 20;

        /** Vanilla default spacing between stacked widgets. */
        public static final int DEFAULT_SPACING = 8;

        /** Vanilla widget sprite border, retained for compatibility. */
        public static final int SPRITE_BORDER = 3;

        /** Press callback, mirroring MC's Button.OnPress. */
        public interface OnPress {
                void onPress(Button button);
        }

        /** Mutable so CycleButton can rewrite the label when cycling. */
        protected String message;
        private final OnPress onPress;

        /**
         * Optional icon sprite (e.g. "icon/language") drawn centered over
         * the panel, the way vanilla's SpriteIconButton does.
         */
        private String iconSprite = null;

        private static final int COLOR_BODY = 0xFF171520;
        private static final int COLOR_BODY_HOVER = 0xFF292238;
        private static final int COLOR_BODY_DISABLED = 0xFF17171D;
        private static final int COLOR_BORDER = 0xFF473858;
        private static final int COLOR_BORDER_HOVER = 0xFFB36BDF;
        private static final int COLOR_ACCENT = 0xFF9A5BD5;
        private static final int COLOR_TEXT = 0xFFFFFFFF;
        private static final int COLOR_TEXT_DISABLED = 0xFFA0A0A0;

        public Button(int x, int y, int width, int height, String message, OnPress onPress) {
                super(x, y, width, height);
                this.message = message != null ? message : "";
                this.onPress = onPress;
        }

        /**
         * Convenience factory for a vanilla-sized button.
         */
        public static Button builder(String message, OnPress onPress) {
                return new Button(0, 0, BIG_WIDTH, HEIGHT, message, onPress);
        }

        /**
         * Sets a centered icon sprite drawn over the panel (vanilla
         * SpriteIconButton / CommonButtons.language behavior).
         */
        public Button setIcon(String spriteName) {
                this.iconSprite = spriteName;
                return this;
        }

        @Override
        public void render(PoseStack poseStack, int mouseX, int mouseY, float partialTick) {
                if (!visible) return;
                this.hovered = active && isInside(mouseX, mouseY);

                renderJesterPanel();

                if (iconSprite != null) {
                        // Centered 1:1 blit (vanilla CenteredIcon: (w - iw) / 2)
                        int iw = Math.min(15, width);
                        int ih = Math.min(15, height);
                        EaglerGuiImpl.drawSprite(iconSprite,
                                x + (width - iw) / 2.0f, y + (height - ih) / 2.0f, iw, ih);
                }

                if (message.isEmpty()) {
                        return;
                }
                // Centered label with shadow (vanilla centers vertically in the 20px cell)
                int textWidth = EaglerGuiImpl.widthOf(message);
                float tx = x + (width - textWidth) / 2.0f;
                float ty = y + (height - EaglerFont.GLYPH_HEIGHT) / 2.0f;
                EaglerGuiImpl.drawText(message, tx, ty,
                        active ? COLOR_TEXT : COLOR_TEXT_DISABLED, true);
        }

        /**
         * Draws the client-specific panel without relying on loaded sprites.
         * fallback for the frames before the PNGs finish loading.
         */
        private void renderJesterPanel() {
                boolean enabled = active;
                int border = enabled && hovered ? COLOR_BORDER_HOVER : COLOR_BORDER;
                int body = !enabled ? COLOR_BODY_DISABLED
                                : (hovered ? COLOR_BODY_HOVER : COLOR_BODY);
                EaglerGuiImpl.fillRect(x, y, width, height, border);
                EaglerGuiImpl.fillRect(x + 1, y + 1, width - 2, height - 2, body);
                EaglerGuiImpl.fillRect(x + 2, y + 2, 2, height - 4,
                                enabled ? COLOR_ACCENT : COLOR_BORDER);
        }

        @Override
        protected void onClick() {
                if (onPress != null) {
                        onPress.onPress(this);
                }
        }

        /**
         * Returns the button's display text.
         */
        public String getMessage() {
                return message;
        }

        /**
         * The bridge id, derived from the message exactly like the
         * telemetry serializer derives it ("Play Selected World" ->
         * "playselectedworld").
         */
        @Override
        public String getTelemetryId() {
                return message == null ? null
                        : message.toLowerCase().replaceAll("[^a-z0-9]+", "");
        }
}
