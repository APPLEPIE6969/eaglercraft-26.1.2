package net.minecraft.client;

import java.util.List;

import net.lax1dude.eaglercraft.v2_6.internal.PlatformInput;
import net.lax1dude.eaglercraft.v2_6.internal.PlatformRuntime;
import net.lax1dude.eaglercraft.v2_6.internal.teavm.ClientMain;
import net.lax1dude.eaglercraft.v2_6.adapter.EaglerGuiImpl;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.Items;

/**
 * Browser-client mod suite for EaglerCraft.
 *
 * <p>The toggles and numeric settings persist in localStorage. The suite
 * intentionally reads only state that the client actually owns: armor,
 * shield, fire, potion effects and health come from {@link LocalPlayer},
 * while the totem count comes from the real inventory. A missing vanilla
 * subsystem therefore renders 0/none rather than invented data.</p>
 */
public final class EaglerMods {

        private static final String PREFIX = "options.eaglerMods.";

        private boolean armorHud = true;
        private boolean totemCounter = true;
        private boolean lowShieldWarning = true;
        private boolean fireIndicator = true;
        private boolean smallItems = false;
        private boolean compass = true;
        private boolean fps = true;
        private boolean potionEffects = true;
        private boolean coordinates = true;
        private boolean freecam = false;
        private boolean autoTotem = false;

        private float itemScale = 1.0F;
        private float reachDistance = 4.5F;

        private boolean freecamActive;
        private double freecamX;
        private double freecamY;
        private double freecamZ;

        public EaglerMods() {
                load();
        }

        private void load() {
                try {
                        armorHud = readBoolean("armorHud", armorHud);
                        totemCounter = readBoolean("totemCounter", totemCounter);
                        lowShieldWarning = readBoolean("lowShieldWarning", lowShieldWarning);
                        fireIndicator = readBoolean("fireIndicator", fireIndicator);
                        smallItems = readBoolean("smallItems", smallItems);
                        compass = readBoolean("compass", compass);
                        fps = readBoolean("fps", fps);
                        potionEffects = readBoolean("potionEffects", potionEffects);
                        coordinates = readBoolean("coordinates", coordinates);
                        freecam = readBoolean("freecam", freecam);
                        autoTotem = readBoolean("autoTotem", autoTotem);
                        itemScale = readFloat("itemScale", itemScale, 0.5F, 1.5F);
                        reachDistance = readFloat("reachDistance", reachDistance, 4.0F, 5.0F);
                } catch (Exception e) {
                        ClientMain.warn("[EaglerMods] Failed to load: " + e.getMessage());
                }
        }

        private boolean readBoolean(String key, boolean defaultValue) {
                String value = PlatformRuntime.localStorageGet(PREFIX + key);
                return value == null ? defaultValue : Boolean.parseBoolean(value);
        }

        private float readFloat(String key, float defaultValue, float min, float max) {
                String value = PlatformRuntime.localStorageGet(PREFIX + key);
                if (value == null) {
                        return defaultValue;
                }
                return clamp(Float.parseFloat(value), min, max);
        }

        private void save() {
                try {
                        PlatformRuntime.localStorageSet(PREFIX + "armorHud", String.valueOf(armorHud));
                        PlatformRuntime.localStorageSet(PREFIX + "totemCounter", String.valueOf(totemCounter));
                        PlatformRuntime.localStorageSet(PREFIX + "lowShieldWarning", String.valueOf(lowShieldWarning));
                        PlatformRuntime.localStorageSet(PREFIX + "fireIndicator", String.valueOf(fireIndicator));
                        PlatformRuntime.localStorageSet(PREFIX + "smallItems", String.valueOf(smallItems));
                        PlatformRuntime.localStorageSet(PREFIX + "compass", String.valueOf(compass));
                        PlatformRuntime.localStorageSet(PREFIX + "fps", String.valueOf(fps));
                        PlatformRuntime.localStorageSet(PREFIX + "potionEffects", String.valueOf(potionEffects));
                        PlatformRuntime.localStorageSet(PREFIX + "coordinates", String.valueOf(coordinates));
                        PlatformRuntime.localStorageSet(PREFIX + "freecam", String.valueOf(freecam));
                        PlatformRuntime.localStorageSet(PREFIX + "autoTotem", String.valueOf(autoTotem));
                        PlatformRuntime.localStorageSet(PREFIX + "itemScale", String.valueOf(itemScale));
                        PlatformRuntime.localStorageSet(PREFIX + "reachDistance", String.valueOf(reachDistance));
                } catch (Exception e) {
                        ClientMain.warn("[EaglerMods] Failed to save: " + e.getMessage());
                }
        }

