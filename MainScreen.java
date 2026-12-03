
package Gui;



import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class MainScreen extends Screen {

    public MainScreen() {
        super(Component.literal("Quick Balance Sender"));
    }

    @Override
    protected void init() {

        int centerX = this.width / 2;
        int centerY = this.height / 2;

        // Quick Send Button
        addRenderableWidget(
            Button.builder(
                Component.literal("Run Rig Configuration"),
                button -> {

                    if (minecraft != null && minecraft.player != null) {

                        

                        
                    }
                }
            ).bounds(
                centerX - 75,
                centerY - 10,
                150,
                30
            ).build()
        );

        // Settings Button
        addRenderableWidget(
            Button.builder(
                Component.literal("Settings"),
                button -> {
                    if (minecraft != null) {
                        minecraft.setScreen(new SettingsScreen());
                    }
                }
            ).bounds(
                this.width - 115,
                10,
                105,
                25
            ).build()
        );
    }

    @Override
    public void render(
        GuiGraphics graphics,
        int mouseX,
        int mouseY,
        float delta
    ) {

        graphics.fill(
            0, 0, this.width, this.height,
            0xC0101010
        );

        graphics.drawCenteredString(
            this.font,
            Component.literal("DONUT SMP BALANCE SENDER"),
            this.width / 2,
            this.height / 2 - 55,
            0xFFFFFF
        );

        graphics.drawCenteredString(
            this.font,
            Component.literal("Automatically send your balance to your alt"),
            this.width / 2,
            this.height / 2 + 35,
            0xAAAAAA
        );

        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
