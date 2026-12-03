
package Keybind;

import Gui.MainScreen;
import Gui.RigInventoryCache;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;

import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.DispenserMenu;

import com.mojang.blaze3d.platform.InputConstants;
import org.lwjgl.glfw.GLFW;

public class Keybind {

    private static KeyMapping OPEN_GUI;

    private static int lastContainerId = -1;

    public static void register() {

        KeyMapping.Category category =
            KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath("modid", "bot")
            );

        OPEN_GUI = KeyBindingHelper.registerKeyBinding(
            new KeyMapping(
                "key.modid.open_gui",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_CONTROL,
                category
            )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {

            if (client.player == null) {
                lastContainerId = -1;
                return;
            }

            while (OPEN_GUI.consumeClick()) {
                client.setScreen(new MainScreen());
            }

            // Automatically identify and refresh an open
            // dispenser inventory.
            if (client.player.containerMenu instanceof DispenserMenu menu) {

                int containerId = menu.containerId;

                if (containerId != lastContainerId) {
                    lastContainerId = containerId;
                }

                RigInventoryCache.autoCapture(menu);

            } else {
                lastContainerId = -1;
            }
        });
    }
}
