package chrisxdddd;

import com.google.gson.Gson;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.Files;
import java.nio.file.Path;

public class Config {
    public boolean showFps = true, showXyz = true, boost = false;
    public int fpsX = 5, fpsY = 5, xyzX = 5, xyzY = 20;
    // video settings saved before FPS boost, so they can be restored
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
