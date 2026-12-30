package chrisxdddd;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class Hud {
    public static String fpsText(MinecraftClient mc) { return "FPS: " + mc.getCurrentFps(); }

    public static String xyzText(MinecraftClient mc) {
        if (mc.player == null) return "XYZ: 0 0 0";
        return "XYZ: " + mc.player.getBlockX() + " " + mc.player.getBlockY() + " " + mc.player.getBlockZ();
    }

    public static void render(DrawContext ctx, MinecraftClient mc) {
        Config c = Config.INSTANCE;
        if (c.showFps) ctx.drawTextWithShadow(mc.textRenderer, fpsText(mc), c.fpsX, c.fpsY, 0xFF55FFFF);
        if (c.showXyz) ctx.drawTextWithShadow(mc.textRenderer, xyzText(mc), c.xyzX, c.xyzY, 0xFFFFFFFF);
    }
}
