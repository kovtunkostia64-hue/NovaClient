package dev.nova.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

public final class NovaHud {
    private static final long SESSION_START = System.currentTimeMillis();
    private static final int WHITE = 0xFFFFFFFF;
    private static final int RED = 0xFFE53945;
    private static final int BACKGROUND = 0xB818181D;

    private NovaHud() {}

    public static void render(DrawContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.options == null) return;

        int y = 8;
        if (NovaScreen.isEnabled("FPS Display")) {
            drawPanel(context, 8, y, 92, 20);
            context.drawTextWithShadow(client.textRenderer, Text.literal("FPS: " + MinecraftClient.getCurrentFps()), 14, y + 6, RED);
            y += 25;
        }
        if (NovaScreen.isEnabled("Coordinates")) {
            var p = client.player.getBlockPos();
            String coords = "XYZ " + p.getX() + " / " + p.getY() + " / " + p.getZ();
            int w = client.textRenderer.getWidth(coords) + 12;
            drawPanel(context, 8, y, w, 20);
            context.drawTextWithShadow(client.textRenderer, coords, 14, y + 6, WHITE);
            y += 25;
        }
        if (NovaScreen.isEnabled("Session Info")) {
            long seconds = (System.currentTimeMillis() - SESSION_START) / 1000L;
            String value = String.format("Session %02d:%02d:%02d", seconds / 3600, (seconds / 60) % 60, seconds % 60);
            int w = client.textRenderer.getWidth(value) + 12;
            drawPanel(context, 8, y, w, 20);
            context.drawTextWithShadow(client.textRenderer, value, 14, y + 6, WHITE);
            y += 25;
        }
        if (NovaScreen.isEnabled("Keystrokes")) renderKeys(context, client);
        if (NovaScreen.isEnabled("Inventory HUD")) renderInventory(context, client);
    }

    private static void renderKeys(DrawContext context, MinecraftClient client) {
        int x = 8, y = 82, size = 20, gap = 3;
        drawKey(context, client, "W", x + size + gap, y, client.options.forwardKey.isPressed());
        drawKey(context, client, "A", x, y + size + gap, client.options.leftKey.isPressed());
        drawKey(context, client, "S", x + size + gap, y + size + gap, client.options.backKey.isPressed());
        drawKey(context, client, "D", x + (size + gap) * 2, y + size + gap, client.options.rightKey.isPressed());
        drawKey(context, client, "JUMP", x, y + (size + gap) * 2, client.options.jumpKey.isPressed(), size * 3 + gap * 2);
    }

    private static void drawKey(DrawContext context, MinecraftClient client, String label, int x, int y, boolean pressed) {
        drawKey(context, client, label, x, y, pressed, 20);
    }

    private static void drawKey(DrawContext context, MinecraftClient client, String label, int x, int y, boolean pressed, int width) {
        context.fill(x, y, x + width, y + 20, pressed ? 0xFFE53945 : BACKGROUND);
        int textWidth = client.textRenderer.getWidth(label);
        context.drawTextWithShadow(client.textRenderer, label, x + (width - textWidth) / 2, y + 6, WHITE);
    }

    private static void renderInventory(DrawContext context, MinecraftClient client) {
        int x = 8, y = 155;
        drawPanel(context, x, y, 9 * 20 + 8, 28);
        for (int i = 0; i < 9; i++) {
            ItemStack stack = client.player.getInventory().getStack(i);
            context.drawItem(stack, x + 5 + i * 20, y + 5);
        }
    }

    private static void drawPanel(DrawContext context, int x, int y, int width, int height) {
        context.fill(x, y, x + width, y + height, BACKGROUND);
        context.fill(x, y, x + 2, y + height, RED);
    }
}
