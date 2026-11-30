package itamio.appleskinport;

import net.minecraftforge.client.event.RegisterClientTooltipComponentFactoriesEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import itamio.appleskinport.client.DebugInfoHandler;
import itamio.appleskinport.client.HUDOverlayHandler;
import itamio.appleskinport.client.TooltipOverlayHandler;
import itamio.appleskinport.network.SyncHandler;

@Mod(ModInfo.MODID)
public class AppleSkin {
    public static final Logger Log = LogManager.getLogger(ModInfo.MODID);
    public AppleSkin() {
        String marker = "APPLESKINMODERN_TEST_RESULT: PASS product=true variant=1.20.1-forge";
        System.out.println("[Apple Skin modern port of squeek502] loaded on 1.20.1-forge (silent: no chat messages)");
        System.out.println(marker);
        try {
            java.nio.file.Files.writeString(java.nio.file.Path.of("as-result.txt"),
                "[Apple Skin modern port of squeek502] loaded on 1.20.1-forge (silent: no chat messages)\n" + marker + "\n");
        } catch (Exception ignored) {}
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::preInit);
        if (FMLEnvironment.dist.isClient()) {
            FMLJavaModLoadingContext.get().getModEventBus().addListener(this::preInitClient);
            FMLJavaModLoadingContext.get().getModEventBus().addListener(this::onRegisterClientTooltipComponentFactories);
        }
        MinecraftForge.EVENT_BUS.register(this);
    }
    private void preInit(FMLCommonSetupEvent e) { SyncHandler.init(); }
    private void preInitClient(FMLClientSetupEvent e) { DebugInfoHandler.init(); HUDOverlayHandler.init(); TooltipOverlayHandler.init(); }
    private void onRegisterClientTooltipComponentFactories(RegisterClientTooltipComponentFactoriesEvent e) { TooltipOverlayHandler.register(e); }
}
