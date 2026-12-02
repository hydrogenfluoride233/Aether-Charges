package com.hydrogen.aethercharges.loot;

import com.hydrogen.aethercharges.AetherCharges;
import com.mojang.serialization.Codec;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModLootModifiers {
    public static final DeferredRegister<Codec<? extends IGlobalLootModifier>> SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, AetherCharges.MODID);

    public static final RegistryObject<Codec<AddTableModifier>> ADD_TABLE =
            SERIALIZERS.register("add_table", AddTableModifier.CODEC);

    private ModLootModifiers() {
    }
}
