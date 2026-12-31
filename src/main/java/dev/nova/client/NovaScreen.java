package dev.nova.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class NovaScreen extends Screen {
    private static final int RED = 0xFFE53945;
    private static final int PANEL = 0xF018181D;
    private static final int MUTED = 0xFFAAAAB4;
    private String selected = "Visual";

    public NovaScreen() { super(Text.literal("Nova Client")); }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int left = width / 2 - 155;
        int top = height / 2 - 105;
        context.fill(left, top, left + 310, top + 210, PANEL);
        context.fill(left, top, left + 310, top + 3, RED);
        context.drawText(textRenderer, "NOVA", left + 16, top + 15, RED, false);
        context.drawText(textRenderer, "CLIENT / 1.21.11", left + 72, top + 16, MUTED, false);
        context.fill(left + 12, top + 38, left + 298, top + 39, 0xFF393940);
        String[] tabs = {"Visual", "Movement", "Player", "Misc"};
        for (int i = 0; i < tabs.length; i++) {
            int y = top + 52 + i * 31;
            boolean active = selected.equals(tabs[i]);
            context.fill(left + 12, y - 4, left + 104, y + 20, active ? 0xFF51242A : 0xFF24242B);
            if (active) context.fill(left + 12, y - 4, left + 15, y + 20, RED);
            context.drawText(textRenderer, tabs[i], left + 23, y + 3, active ? 0xFFFFFFFF : MUTED, false);
        }
        context.drawText(textRenderer, selected.toUpperCase(), left + 124, top + 53, 0xFFFFFFFF, false);
        context.drawText(textRenderer, "Nova is ready for customization.", left + 124, top + 77, MUTED, false);
        context.drawText(textRenderer, "Right Shift - toggle this menu", left + 16, top + 185, MUTED, false);
        context.drawText(textRenderer, "v1.0.0", left + 267, top + 185, RED, false);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int left = width / 2 - 155;
        int top = height / 2 - 105;
        String[] tabs = {"Visual", "Movement", "Player", "Misc"};
        for (int i = 0; i < tabs.length; i++) {
            int y = top + 52 + i * 31;
            if (mouseX >= left + 12 && mouseX <= left + 104 && mouseY >= y - 4 && mouseY <= y + 20) {
                selected = tabs[i];
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override public boolean shouldPause() { return false; }
}
