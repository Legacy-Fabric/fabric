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

package net.legacyfabric.fabric.test.mixin.effect;

import java.util.Random;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.ThornsEnchantment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.living.LivingEntity;
import net.minecraft.entity.living.effect.StatusEffectInstance;

import net.legacyfabric.fabric.test.registry.RegistryTest;

@Mixin(ThornsEnchantment.class)
public class ThornsEnchantmentMixin {
	@Inject(method = "applyDamageWildcard", at = @At("RETURN"))
	private static void lf$applyEffect(Entity attacker, LivingEntity entity, Random random, CallbackInfo ci) {
		if (attacker instanceof LivingEntity && EnchantmentHelper.getEquipmentWithEnchantment(RegistryTest.ENCHANTMENT, (LivingEntity) attacker) != null) {
			((LivingEntity) attacker).addStatusEffect(new StatusEffectInstance(RegistryTest.EFFECT.id, 50, 10));
		}
	}
}
