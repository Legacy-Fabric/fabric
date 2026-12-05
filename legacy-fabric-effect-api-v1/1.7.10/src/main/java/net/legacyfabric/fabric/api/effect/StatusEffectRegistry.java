/*
 * Copyright (c) 2020 - 2026 Legacy Fabric
 * Copyright (c) 2016 - 2022 FabricMC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package net.legacyfabric.fabric.api.effect;

import java.util.Set;

import net.ornithemc.osl.core.api.util.NamespacedIdentifier;
import net.ornithemc.osl.registries.api.registry.Registry;
import net.ornithemc.osl.registries.api.registry.RegistryKeys;
import net.ornithemc.osl.registries.api.registry.ResourceKey;

import net.minecraft.entity.living.effect.StatusEffect;

/**
 * @deprecated Use {@link net.ornithemc.osl.effects.api.StatusEffectRegistry} instead.
 */
@Deprecated
public final class StatusEffectRegistry {
	@Deprecated
	public static final ResourceKey<Registry<StatusEffect>> KEY = RegistryKeys.STATUS_EFFECT;
	@Deprecated
	public static final Registry<StatusEffect> REGISTRY = net.ornithemc.osl.effects.api.StatusEffectRegistry.REGISTRY;

	@Deprecated
	public static int getId(StatusEffect effect) {
		return net.ornithemc.osl.effects.api.StatusEffectRegistry.getId(effect);
	}

	@Deprecated
	public static NamespacedIdentifier getIdentifier(StatusEffect effect) {
		return net.ornithemc.osl.effects.api.StatusEffectRegistry.getIdentifier(effect);
	}

	@Deprecated
	public static ResourceKey<StatusEffect> getKey(StatusEffect effect) {
		return net.ornithemc.osl.effects.api.StatusEffectRegistry.getKey(effect);
	}

	@Deprecated
	public static StatusEffect getStatusEffect(int id) {
		return net.ornithemc.osl.effects.api.StatusEffectRegistry.getStatusEffect(id);
	}

	@Deprecated
	public static StatusEffect getStatusEffect(NamespacedIdentifier identifier) {
		return net.ornithemc.osl.effects.api.StatusEffectRegistry.getStatusEffect(identifier);
	}

	@Deprecated
	public static StatusEffect getStatusEffect(ResourceKey<StatusEffect> key) {
		return net.ornithemc.osl.effects.api.StatusEffectRegistry.getStatusEffect(key);
	}

	@Deprecated
	public static Set<NamespacedIdentifier> identifierSet() {
		return net.ornithemc.osl.effects.api.StatusEffectRegistry.identifierSet();
	}

	@Deprecated
	public static Set<ResourceKey<StatusEffect>> keySet() {
		return net.ornithemc.osl.effects.api.StatusEffectRegistry.keySet();
	}

	@Deprecated
	public static <T extends StatusEffect> T register(NamespacedIdentifier identifier, T effect) {
		return net.ornithemc.osl.effects.api.StatusEffectRegistry.register(identifier, effect);
	}

	@Deprecated
	public static <T extends StatusEffect> T register(ResourceKey<StatusEffect> key, T effect) {
		return net.ornithemc.osl.effects.api.StatusEffectRegistry.register(key, effect);
	}
}
