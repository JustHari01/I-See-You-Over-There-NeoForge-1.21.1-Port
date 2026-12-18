package dev.hariporter.icuoverthere.mixin;

import dev.hariporter.icuoverthere.ISeeYouOverThere;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(GameRenderer.class)
public abstract class ProjectionFovMixin {
    @Shadow private double getFov(Camera camera,float partial,boolean applyOptions){throw new AssertionError();}
    @Redirect(method="renderLevel(Lnet/minecraft/client/DeltaTracker;)V",
       at=@At(value="INVOKE",target="Lnet/minecraft/client/renderer/GameRenderer;getFov(Lnet/minecraft/client/Camera;FZ)D",ordinal=0),
       require=1,allow=1)
    private double icuoverthere$readActualProjection(GameRenderer same,Camera camera,float partial,boolean applyOptions){
        double exact=this.getFov(camera,partial,applyOptions);
        if(applyOptions)ISeeYouOverThere.acceptActualProjection(exact);
        return exact;
    }
}
