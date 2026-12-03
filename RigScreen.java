package Gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class RigScreen extends Screen {

    private static final int CELL_SIZE = 76;
    private static final int CELL_GAP = 5;

    private static final int COLOR_EMPTY = 0xFF702D2D;
    private static final int COLOR_WRONG = 0xFF765A24;
    private static final int COLOR_OK = 0xFF285C39;

    public RigScreen() {
        super(Component.literal("Rig Monitor"));
    }

    @Override
    protected void init() {
        int center = width / 2;

        addRenderableWidget(
            Button.builder(
                Component.literal("Settings"),
                button -> {
                    if (minecraft != null) {
                        minecraft.setScreen(new SettingsScreen());
                    }
                }
            ).bounds(
                center - 100,
                height - 30,
                95,
                20
            ).build()
        );

        addRenderableWidget(
            Button.builder(
                Component.literal("Close"),
                button -> {
                    if (minecraft != null) {
                        minecraft.setScreen(null);
                    }
                }
            ).bounds(
                center + 5,
                height - 30,
                95,
                20
            ).build()
        );
    }

    private String getActualName(RigInventoryCache.SlotData data) {
        if (data == null || !data.actualOccupied) {
            return "MISSING";
        }

        return data.actualDisplay;
    }

    private String getVisualName(RigInventoryCache.SlotData data) {
        if (data == null || !data.occupied) {
            return "MISSING";
        }

        return data.display;
    }

    private void drawGrid(
        GuiGraphics graphics,
        int x,
        int y,
        RigInventoryCache.SlotData[] slots
    ) {
        for (int i = 0; i < RigInventoryCache.SLOT_COUNT; i++) {

            int column = i % 3;
            int row = i / 3;

            int cellX = x + column * (CELL_SIZE + CELL_GAP);
            int cellY = y + row * (CELL_SIZE + CELL_GAP);

            RigInventoryCache.SlotData data =
                i < slots.length ? slots[i] : null;

            String actualName = getActualName(data);
            String visualName = getVisualName(data);

            int background;

            if (data == null || !data.occupied) {
                background = COLOR_EMPTY;
            } else if (data.wrongItem) {
                background = COLOR_WRONG;
            } else {
                background = COLOR_OK;
            }

            graphics.fill(
                cellX,
                cellY,
                cellX + CELL_SIZE,
                cellY + CELL_SIZE,
                background
            );

            graphics.fill(
                cellX,
                cellY,
                cellX + CELL_SIZE,
                cellY + 1,
                0xFFAAAAAA
            );

            graphics.fill(
                cellX,
                cellY + CELL_SIZE - 1,
                cellX + CELL_SIZE,
                cellY + CELL_SIZE,
                0xFFAAAAAA
            );

            graphics.fill(
                cellX,
                cellY,
                cellX + 1,
                cellY + CELL_SIZE,
                0xFFAAAAAA
            );

            graphics.fill(
                cellX + CELL_SIZE - 1,
                cellY,
                cellX + CELL_SIZE,
                cellY + CELL_SIZE,
                0xFFAAAAAA
            );

            graphics.drawCenteredString(
                font,
                Component.literal("SLOT " + (i + 1)),
                cellX + CELL_SIZE / 2,
                cellY + 7,
                0xFFCCCCCC
            );

            graphics.drawCenteredString(
                font,
                Component.literal("REAL"),
                cellX + CELL_SIZE / 2,
                cellY + 25,
                0xFFAAAAAA
            );

            graphics.drawCenteredString(
                font,
                Component.literal(actualName),
                cellX + CELL_SIZE / 2,
                cellY + 36,
                data != null && data.wrongItem
                    ? 0xFFFF9955
                    : 0xFFFFFFFF
            );

            graphics.drawCenteredString(
                font,
                Component.literal("VISUAL"),
                cellX + CELL_SIZE / 2,
                cellY + 49,
                0xFFAAAAAA
            );

            graphics.drawCenteredString(
                font,
                Component.literal(visualName),
                cellX + CELL_SIZE / 2,
                cellY + 60,
                0xFFFFDD88
            );
        }
    }

    @Override
    public void render(
        GuiGraphics graphics,
        int mouseX,
        int mouseY,
        float delta
    ) {
        graphics.fill(0, 0, width, height, 0xFF101010);

        int center = width / 2;

        int gridWidth = CELL_SIZE * 3 + CELL_GAP * 2;
        int totalWidth = gridWidth * 2 + 70;

        int leftX = center - totalWidth / 2;
        int rightX = leftX + gridWidth + 70;

        int gridY = height / 2 - 110;

        graphics.drawCenteredString(
            font,
            Component.literal("RIG MONITOR"),
            center,
            20,
            0xFFFFFFFF
        );

        graphics.drawCenteredString(
            font,
            Component.literal("HOST - YOU"),
            leftX + gridWidth / 2,
            gridY - 22,
            0xFFFF7777
        );

        graphics.drawCenteredString(
            font,
            Component.literal("VIEWER"),
            rightX + gridWidth / 2,
            gridY - 22,
            0xFF77AAFF
        );

        if (RigConfig.enabled) {

            drawGrid(
                graphics,
                leftX,
                gridY,
                RigInventoryCache.getHost()
            );

            drawGrid(
                graphics,
                rightX,
                gridY,
                RigInventoryCache.getViewer()
            );

        } else {
            graphics.drawCenteredString(
                font,
                Component.literal("RIG MONITOR DISABLED"),
                center,
                height / 2,
                0xFFFF5555
            );
        }

        super.render(graphics, mouseX, mouseY, delta);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}