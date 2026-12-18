package dev.hariporter.icuoverthere;

import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

/** NeoForge adaptation of the original MIT I see you over there! by Estecka. */
@Mod("icuoverthere")
public final class ISeeYouOverThere {
    private static final ModConfigSpec.Builder B=new ModConfigSpec.Builder();
    private static final ModConfigSpec.BooleanValue FOV=B.comment("Use actual world projection FOV; this does not alter the FOV itself.").define("fovScaling",true);
    private static final ModConfigSpec.BooleanValue LOCAL=B.comment("Enable normal engine tracking adjustment only in a private one-player local world.").define("privateLocalTracking",true);
    private static final ModConfigSpec.IntValue ENTITY_MIN=B.comment("Minimum visible entity radius under ordinary frustum/depth rules.").defineInRange("entity.min",128,0,1024);
    private static final ModConfigSpec.IntValue ENTITY_MAX=B.comment("Hard entity distance cap; never scaled by FOV.").defineInRange("entity.max",512,0,1024);
    private static final ModConfigSpec.IntValue BLOCK_MIN=B.comment("Minimum loaded block renderer distance; native camera/frustum unchanged.").defineInRange("block.min",256,0,1024);
    private static final ModConfigSpec.IntValue BEACON=B.comment("Beacon beam view distance; independent from block.min.").defineInRange("block.beacon",512,0,1024);
    private static final ModConfigSpec SPEC=B.build();
    // Render thread publishes one bounded scalar to the local integrated server.
    private static volatile double zoomTangent=1.0;
    private static volatile double projectionFov=90.0;
    public ISeeYouOverThere(ModContainer container){container.registerConfig(ModConfig.Type.CLIENT,SPEC,"i-see-you-over-there.toml");}
    public static int entityMin(){return SPEC.isLoaded()?ENTITY_MIN.get():128;}
    public static int entityMax(){return SPEC.isLoaded()?ENTITY_MAX.get():512;}
    public static int blockMin(){return SPEC.isLoaded()?BLOCK_MIN.get():256;}
    public static int beacon(){return SPEC.isLoaded()?BEACON.get():512;}
    public static boolean privateTracking(){return SPEC.isLoaded()&&LOCAL.get();}
    public static double tangent(){return zoomTangent;}
    public static double worldFov(){return projectionFov;}
    public static void acceptActualProjection(double fov){
        projectionFov=fov;
        if(!SPEC.isLoaded()||!FOV.get()||!Double.isFinite(fov)||fov<=0.0||fov>=180.0){zoomTangent=1.0;return;}
        double canonical=Math.tan(Math.toRadians(fov*0.5));
        zoomTangent=Math.max(0.01,Math.min(100.0,canonical));
    }
}
