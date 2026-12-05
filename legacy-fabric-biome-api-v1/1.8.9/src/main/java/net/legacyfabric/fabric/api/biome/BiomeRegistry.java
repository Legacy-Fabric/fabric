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

package net.legacyfabric.fabric.api.biome;

import java.util.Set;

import net.ornithemc.osl.core.api.util.NamespacedIdentifier;
import net.ornithemc.osl.registries.api.registry.Registry;
import net.ornithemc.osl.registries.api.registry.RegistryKeys;
import net.ornithemc.osl.registries.api.registry.ResourceKey;

import net.minecraft.world.biome.Biome;

/**
 * @deprecated Use {@link net.ornithemc.osl.biomes.api.BiomeRegistry}
 */
@Deprecated
public final class BiomeRegistry {
	@Deprecated
	public static final ResourceKey<Registry<Biome>> KEY = RegistryKeys.BIOME;
	@Deprecated
	public static final Registry<Biome> REGISTRY = Biome.REGISTRY;

	@Deprecated
	public static int getId(Biome biome) {
		return net.ornithemc.osl.biomes.api.BiomeRegistry.getId(biome);
	}

	@Deprecated
	public static NamespacedIdentifier getIdentifier(Biome biome) {
		return net.ornithemc.osl.biomes.api.BiomeRegistry.getIdentifier(biome);
	}

	@Deprecated
	public static ResourceKey<Biome> getKey(Biome biome) {
		return net.ornithemc.osl.biomes.api.BiomeRegistry.getKey(biome);
	}

	@Deprecated
	public static Biome getBiome(int id) {
		return net.ornithemc.osl.biomes.api.BiomeRegistry.getBiome(id);
	}

	@Deprecated
	public static Biome getBiome(NamespacedIdentifier identifier) {
		return net.ornithemc.osl.biomes.api.BiomeRegistry.getBiome(identifier);
	}

	@Deprecated
	public static Biome getBiome(ResourceKey<Biome> key) {
		return net.ornithemc.osl.biomes.api.BiomeRegistry.getBiome(key);
	}

	@Deprecated
	public static Set<NamespacedIdentifier> identifierSet() {
		return net.ornithemc.osl.biomes.api.BiomeRegistry.identifierSet();
	}

	@Deprecated
	public static Set<ResourceKey<Biome>> keySet() {
		return net.ornithemc.osl.biomes.api.BiomeRegistry.keySet();
	}

	@Deprecated
	public static <T extends Biome> T register(NamespacedIdentifier identifier, T type) {
		return net.ornithemc.osl.biomes.api.BiomeRegistry.register(identifier, type);
	}

	@Deprecated
	public static <T extends Biome> T register(ResourceKey<Biome> key, T type) {
		return net.ornithemc.osl.biomes.api.BiomeRegistry.register(key, type);
	}
}
