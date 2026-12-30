package chrisxdddd;

import com.google.gson.Gson;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.Files;
import java.nio.file.Path;

public class Config {
    // HUD order: FPS, XYZ, Ping, Food saturation, Keystrokes
    public boolean[] show = {true, true, true, true, true};
    public int[][] pos = {{5, 5}, {5, 17}, {5, 29}, {5, 41}, {5, 56}};
    public boolean boost = false, hitbox = true;
    public int zoom = 4, crosshair = 0;
    // video settings saved before FPS boost
    public String oldClouds, oldParticles;
    public boolean oldShadows, oldAo;
    public int oldView, oldSim, oldBlend;

    public static Config INSTANCE = new Config();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("chrisxdddd.json");

    public static void load() {
        try {
            if (Files.exists(FILE)) {
                Config c = new Gson().fromJson(Files.readString(FILE), Config.class);
                if (c != null) INSTANCE = c;
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static void save() {
        try { Files.writeString(FILE, new Gson().toJson(INSTANCE)); }
        catch (Exception e) { e.printStackTrace(); }
    }
}
