package chrisxdddd;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.render.DrawStyle;
import net.minecraft.entity.Entity;
import net.minecraft.text.Text;
import net.minecraft.world.debug.gizmo.GizmoDrawing;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class ChrisClient implements ClientModInitializer {
    public static KeyBinding menuKey, zoomKey;
    public static boolean vanillaTitle = false;

    @Override
    public void onInitializeClient() {
        Config.load();
        KeyBinding.Category category = KeyBinding.Category.create(Identifier.of("chrisxdddd", "main"));
        zoomKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "Zoom", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_C, category));
        menuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "Open ChrisXDDDD Menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_M,
                category));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (!vanillaTitle && client.currentScreen != null && client.currentScreen.getClass() == TitleScreen.class) {
                client.setScreen(new MainMenuScreen());
            }
            while (menuKey.wasPressed()) client.setScreen(new MenuScreen());

            // red box on the entity under the crosshair (within normal reach)
            Entity target = client.targetedEntity;
            if (Config.INSTANCE.hitbox && target != null && !target.isInvisible()) {
                GizmoDrawing.box(target.getBoundingBox(), DrawStyle.stroked(0xFFFF0000));
            }
        });

        // button on the vanilla title screen to go back to the client screen
        ScreenEvents.AFTER_INIT.register((client, screen, w, h) -> {
            if (screen instanceof TitleScreen) {
                Screens.getButtons(screen).add(ButtonWidget.builder(Text.literal("LZ Client"), b -> {
                    vanillaTitle = false;
                    client.setScreen(new MainMenuScreen());
                }).dimensions(4, 4, 70, 20).build());
            }
        });

        HudElementRegistry.replaceElement(VanillaHudElements.CROSSHAIR, original -> (ctx, tickCounter) -> {
            if (Config.INSTANCE.crosshair == 0) original.render(ctx, tickCounter);
            else Hud.crosshair(ctx);
        });

        HudElementRegistry.addLast(Identifier.of("chrisxdddd", "hud"), (ctx, tickCounter) -> {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.options.hudHidden || mc.currentScreen instanceof HudEditorScreen) return;
            Hud.render(ctx, mc);
        });
    }
}
