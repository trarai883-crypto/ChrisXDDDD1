package chrisxdddd;

import net.minecraft.client.gui.Click;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class HudEditorScreen extends Screen {
    private int dragging = -1, offX, offY;

    public HudEditorScreen() { super(Text.literal("HUD Editor")); }

    @Override
    public void renderBackground(DrawContext ctx, int mouseX, int mouseY, float delta) {}

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.fill(0, 0, width, height, 0x80000000);
        Config c = Config.INSTANCE;
        for (int i = 0; i < Hud.NAMES.length; i++) {
            if (!c.show[i]) continue;
            int x = c.pos[i][0], y = c.pos[i][1];
            ctx.fill(x - 2, y - 2, x + Hud.width(client, i) + 2, y + Hud.height(i) + 2, 0x6055FFFF);
            Hud.draw(ctx, client, i);
        }
        ctx.drawCenteredTextWithShadow(textRenderer, "Drag to move. Press M or ESC to close.", width / 2, height / 2, 0xFFFFFFFF);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        Config c = Config.INSTANCE;
        for (int i = 0; i < Hud.NAMES.length; i++) {
            int x = c.pos[i][0], y = c.pos[i][1];
            if (c.show[i] && click.x() >= x && click.x() <= x + Hud.width(client, i)
                    && click.y() >= y && click.y() <= y + Hud.height(i)) {
                dragging = i; offX = (int) click.x() - x; offY = (int) click.y() - y;
                return true;
            }
        }
        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean mouseDragged(Click click, double dx, double dy) {
        if (dragging < 0) return false;
        int[] p = Config.INSTANCE.pos[dragging];
        p[0] = Math.max(0, Math.min(width - Hud.width(client, dragging), (int) click.x() - offX));
        p[1] = Math.max(0, Math.min(height - Hud.height(dragging), (int) click.y() - offY));
        return true;
    }

    @Override
    public boolean mouseReleased(Click click) {
        dragging = -1;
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
