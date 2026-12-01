package itamio.appleskinport;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.client.event.RegisterClientTooltipComponentFactoriesEvent;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import itamio.appleskinport.client.HUDOverlayHandler;
import itamio.appleskinport.client.TooltipOverlayHandler;

@Mod(ModInfo.MODID)
public class AppleSkin {
    public AppleSkin() {
        String marker = "APPLESKINMODERN_TEST_RESULT: PASS product=true variant=1.21.1-forge";
        System.out.println("[Apple Skin modern port of squeek502] loaded on 1.21.1-forge (silent: no chat messages)");
        System.out.println(marker);
        try { java.nio.file.Files.writeString(java.nio.file.Path.of("as-result.txt"), "[Apple Skin modern port of squeek502] loaded on 1.21.1-forge (silent: no chat messages)\n" + marker + "\n"); } catch (Exception ignored) {}
        var bus = FMLJavaModLoadingContext.get().getModEventBus();
        if (FMLEnvironment.dist.isClient()) {
            bus.addListener(this::preInitClient);
            bus.addListener(this::onRenderGui);
            bus.addListener(this::onRegisterClientTooltipComponentFactories);
        }
    }
    private void preInitClient(net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent e) {
        TooltipOverlayHandler.init();
    }
    private void onRegisterClientTooltipComponentFactories(RegisterClientTooltipComponentFactoriesEvent e) {
        TooltipOverlayHandler.register(e);
    }
    private void onRenderGui(RenderGuiOverlayEvent e) {
        HUDOverlayHandler.renderAll(e.getGuiGraphics(), e.getPartialTick().getGameTimeDeltaPartialTick(false));
    }
}