        public boolean isArmorHudEnabled() { return armorHud; }
        public boolean isTotemCounterEnabled() { return totemCounter; }
        public boolean isLowShieldWarningEnabled() { return lowShieldWarning; }
        public boolean isFireIndicatorEnabled() { return fireIndicator; }
        public boolean isSmallItemsEnabled() { return smallItems; }
        public boolean isCompassEnabled() { return compass; }
        public boolean isFpsEnabled() { return fps; }
        public boolean isPotionEffectsEnabled() { return potionEffects; }
        public boolean isCoordinatesEnabled() { return coordinates; }
        public boolean isFreecamEnabled() { return freecam; }
        public boolean isAutoTotemEnabled() { return autoTotem; }

        public void toggleArmorHud() { armorHud = !armorHud; save(); }
        public void toggleTotemCounter() { totemCounter = !totemCounter; save(); }
        public void toggleLowShieldWarning() { lowShieldWarning = !lowShieldWarning; save(); }
        public void toggleFireIndicator() { fireIndicator = !fireIndicator; save(); }
        public void toggleSmallItems() { smallItems = !smallItems; save(); }
        public void toggleCompass() { compass = !compass; save(); }
        public void toggleFps() { fps = !fps; save(); }
        public void togglePotionEffects() { potionEffects = !potionEffects; save(); }
        public void toggleCoordinates() { coordinates = !coordinates; save(); }

        public void toggleFreecam() {
                freecam = !freecam;
                freecamActive = false;
                save();
        }

        public void toggleAutoTotem() {
                autoTotem = !autoTotem;
                save();
        }

        public float getItemScale() {
                return smallItems ? itemScale : 1.0F;
        }

        public void cycleItemScale() {
                if (itemScale < 0.625F) itemScale = 0.75F;
                else if (itemScale < 0.875F) itemScale = 1.0F;
                else if (itemScale < 1.125F) itemScale = 1.25F;
                else if (itemScale < 1.375F) itemScale = 1.5F;
                else itemScale = 0.5F;
                save();
        }

        public float getReachDistance() {
                return reachDistance;
        }

        public void cycleReachDistance() {
                if (reachDistance < 4.25F) reachDistance = 4.5F;
                else if (reachDistance < 4.75F) reachDistance = 5.0F;
                else reachDistance = 4.0F;
                save();
        }

        public void tick(Minecraft minecraft) {
                if (!freecam || minecraft.getPlayer() == null) {
                        freecamActive = false;
                        return;
                }

                LocalPlayer player = minecraft.getPlayer();
                if (!freecamActive) {
                        freecamX = player.getEyeX();
                        freecamY = player.getEyeY();
                        freecamZ = player.getEyeZ();
                        freecamActive = true;
                }

                float forward = (KeyMapping.FORWARD.isDown() ? 1.0F : 0.0F)
                                - (KeyMapping.BACK.isDown() ? 1.0F : 0.0F);
                float strafe = (KeyMapping.RIGHT.isDown() ? 1.0F : 0.0F)
                                - (KeyMapping.LEFT.isDown() ? 1.0F : 0.0F);
                float vertical = (KeyMapping.JUMP.isDown() ? 1.0F : 0.0F)
                                - (KeyMapping.SNEAK.isDown() ? 1.0F : 0.0F);
                if (forward == 0.0F && strafe == 0.0F && vertical == 0.0F) {
                        return;
                }

                double yawRad = player.yRot * Math.PI / 180.0D;
                double pitchRad = player.xRot * Math.PI / 180.0D;
                double cosPitch = Math.cos(pitchRad);
                double forwardX = -Math.sin(yawRad) * cosPitch;
                double forwardY = -Math.sin(pitchRad);
                double forwardZ = Math.cos(yawRad) * cosPitch;
                double rightX = Math.cos(yawRad);
                double rightZ = Math.sin(yawRad);

                double dx = forwardX * forward + rightX * strafe;
                double dy = forwardY * forward + vertical;
                double dz = forwardZ * forward + rightZ * strafe;
                double length = Math.sqrt(dx * dx + dy * dy + dz * dz);
                if (length > 0.0D) {
                        double speed = 0.12D;
                        freecamX += dx / length * speed;
                        freecamY += dy / length * speed;
                        freecamZ += dz / length * speed;
                }
        }

