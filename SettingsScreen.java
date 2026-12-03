
package Gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class SettingsScreen extends Screen {

    public SettingsScreen() {
        super(Component.literal("Rig Settings"));
    }

    @Override
    protected void init() {

        int center = width / 2;
        int buttonWidth = 220;
        int startY = height / 2 - 25;

        // Rig Monitor toggle
        addRenderableWidget(
            Button.builder(
                Component.literal(
                    "Rig Monitor: " +
                    (RigConfig.enabled ? "ON" : "OFF")
                ),
                button -> {
                    RigConfig.enabled = !RigConfig.enabled;
                    refreshScreen();
                }
            ).bounds(
                center - buttonWidth / 2,
                startY,
                buttonWidth,
                20
            ).build()
        );

        // Back button
        addRenderableWidget(
            Button.builder(
                Component.literal("Back"),
                button -> {
                    if (minecraft != null) {
                        minecraft.setScreen(new RigScreen());
                    }
                }
            ).bounds(
                center - 60,
                startY + 55,
                120,
                20
            ).build()
        );
    }

    private void refreshScreen() {
        clearWidgets();
        init();
    }

    @Override
    public void render(
        GuiGraphics graphics,
        int mouseX,
        int mouseY,
        float delta
    ) {

        // Background
        graphics.fill(
            0,
            0,
            width,
            height,
            0xFF101010
        );

        int center = width / 2;
        int startY = height / 2 - 25;

        graphics.drawCenteredString(
            font,
            Component.literal("RIG SETTINGS"),
            center,
            height / 2 - 85,
            0xFFFFFFFF
        );

        graphics.drawCenteredString(
            font,
            Component.literal("Automatic dispenser detection"),
            center,
            startY - 20,
            0xFFAAAAAA
        );

        graphics.drawCenteredString(
            font,
            Component.literal(
                RigConfig.enabled
                    ? "Monitor is currently enabled"
                    : "Monitor is currently disabled"
            ),
            center,
            startY + 32,
            RigConfig.enabled
                ? 0xFF55FF55
                : 0xFFFF5555
        );

        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
