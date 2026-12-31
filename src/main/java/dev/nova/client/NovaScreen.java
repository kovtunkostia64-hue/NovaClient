package dev.nova.client;

import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class NovaScreen extends Screen {
    private static final int RED = 0xFFE53945;
    private static final int PANEL = 0xF018181D;
    private static final int MUTED = 0xFFAAAAB4;
    private static final String[] TABS = {"Combat", "Movement", "Player", "Visual", "Misc"};
    private static final Map<String, String[]> MODULES = new LinkedHashMap<>();
    private static final Map<String, Boolean> ENABLED = new LinkedHashMap<>();

    static {
        MODULES.put("Combat", new String[]{"Aim Assist", "Reach (practice)", "Hitbox Display"});
        MODULES.put("Movement", new String[]{"Sprint", "Toggle Sneak", "Safe Walk", "Jump Reset"});
        MODULES.put("Player", new String[]{"Auto Tool", "Inventory HUD", "Item Info"});
        MODULES.put("Visual", new String[]{"Fullbright", "Coordinates", "FPS Display", "Entity ESP (outline)"});
        MODULES.put("Misc", new String[]{"Notifications", "Session Info", "Keystrokes"});
        for (String[] entries : MODULES.values()) {
            for (String entry : entries) ENABLED.put(entry, false);
        }
    }

    private String selected = "Visual";

    public NovaScreen() { super(Text.literal("Nova Client")); }

    public static boolean isEnabled(String name) { return ENABLED.getOrDefault(name, false); }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // Draw a simple dim overlay instead of the vanilla blurred background.
        // Minecraft 1.21.11 allows the blur pass only once per frame.
        context.fill(0, 0, width, height, 0x99000000);
        int left = width / 2 - 170;
        int top = height / 2 - 125;
        context.fill(left, top, left + 340, top + 250, PANEL);
        context.fill(left, top, left + 340, top + 3, RED);
        context.drawText(textRenderer, "NOVA", left + 16, top + 14, RED, false);
        context.drawText(textRenderer, "CLIENT / 1.21.11", left + 72, top + 15, MUTED, false);
        context.fill(left + 12, top + 37, left + 328, top + 38, 0xFF393940);

        for (int i = 0; i < TABS.length; i++) {
            int y = top + 49 + i * 34;
            boolean active = selected.equals(TABS[i]);
            context.fill(left + 12, y - 4, left + 105, y + 22, active ? 0xFF51242A : 0xFF24242B);
            if (active) context.fill(left + 12, y - 4, left + 15, y + 22, RED);
            context.drawText(textRenderer, TABS[i], left + 23, y + 5, active ? 0xFFFFFFFF : MUTED, false);
        }

        context.drawText(textRenderer, selected.toUpperCase(), left + 124, top + 51, 0xFFFFFFFF, false);
        String[] entries = MODULES.get(selected);
        for (int i = 0; i < entries.length; i++) {
            String name = entries[i];
            int y = top + 75 + i * 34;
            boolean enabled = ENABLED.get(name);
            context.fill(left + 120, y, left + 328, y + 27, 0xFF24242B);
            context.drawText(textRenderer, name, left + 130, y + 9, enabled ? 0xFFFFFFFF : MUTED, false);
            int toggleColor = enabled ? RED : 0xFF55555D;
            context.fill(left + 294, y + 7, left + 316, y + 20, toggleColor);
            context.fill(enabled ? left + 306 : left + 296, y + 9, enabled ? left + 314 : left + 304, y + 18, 0xFFFFFFFF);
        }
        context.drawText(textRenderer, "HUD modules are active when switched ON", left + 16, top + 224, MUTED, false);
        context.drawText(textRenderer, "Right Shift", left + 277, top + 224, RED, false);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        double mouseX = click.x();
        double mouseY = click.y();
        int left = width / 2 - 170;
        int top = height / 2 - 125;
        for (int i = 0; i < TABS.length; i++) {
            int y = top + 49 + i * 34;
            if (mouseX >= left + 12 && mouseX <= left + 105 && mouseY >= y - 4 && mouseY <= y + 22) {
                selected = TABS[i];
                return true;
            }
        }
        String[] entries = MODULES.get(selected);
        for (int i = 0; i < entries.length; i++) {
            int y = top + 75 + i * 34;
            if (mouseX >= left + 120 && mouseX <= left + 328 && mouseY >= y && mouseY <= y + 27) {
                String name = entries[i];
                ENABLED.put(name, !ENABLED.get(name));
                return true;
            }
        }
        return super.mouseClicked(click, doubled);
    }

    @Override public boolean shouldPause() { return false; }
}