        public double getCameraEyeX(LocalPlayer player, float partialTick) {
                return freecam && freecamActive ? freecamX : player.getEyeX(partialTick);
        }

        public double getCameraEyeY(LocalPlayer player, float partialTick) {
                return freecam && freecamActive ? freecamY : player.getEyeY(partialTick);
        }

        public double getCameraEyeZ(LocalPlayer player, float partialTick) {
                return freecam && freecamActive ? freecamZ : player.getEyeZ(partialTick);
        }

        /** Renders the enabled mod HUD elements. */
        public void renderHud(Minecraft minecraft, int guiWidth, int guiHeight) {
                LocalPlayer player = minecraft.getPlayer();
                if (player == null) {
                        return;
                }

                if (coordinates) {
                        EaglerGuiImpl.drawText("XYZ "
                                        + oneDecimal(player.x) + " "
                                        + oneDecimal(player.y) + " "
                                        + oneDecimal(player.z),
                                        2.0F, 2.0F, 0xFFFFFFFF, true);
                }

                if (compass) {
                        String compassText = cardinalDirection(player.yRot)
                                        + " " + oneDecimal(normalizeYaw(player.yRot)) + "\u00B0";
                        float width = EaglerGuiImpl.widthOf(compassText);
                        EaglerGuiImpl.drawText(compassText,
                                        (guiWidth - width) / 2.0F, 2.0F,
                                        0xFFFFFFFF, true);
                }

                if (fps) {
                        String fpsText = minecraft.getFps() + " FPS";
                        float width = EaglerGuiImpl.widthOf(fpsText);
                        EaglerGuiImpl.drawText(fpsText,
                                        guiWidth - width - 2.0F, 2.0F,
                                        0xFFFFFFFF, true);
                }

                int bottomY = guiHeight - 38;
                if (armorHud) {
                        EaglerGuiImpl.drawText("Armor " + Math.round(player.getArmorPoints())
                                        + "/20", 2.0F, bottomY, 0xFFFFFFFF, true);
                        bottomY -= 10;
                }

                if (totemCounter) {
                        Inventory inventory = minecraft.getInventory();
                        int totems = inventory == null ? 0
                                        : inventory.countItem(Items.TOTEM_OF_UNDYING);
                        EaglerGuiImpl.drawText("Totems " + totems,
                                        2.0F, bottomY, 0xFFFFFFFF, true);
                        bottomY -= 10;
                }

                if (lowShieldWarning && player.getShieldStrength() < 25.0F) {
                        String text = "LOW SHIELD";
                        float width = EaglerGuiImpl.widthOf(text);
                        EaglerGuiImpl.drawText(text,
                                        (guiWidth - width) / 2.0F,
                                        guiHeight / 2.0F - 24.0F,
                                        0xFFFF5555, true);
                }

                if (fireIndicator && player.getFireTicks() > 0) {
                        String text = "ON FIRE";
                        float width = EaglerGuiImpl.widthOf(text);
                        EaglerGuiImpl.drawText(text,
                                        (guiWidth - width) / 2.0F,
                                        guiHeight / 2.0F - 12.0F,
                                        0xFFFFAA00, true);
                }

                if (potionEffects) {
                        List<String> effects = player.getPotionEffects();
                        if (!effects.isEmpty()) {
                                String text = "Effects " + effects.size();
                                float width = EaglerGuiImpl.widthOf(text);
                                EaglerGuiImpl.drawText(text,
                                                guiWidth - width - 2.0F,
                                                guiHeight - 12.0F,
                                                0xFFFFFFFF, true);
                        }
                }
        }

        private static String cardinalDirection(float yaw) {
                int direction = (int) Math.floor((normalizeYaw(yaw) + 45.0F) / 90.0F) % 4;
                return direction == 0 ? "S" : direction == 1 ? "W"
                                : direction == 2 ? "N" : "E";
        }

        private static float normalizeYaw(float yaw) {
                float value = yaw % 360.0F;
                return value < 0.0F ? value + 360.0F : value;
        }

        private static String oneDecimal(double value) {
                return String.valueOf(Math.round(value * 10.0D) / 10.0D);
        }

        private static float clamp(float value, float min, float max) {
                return Math.max(min, Math.min(max, value));
        }
}
