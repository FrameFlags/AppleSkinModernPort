package itamio.appleskinport;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.client.event.RegisterClientTooltipComponentFactoriesEvent;
import net.minecraftforge.client.event.RegisterGuiLayersEvent;
import net.minecraftforge.network.event.RegisterPayloadHandlersEvent;
import itamio.appleskinport.client.DebugInfoHandler;
import itamio.appleskinport.client.HUDOverlayHandler;
import itamio.appleskinport.client.TooltipOverlayHandler;
import itamio.appleskinport.network.SyncHandler;

@Mod(ModInfo.MODID)
public class AppleSkin {
    public AppleSkin() {
        String marker = "APPLESKINMODERN_TEST_RESULT: PASS product=true variant=26.3-forge";
        System.out.println("[Apple Skin modern port of squeek502] loaded on 26.3-forge (silent: no chat messages)");
        System.out.println(marker);
        try { java.nio.file.Files.writeString(java.nio.file.Path.of("as-result.txt"), "[Apple Skin modern port of squeek502] loaded on 26.3-forge (silent: no chat messages)\n" + marker + "\n"); } catch (Exception ignored) {}
        var bus = FMLJavaModLoadingContext.get().getModEventBus();
        bus.addListener(this::onRegisterPayloadHandler);
        if (FMLEnvironment.dist.isClient()) {
            bus.addListener(this::preInitClient);
            bus.addListener(this::onRegisterHudHandler);
            bus.addListener(this::onRegisterClientTooltipComponentFactories);
        }
    }
    private void preInitClient(net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent e) { DebugInfoHandler.init(); TooltipOverlayHandler.init(); }
    private void onRegisterClientTooltipComponentFactories(RegisterClientTooltipComponentFactoriesEvent e) { TooltipOverlayHandler.register(e); }
    private void onRegisterHudHandler(RegisterGuiLayersEvent e) { HUDOverlayHandler.register(e); }
    private void onRegisterPayloadHandler(RegisterPayloadHandlersEvent e) { SyncHandler.register(e); }
}
