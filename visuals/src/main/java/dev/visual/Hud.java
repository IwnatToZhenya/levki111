package dev.visual;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class Hud {
    public static boolean info = true, coords = true, keys = true;

    static void render(GuiGraphicsExtractor g, DeltaTracker delta) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;
        int y = 6;

        if (info) {
            var entry = mc.getConnection() == null ? null
                    : mc.getConnection().getPlayerInfo(mc.player.getUUID());
            String ping = entry == null ? "-" : entry.getLatency() + " ms";
            label(g, mc, "FPS " + mc.getFps() + "  |  " + ping, 6, y);
            y += 16;
        }
        if (coords) {
            label(g, mc, String.format("XYZ %.0f %.0f %.0f  %s", mc.player.getX(), mc.player.getY(),
                    mc.player.getZ(), mc.player.getDirection().getName()), 6, y);
            y += 16;
        }
        if (keys) {
            var o = mc.options;
            key(g, mc, "W", o.keyUp, 28, y, 20);
            key(g, mc, "A", o.keyLeft, 6, y + 22, 20);
            key(g, mc, "S", o.keyDown, 28, y + 22, 20);
            key(g, mc, "D", o.keyRight, 50, y + 22, 20);
            key(g, mc, "LMB", o.keyAttack, 6, y + 44, 31);
            key(g, mc, "RMB", o.keyUse, 39, y + 44, 31);
        }
    }

    // плавный перелив цвета
    private static int accent(int offset) {
        float hue = ((System.currentTimeMillis() + offset * 20L) % 6000L) / 6000f;
        return 0xFF000000 | java.awt.Color.HSBtoRGB(hue, 0.55f, 1f);
    }

    private static void label(GuiGraphicsExtractor g, Minecraft mc, String text, int x, int y) {
        g.fill(x, y, x + mc.font.width(text) + 10, y + 14, 0x90000000);
        g.fill(x, y, x + 2, y + 14, accent(y));
        g.text(mc.font, text, x + 6, y + 3, 0xFFFFFFFF, true);
    }

    private static void key(GuiGraphicsExtractor g, Minecraft mc, String name, KeyMapping k, int x, int y, int w) {
        boolean down = k.isDown();
        g.fill(x, y, x + w, y + 20, down ? accent(x) : 0x90000000);
        g.text(mc.font, name, x + (w - mc.font.width(name)) / 2, y + 6, down ? 0xFF000000 : 0xFFFFFFFF, false);
    }
}
