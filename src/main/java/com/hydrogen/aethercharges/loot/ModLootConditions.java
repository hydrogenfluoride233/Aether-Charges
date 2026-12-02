package com.hydrogen.aethercharges.loot;

import com.hydrogen.aethercharges.AetherCharges;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class ModLootConditions {
    public static final DeferredRegister<LootItemConditionType> CONDITIONS =
            DeferredRegister.create(Registries.LOOT_CONDITION_TYPE, AetherCharges.MODID);

    public static final RegistryObject<LootItemConditionType> MODS_LOADED =
            CONDITIONS.register("mods_loaded", () -> new LootItemConditionType(new ModsLoadedCondition.Serializer()));

    public static final RegistryObject<LootItemConditionType> IN_DIMENSION =
            CONDITIONS.register("in_dimension", () -> new LootItemConditionType(new InDimensionCondition.Serializer()));

    private ModLootConditions() {
    }
}
