package chrisxdddd;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class MainMenuScreen extends Screen {
    public MainMenuScreen() { super(Text.literal("LZ")); }

    @Override
    protected void init() {
        add(0, "Singleplayer", () -> client.setScreen(new SelectWorldScreen(this)));
        add(1, "Multiplayer", () -> client.setScreen(new MultiplayerScreen(this)));
        add(2, "Options", () -> client.setScreen(new OptionsScreen(this, client.options)));
        add(3, "Vanilla Screen", () -> { ChrisClient.vanillaTitle = true; client.setScreen(new TitleScreen()); });
        add(4, "Quit Game", () -> client.scheduleStop());
    }

    private void add(int row, String label, Runnable action) {
        addDrawableChild(ButtonWidget.builder(Text.literal(label), b -> action.run())
                .dimensions(width / 2 - 100, height / 2 - 20 + row * 24, 200, 20).build());
    }

    @Override
    public void renderBackground(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.fillGradient(0, 0, width, height, 0xFF12002E, 0xFF003B55);
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.render(ctx, mouseX, mouseY, delta);
        ctx.getMatrices().pushMatrix();
        ctx.getMatrices().scale(3f, 3f);
        ctx.drawCenteredTextWithShadow(textRenderer, title, width / 6, height / 15, 0xFF55FFFF);
        ctx.getMatrices().popMatrix();
    }

    @Override
    public boolean shouldCloseOnEsc() { return false; }
}
