package Main;

import Gui.RigInventoryCache;
import Keybind.Keybind;
import net.fabricmc.api.ClientModInitializer;

public class Main implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        Keybind.register();

        try {
            RigInventoryCache.RigProbability.register();
        } catch (Throwable throwable) {
            System.out.println("[RigProbability] register failed: " + throwable);
        }

        System.out.println("Rigging odds math loaded");
    }
}