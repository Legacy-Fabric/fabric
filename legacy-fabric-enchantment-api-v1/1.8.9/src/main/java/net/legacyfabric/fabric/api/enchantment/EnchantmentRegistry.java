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

package net.legacyfabric.fabric.api.enchantment;

import java.util.Set;

import net.ornithemc.osl.core.api.util.NamespacedIdentifier;
import net.ornithemc.osl.registries.api.registry.Registry;
import net.ornithemc.osl.registries.api.registry.RegistryKeys;
import net.ornithemc.osl.registries.api.registry.ResourceKey;

import net.minecraft.enchantment.Enchantment;

/**
 * @deprecated Use {@link net.ornithemc.osl.enchantments.api.EnchantmentRegistry} instead.
 */
@Deprecated
public final class EnchantmentRegistry {
	@Deprecated
	public static final ResourceKey<Registry<Enchantment>> KEY = RegistryKeys.ENCHANTMENT;
	@Deprecated
	public static final Registry<Enchantment> REGISTRY = net.ornithemc.osl.enchantments.api.EnchantmentRegistry.REGISTRY;

	@Deprecated
	public static int getId(Enchantment enchantment) {
		return net.ornithemc.osl.enchantments.api.EnchantmentRegistry.getId(enchantment);
	}

	@Deprecated
	public static NamespacedIdentifier getIdentifier(Enchantment enchantment) {
		return net.ornithemc.osl.enchantments.api.EnchantmentRegistry.getIdentifier(enchantment);
	}

	@Deprecated
	public static ResourceKey<Enchantment> getKey(Enchantment enchantment) {
		return net.ornithemc.osl.enchantments.api.EnchantmentRegistry.getKey(enchantment);
	}

	@Deprecated
	public static Enchantment getEnchantment(int id) {
		return net.ornithemc.osl.enchantments.api.EnchantmentRegistry.getEnchantment(id);
	}

	@Deprecated
	public static Enchantment getEnchantment(NamespacedIdentifier identifier) {
		return net.ornithemc.osl.enchantments.api.EnchantmentRegistry.getEnchantment(identifier);
	}

	@Deprecated
	public static Enchantment getEnchantment(ResourceKey<Enchantment> key) {
		return net.ornithemc.osl.enchantments.api.EnchantmentRegistry.getEnchantment(key);
	}

	@Deprecated
	public static Set<NamespacedIdentifier> identifierSet() {
		return net.ornithemc.osl.enchantments.api.EnchantmentRegistry.identifierSet();
	}

	@Deprecated
	public static Set<ResourceKey<Enchantment>> keySet() {
		return net.ornithemc.osl.enchantments.api.EnchantmentRegistry.keySet();
	}

	@Deprecated
	public static <T extends Enchantment> T register(NamespacedIdentifier identifier, T enchantment) {
		return net.ornithemc.osl.enchantments.api.EnchantmentRegistry.register(identifier, enchantment);
	}

	@Deprecated
	public static <T extends Enchantment> T register(ResourceKey<Enchantment> key, T enchantment) {
		return net.ornithemc.osl.enchantments.api.EnchantmentRegistry.register(key, enchantment);
	}
}
