package chrisxdddd;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.*;
import net.minecraft.particle.ParticlesMode;

public class FpsBoost {
    public static void toggle() {
        MinecraftClient mc = MinecraftClient.getInstance();
        GameOptions o = mc.options;
        Config c = Config.INSTANCE;
        c.boost = !c.boost;
        if (c.boost) {
            c.oldClouds = o.getCloudRenderMode().getValue().name();
            c.oldParticles = o.getParticles().getValue().name();
            c.oldShadows = o.getEntityShadows().getValue();
            c.oldAo = o.getAo().getValue();
            c.oldView = o.getViewDistance().getValue();
            c.oldSim = o.getSimulationDistance().getValue();
            c.oldBlend = o.getBiomeBlendRadius().getValue();

            o.getCloudRenderMode().setValue(CloudRenderMode.OFF);
            o.getParticles().setValue(ParticlesMode.MINIMAL);
            o.getEntityShadows().setValue(false);
            o.getAo().setValue(false);
            o.getViewDistance().setValue(Math.min(c.oldView, 8));
            o.getSimulationDistance().setValue(5);
            o.getBiomeBlendRadius().setValue(0);
        } else {
            o.getCloudRenderMode().setValue(CloudRenderMode.valueOf(c.oldClouds));
            o.getParticles().setValue(ParticlesMode.valueOf(c.oldParticles));
            o.getEntityShadows().setValue(c.oldShadows);
            o.getAo().setValue(c.oldAo);
            o.getViewDistance().setValue(c.oldView);
            o.getSimulationDistance().setValue(c.oldSim);
            o.getBiomeBlendRadius().setValue(c.oldBlend);
        }
        o.write();
        if (mc.world != null) mc.worldRenderer.reload();
        Config.save();
    }
}
