package itamio.appleskinport;

import net.fabricmc.api.ModInitializer;
import itamio.appleskinport.network.SyncHandler;

public class AppleSkinCommon implements ModInitializer
{
	@Override
	public void onInitialize()
	{
		SyncHandler.init();
	}
}
