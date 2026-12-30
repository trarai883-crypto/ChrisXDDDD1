package chrisxdddd;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.option.KeyBinding;

public class Hud {
    public static final String[] NAMES = {"FPS", "Coordinates", "Ping", "Saturation", "Keystrokes"};

    private static String text(MinecraftClient mc, int i) {
        if (i == 0) return "FPS: " + mc.getCurrentFps();
        if (mc.player == null) return NAMES[i];
        if (i == 1) return "XYZ: " + mc.player.getBlockX() + " " + mc.player.getBlockY() + " " + mc.player.getBlockZ();
        if (i == 3) return "Saturation: " + String.format("%.1f", mc.player.getHungerManager().getSaturationLevel());
        PlayerListEntry e = mc.getNetworkHandler() == null ? null
                : mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
        return "Ping: " + (e == null ? 0 : e.getLatency()) + " ms";
    }

    public static int width(MinecraftClient mc, int i) { return i == 4 ? 62 : mc.textRenderer.getWidth(text(mc, i)); }
    public static int height(int i) { return i == 4 ? 62 : 9; }

    public static void draw(DrawContext ctx, MinecraftClient mc, int i) {
        int x = Config.INSTANCE.pos[i][0], y = Config.INSTANCE.pos[i][1];
        if (i != 4) {
            ctx.drawTextWithShadow(mc.textRenderer, text(mc, i), x, y, 0xFFFFFFFF);
            return;
        }
        var o = mc.options;
        key(ctx, mc, o.forwardKey, "W", x + 21, y, 20);
        key(ctx, mc, o.leftKey, "A", x, y + 21, 20);
        key(ctx, mc, o.backKey, "S", x + 21, y + 21, 20);
        key(ctx, mc, o.rightKey, "D", x + 42, y + 21, 20);
        key(ctx, mc, o.attackKey, "LMB", x, y + 42, 30);
        key(ctx, mc, o.useKey, "RMB", x + 32, y + 42, 30);
    }

    private static void key(DrawContext ctx, MinecraftClient mc, KeyBinding k, String label, int x, int y, int w) {
        boolean down = k.isPressed();
        ctx.fill(x, y, x + w, y + 20, down ? 0xCCFFFFFF : 0x80000000);
        ctx.drawCenteredTextWithShadow(mc.textRenderer, label, x + w / 2, y + 6, down ? 0xFF000000 : 0xFFFFFFFF);
    }

    public static void render(DrawContext ctx, MinecraftClient mc) {
        for (int i = 0; i < NAMES.length; i++) if (Config.INSTANCE.show[i]) draw(ctx, mc, i);
        ctx.drawTextWithShadow(mc.textRenderer, "LZ", ctx.getScaledWindowWidth() - 16, 4, 0xFF55FFFF);
    }

    public static void crosshair(DrawContext ctx) {
        int x = ctx.getScaledWindowWidth() / 2, y = ctx.getScaledWindowHeight() / 2, c = 0xFF00FF00;
        if (Config.INSTANCE.crosshair == 1) { // dot
            ctx.fill(x - 1, y - 1, x + 1, y + 1, c);
        } else if (Config.INSTANCE.crosshair == 2) { // cross with gap
            ctx.fill(x - 6, y, x - 2, y + 1, c);
            ctx.fill(x + 3, y, x + 7, y + 1, c);
            ctx.fill(x, y - 6, x + 1, y - 2, c);
            ctx.fill(x, y + 3, x + 1, y + 7, c);
        } else { // square
            ctx.fill(x - 4, y - 4, x + 5, y - 3, c);
            ctx.fill(x - 4, y + 4, x + 5, y + 5, c);
            ctx.fill(x - 4, y - 3, x - 3, y + 4, c);
            ctx.fill(x + 4, y - 3, x + 5, y + 4, c);
        }
    }
}
