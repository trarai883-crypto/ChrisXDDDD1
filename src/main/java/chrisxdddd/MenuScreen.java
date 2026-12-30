package chrisxdddd;

import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class MenuScreen extends Screen {
    public MenuScreen() { super(Text.literal("ChrisXDDDD")); }

    @Override
    protected void init() {
        Config c = Config.INSTANCE;
        add(0, "FPS Boost: " + onOff(c.boost), () -> { FpsBoost.toggle(); clearAndInit(); });
        add(1, "FPS Counter: " + onOff(c.showFps), () -> { c.showFps = !c.showFps; Config.save(); clearAndInit(); });
        add(2, "Coordinates: " + onOff(c.showXyz), () -> { c.showXyz = !c.showXyz; Config.save(); clearAndInit(); });
        add(3, "Edit HUD", () -> client.setScreen(new HudEditorScreen()));
        add(4, "Close", this::close);
    }

    private static String onOff(boolean b) { return b ? "ON" : "OFF"; }

    private void add(int row, String label, Runnable action) {
        addDrawableChild(ButtonWidget.builder(Text.literal(label), b -> action.run())
                .dimensions(width / 2 - 100, height / 4 + row * 24, 200, 20).build());
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.render(ctx, mouseX, mouseY, delta);
        ctx.drawCenteredTextWithShadow(textRenderer, title, width / 2, height / 4 - 20, 0xFF55FFFF);
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        if (ChrisClient.menuKey.matchesKey(input)) { close(); return true; }
        return super.keyPressed(input);
    }

    @Override
    public boolean shouldPause() { return false; }
}
