package dev.hariporter.icuoverthere.mixin;

import dev.hariporter.icuoverthere.ISeeYouOverThere;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Local-only; downstream native view-distance cap, broadcast rules and chunk tracking stay untouched. */
@Mixin(targets="net.minecraft.server.level.ChunkMap$TrackedEntity")
public abstract class PrivateTrackingMixin {
    @Shadow @Final private Entity entity;

    @Inject(method="scaledRange(I)I",at=@At("RETURN"),cancellable=true,require=1,allow=1)
    private void icuoverthere$privateWorldRange(int rawRange,CallbackInfoReturnable<Integer> ci){
        if(!ISeeYouOverThere.privateTracking()||!(this.entity.level() instanceof ServerLevel l)
           ||!(l.getServer() instanceof IntegratedServer server)||server.isPublished()||server.getPlayerList().getPlayers().size()!=1
           ||!server.isSingleplayerOwner(server.getPlayerList().getPlayers().get(0).getGameProfile()))return;
        int original=ci.getReturnValueI(), max=ISeeYouOverThere.entityMax();
        if(original>=max){ci.setReturnValue(max);return;}
        double adjusted=Math.max(original,ISeeYouOverThere.entityMin())/ISeeYouOverThere.tangent();
        ci.setReturnValue((int)Math.min(max,adjusted));
    }
}
