package net.legacyfabric.fabric.impl.effect;

import net.ornithemc.osl.effects.api.StatusEffectEvents;
import net.ornithemc.osl.entrypoints.api.ModInitializer;

public class StatusEffectEventsImpl implements ModInitializer {
	@Override
	public void init() {
		StatusEffectEvents.REGISTER_STATUS_EFFECTS.register(() -> net.legacyfabric.fabric.api.effect.StatusEffectEvents.REGISTER_EFFECTS.invoker().run());
	}
}
