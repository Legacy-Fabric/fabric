package net.legacyfabric.fabric.impl.enchantment;

import net.ornithemc.osl.enchantments.api.EnchantmentEvents;
import net.ornithemc.osl.entrypoints.api.ModInitializer;

public class EnchantmentEventsImpl implements ModInitializer {
	@Override
	public void init() {
		EnchantmentEvents.REGISTER_ENCHANTMENTS.register(() -> net.legacyfabric.fabric.api.enchantment.EnchantmentEvents.REGISTER_ENCHANTMENTS.invoker().run());
	}
}
