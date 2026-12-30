package chrisxdddd.mixin;

import chrisxdddd.ChrisClient;
import chrisxdddd.Config;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public class ZoomMixin {
    @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
    private void zoom(Camera camera, float tickProgress, boolean changingFov, CallbackInfoReturnable<Float> cir) {
        if (changingFov && ChrisClient.zoomKey.isPressed()) {
            cir.setReturnValue(cir.getReturnValueF() / Config.INSTANCE.zoom);
        }
    }
}
