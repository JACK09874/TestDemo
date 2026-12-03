package Gui;

public final class RigDisplayPreview {

    private static boolean enabled = false;

    private RigDisplayPreview() {}

    public static void toggle() {
        enabled = !enabled;
    }

    public static void setEnabled(boolean value) {
        enabled = value;
    }

    public static boolean isEnabled() {
        return enabled;
    }

    /**
     * Full label the slot shows on the host monitor. Positional for every
     * slot, spoofed or not.
     */
    public static String getPreviewLabel(int slotIndex) {
        if (slotIndex < 0 || slotIndex >= RigInventoryCache.SLOT_COUNT) {
            return "INVALID";
        }

        return RigInventoryCache.label(slotIndex);
    }
}