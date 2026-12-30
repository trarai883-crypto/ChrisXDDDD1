package chrisxdddd;

import net.minecraft.client.input.KeyInput;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class MenuScreen extends Screen {
    public MenuScreen() { super(Text.literal("ChrisXDDDD")); }

    private static final String[] CROSS = {"Vanilla", "Dot", "Cross", "Square"};

    @Override
    protected void init() {
        Config c = Config.INSTANCE;
        for (int i = 0; i < Hud.NAMES.length; i++) {
            int n = i;
            add(i, Hud.NAMES[i] + ": " + onOff(c.show[i]), () -> c.show[n] = !c.show[n]);
        }
        add(5, "Red Hitbox: " + onOff(c.hitbox), () -> c.hitbox = !c.hitbox);
        add(6, "Zoom: " + c.zoom + "x", () -> c.zoom = c.zoom >= 8 ? 2 : c.zoom + 1);
        add(7, "Crosshair: " + CROSS[c.crosshair], () -> c.crosshair = (c.crosshair + 1) % CROSS.length);
        add(8, "FPS Boost: " + onOff(c.boost), FpsBoost::toggle);
        add(9, "Edit HUD", () -> client.setScreen(new HudEditorScreen()));
        add(10, "Close", this::close);
    }

    private static String onOff(boolean b) { return b ? "ON" : "OFF"; }

    private void add(int n, String label, Runnable action) {
        addDrawableChild(ButtonWidget.builder(Text.literal(label), b -> {
                    action.run();
                    Config.save();
                    if (client.currentScreen == this) clearAndInit();
                }).dimensions(width / 2 - 154 + (n % 2) * 158, height / 4 + (n / 2) * 22, 150, 20).build());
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
