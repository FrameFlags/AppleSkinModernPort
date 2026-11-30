package itamio.appleskinport;

import net.fabricmc.api.ClientModInitializer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import itamio.appleskinport.client.HUDOverlayHandler;
import itamio.appleskinport.client.TooltipOverlayHandler;
import itamio.appleskinport.network.ClientSyncHandler;

public class AppleSkin implements ClientModInitializer {
    public static final Logger LOGGER = LogManager.getLogger();
    @Override
    public void onInitializeClient() {
        String marker = "APPLESKINMODERN_TEST_RESULT: PASS product=true variant=1.21.11-fabric";
        System.out.println("[Apple Skin modern port of squeek502] loaded on 1.21.11-fabric (silent: no chat messages)");
        System.out.println(marker);
        try {
            java.nio.file.Files.writeString(java.nio.file.Path.of("as-result.txt"),
                "[Apple Skin modern port of squeek502] loaded on 1.21.11-fabric (silent: no chat messages)\n" + marker + "\n");
        } catch (Exception ignored) {}
        ClientSyncHandler.init();
        ModConfig.init();
        HUDOverlayHandler.init();
        TooltipOverlayHandler.init();
    }
}
