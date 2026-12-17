package net.jahus.saddlestack;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Items;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;


public class SaddleStack implements ModInitializer {

	static public int SADDLE_MAX_STACK_SIZE = 16;

	public static final String MOD_ID = "saddlestack";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

		DefaultItemComponentEvents.MODIFY.register(context ->
			context.modify(Items.SADDLE, builder ->
				builder.set(DataComponents.MAX_STACK_SIZE, SADDLE_MAX_STACK_SIZE)
			)
		);

		LOGGER.info("Saddles are now stackable (%d)!".formatted(SADDLE_MAX_STACK_SIZE));
	}
}
