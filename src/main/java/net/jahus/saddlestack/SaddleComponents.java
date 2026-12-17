package net.jahus.saddlestack;

import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;

public final class SaddleComponents {
	static public int SADDLE_MAX_STACK_SIZE = 16;

	public static final DataComponentMap STACK_16 = DataComponentMap.builder()
			.set(DataComponents.MAX_STACK_SIZE, SADDLE_MAX_STACK_SIZE)
			.build();

	private SaddleComponents() {}
}
