
package Gui;

public class BotConfig {

    public static boolean farmingEnabled = false;
    public static String seedType = "Wheat Seeds";
    public static int range = 4;
    public static boolean replantCrops = true;

    public static void cycleSeedType() {
        switch (seedType) {
            case "Wheat Seeds" -> seedType = "Beetroot Seeds";
            case "Beetroot Seeds" -> seedType = "Carrots";
            case "Carrots" -> seedType = "Potatoes";
            default -> seedType = "Wheat Seeds";
        }
    }

    public static void changeRange(int amount) {
        range = Math.max(1, Math.min(8, range + amount));
    }
}
