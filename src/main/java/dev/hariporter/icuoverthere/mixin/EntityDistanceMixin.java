package dev.hariporter.icuoverthere.mixin;

import dev.hariporter.icuoverthere.ISeeYouOverThere;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(EntityRenderer.class)
public abstract class EntityDistanceMixin {
    @Redirect(method="shouldRender(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/client/renderer/culling/Frustum;DDD)Z",
       at=@At(value="INVOKE",target="Lnet/minecraft/world/entity/Entity;shouldRender(DDD)Z"),require=1,allow=1)
    private boolean icuoverthere$scaleOnlyNativeDistance(Entity entity,double x,double y,double z){
        double d2=entity.distanceToSqr(x,y,z), t=ISeeYouOverThere.tangent();
        int min=ISeeYouOverThere.entityMin(), max=ISeeYouOverThere.entityMax();
        if(d2>(double)max*max)return false;
        return d2*t*t<=(double)min*min||entity.shouldRender(Mth.lerp(t,entity.getX(),x),Mth.lerp(t,entity.getY(),y),Mth.lerp(t,entity.getZ(),z));
    }
}
