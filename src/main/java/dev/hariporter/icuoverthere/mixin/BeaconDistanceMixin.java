package dev.hariporter.icuoverthere.mixin;

import dev.hariporter.icuoverthere.ISeeYouOverThere;
import net.minecraft.client.renderer.blockentity.BeaconRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BeaconRenderer.class)
public abstract class BeaconDistanceMixin {
    @Inject(method="getViewDistance()I",at=@At("RETURN"),cancellable=true,require=1,allow=1)
    private void icuoverthere$independentBeaconRadius(CallbackInfoReturnable<Integer> ci){
        ci.setReturnValue(ISeeYouOverThere.beacon());
    }
}
