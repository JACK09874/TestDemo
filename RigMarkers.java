package Gui;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import net.minecraft.world.item.ItemStack;

public final class RigMarkers {

    /*
     * Layout v1.1 marker names:
     *   1.1(host) .. 9.1(host)
     *   1.1(viewer) .. 9.1(viewer)
     *
     * The revision block is optional, so 3(host) parses as well.
     */
    private static final Pattern PATTERN =
        Pattern.compile("^([1-9])(?:\\.\\d+)?\\((host|viewer)\\)$",
            Pattern.CASE_INSENSITIVE);

    /*
     * Legacy paper format, still accepted:
     *   host1 .. host9 / viewer1 .. viewer9
     */
    private static final Pattern LEGACY =
        Pattern.compile("^(host|viewer)[ _-]?([1-9])$",
            Pattern.CASE_INSENSITIVE);

    public enum Player {
        HOST,
        VIEWER
    }

    public record Marker(Player player, int number) {

        /* Number is 1-based; this converts to a slot index. */
        public int slotIndex() {
            return number - 1;
        }
    }

    private RigMarkers() {}

    public static Marker parse(ItemStack stack) {

        if (stack == null || stack.isEmpty()) {
            return null;
        }

        // No longer paper-only: every layout slot has its own item.
        // Item/position validation lives in RigInventoryCache.matchesSlot.
        return parse(stack.getHoverName().getString());
    }

    public static Marker parse(String name) {

        if (name == null) {
            return null;
        }

        String trimmed = name.trim();

        Matcher current = PATTERN.matcher(trimmed);

        if (current.matches()) {
            return new Marker(
                player(current.group(2)),
                Integer.parseInt(current.group(1))
            );
        }

        Matcher legacy = LEGACY.matcher(trimmed);

        if (legacy.matches()) {
            return new Marker(
                player(legacy.group(1)),
                Integer.parseInt(legacy.group(2))
            );
        }

        return null;
    }

    public static boolean isMarker(ItemStack stack) {
        return parse(stack) != null;
    }

    private static Player player(String tag) {
        return tag.equalsIgnoreCase("host")
            ? Player.HOST
            : Player.VIEWER;
    }
}