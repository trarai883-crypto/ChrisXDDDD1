package chrisxdddd;

import net.minecraft.client.gui.Click;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class HudEditorScreen extends Screen {
    private int dragging = 0; // 0 = none, 1 = FPS, 2 = XYZ
    private int offX, offY;

    public HudEditorScreen() { super(Text.literal("HUD Editor")); }

    private boolean over(double mx, double my, int x, int y, String text) {
        return mx >= x - 2 && mx <= x + textRenderer.getWidth(text) + 2 && my >= y - 2 && my <= y + 11;
    }

    @Override
    public void renderBackground(DrawContext ctx, int mouseX, int mouseY, float delta) {}

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.fill(0, 0, width, height, 0x80000000);
        Config c = Config.INSTANCE;
        if (c.showFps) box(ctx, c.fpsX, c.fpsY, Hud.fpsText(client));
        if (c.showXyz) box(ctx, c.xyzX, c.xyzY, Hud.xyzText(client));
        ctx.drawCenteredTextWithShadow(textRenderer, "Drag to move. Press M or ESC to close.", width / 2, height / 2, 0xFFFFFFFF);
    }

    private void box(DrawContext ctx, int x, int y, String text) {
        ctx.fill(x - 2, y - 2, x + textRenderer.getWidth(text) + 2, y + 11, 0x8055FFFF);
        ctx.drawTextWithShadow(textRenderer, text, x, y, 0xFFFFFFFF);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        double mx = click.x(), my = click.y();
        int button = click.button();
        Config c = Config.INSTANCE;
        if (button == 0 && c.showFps && over(mx, my, c.fpsX, c.fpsY, Hud.fpsText(client))) {
            dragging = 1; offX = (int) mx - c.fpsX; offY = (int) my - c.fpsY; return true;
        }
        if (button == 0 && c.showXyz && over(mx, my, c.xyzX, c.xyzY, Hud.xyzText(client))) {
            dragging = 2; offX = (int) mx - c.xyzX; offY = (int) my - c.xyzY; return true;
        }
        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean mouseDragged(Click click, double dx, double dy) {
        double mx = click.x(), my = click.y();
        Config c = Config.INSTANCE;
        int x = Math.max(0, Math.min(width - 60, (int) mx - offX));
        int y = Math.max(0, Math.min(height - 10, (int) my - offY));
        if (dragging == 1) { c.fpsX = x; c.fpsY = y; }
        if (dragging == 2) { c.xyzX = x; c.xyzY = y; }
        return true;
    }

    @Override
    public boolean mouseReleased(Click click) {
        dragging = 0;
        Config.save();
        return true;
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        if (ChrisClient.menuKey.matchesKey(input)) { close(); return true; }
        return super.keyPressed(input);
    }

    @Override
    public boolean shouldPause() { return false; }
}
