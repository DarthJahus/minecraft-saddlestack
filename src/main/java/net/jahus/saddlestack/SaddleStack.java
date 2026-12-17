package net.jahus.saddlestack;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(SaddleStack.MOD_ID)
public class SaddleStack {
	public static int SADDLE_MAX_STACK_SIZE = 16;

	public static final String MOD_ID = "saddlestack";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public SaddleStack(IEventBus modBus) {
		modBus.addListener(this::onModifyDefaultComponents);
	}

	private void onModifyDefaultComponents(ModifyDefaultComponentsEvent event) {
		event.modify(Items.SADDLE, (components, context, item) ->
				components.set(DataComponents.MAX_STACK_SIZE, SADDLE_MAX_STACK_SIZE));
		LOGGER.info("Saddles are now stackable (%d)!".formatted(SADDLE_MAX_STACK_SIZE));
	}
}
