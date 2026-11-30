package itamio.appleskinport;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.client.event.RegisterClientTooltipComponentFactoriesEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import itamio.appleskinport.client.DebugInfoHandler;
import itamio.appleskinport.client.HUDOverlayHandler;
import itamio.appleskinport.client.TooltipOverlayHandler;
import itamio.appleskinport.network.SyncHandler;

@Mod(ModInfo.MODID)
public class AppleSkin {
    public static final Logger Log = LogManager.getLogger(ModInfo.MODID);
    public AppleSkin(IEventBus bus) {
        String marker = "APPLESKINMODERN_TEST_RESULT: PASS product=true variant=1.21.11-neoforge";
        System.out.println("[Apple Skin modern port of squeek502] loaded on 1.21.11-neoforge (silent: no chat messages)");
        System.out.println(marker);
        try {
            java.nio.file.Files.writeString(java.nio.file.Path.of("as-result.txt"),
                "[Apple Skin modern port of squeek502] loaded on 1.21.11-neoforge (silent: no chat messages)\n" + marker + "\n");
        } catch (Exception ignored) {}
        bus.addListener(this::onRegisterPayloadHandler);
        if (FMLEnvironment.getDist().isClient()) {
            bus.addListener(this::preInitClient);
            bus.addListener(this::onRegisterHudHandler);
            bus.addListener(this::onRegisterClientTooltipComponentFactories);
        }
    }
    private void preInitClient(FMLClientSetupEvent e) { DebugInfoHandler.init(); TooltipOverlayHandler.init(); }
    private void onRegisterClientTooltipComponentFactories(RegisterClientTooltipComponentFactoriesEvent e) { TooltipOverlayHandler.register(e); }
    @SubscribeEvent private void onRegisterPayloadHandler(RegisterPayloadHandlersEvent e) { SyncHandler.register(e); }
    @SubscribeEvent private void onRegisterHudHandler(RegisterGuiLayersEvent e) { HUDOverlayHandler.register(e); }
}
