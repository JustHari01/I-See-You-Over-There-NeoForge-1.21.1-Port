package dev.hariporter.icuoverthere.mixin;

import dev.hariporter.icuoverthere.ISeeYouOverThere;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(BlockEntityRenderDispatcher.class)
public abstract class BlockDistanceMixin {
    @Redirect(method="render(Lnet/minecraft/world/level/block/entity/BlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;)V",
       at=@At(value="INVOKE",target="Lnet/minecraft/client/renderer/blockentity/BlockEntityRenderer;shouldRender(Lnet/minecraft/world/level/block/entity/BlockEntity;Lnet/minecraft/world/phys/Vec3;)Z"),require=1,allow=1)
    private boolean icuoverthere$scaleNativeBlockDistance(BlockEntityRenderer<BlockEntity> renderer,BlockEntity block,Vec3 camera){
        double t=ISeeYouOverThere.tangent();
        Vec3 center=Vec3.atCenterOf(block.getBlockPos());
        int min=ISeeYouOverThere.blockMin();
        return center.distanceToSqr(camera)*t*t<=(double)min*min||renderer.shouldRender(block,center.lerp(camera,t));
    }
}
