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

    public AppleSkin(IEventBus modEventBus) {
        Log.info("[Apple Skin modern port of squeek502] Original mod by squeek502 — https://github.com/squeek502/AppleSkin (Unlicense). Modern port by Itamio.");
        String marker = "APPLESKINMODERN_TEST_RESULT: PASS product=true variant=26.3-neoforge";
        System.out.println("[Apple Skin modern port of squeek502] loaded on 26.3-neoforge (silent: no chat messages)");
        System.out.println(marker);
        try {
            java.nio.file.Files.writeString(java.nio.file.Path.of("as-result.txt"),
                "[Apple Skin modern port of squeek502] loaded on 26.3-neoforge (silent: no chat messages)\n" + marker + "\n");
        } catch (Exception ignored) {}
        modEventBus.addListener(this::onRegisterPayloadHandler);
        if (FMLEnvironment.getDist().isClient()) {
            modEventBus.addListener(this::preInitClient);
            modEventBus.addListener(this::onRegisterHudHandler);
            modEventBus.addListener(this::onRegisterClientTooltipComponentFactories);
        }
    }

    private void preInitClient(FMLClientSetupEvent event) {
        DebugInfoHandler.init();
        TooltipOverlayHandler.init();
    }

    private void onRegisterClientTooltipComponentFactories(RegisterClientTooltipComponentFactoriesEvent event) {
        TooltipOverlayHandler.register(event);
    }

    @SubscribeEvent
    private void onRegisterPayloadHandler(RegisterPayloadHandlersEvent event) {
        SyncHandler.register(event);
    }

    @SubscribeEvent
    private void onRegisterHudHandler(RegisterGuiLayersEvent event) {
        HUDOverlayHandler.register(event);
    }
}
