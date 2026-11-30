package itamio.appleskinport.mixin;

import net.minecraft.entity.player.HungerManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import itamio.appleskinport.helpers.ExhaustionHelper;

@Mixin(HungerManager.class)
public class HungerManagerMixin implements ExhaustionHelper.ExhaustionManipulator
{
	@Shadow
	private float exhaustion;

	@Override
	public void setExhaustion(float value)
	{
		this.exhaustion = value;
	}

	@Override
	public float getExhaustion()
	{
		return this.exhaustion;
	}
}
