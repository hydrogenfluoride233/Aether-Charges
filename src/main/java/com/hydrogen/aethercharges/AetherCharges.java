package com.hydrogen.aethercharges;

import com.hydrogen.aethercharges.loot.ModLootConditions;
import com.hydrogen.aethercharges.loot.ModLootModifiers;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(AetherCharges.MODID)
public class AetherCharges {
    public static final String MODID = "aether_charges";

    public AetherCharges() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(modBus);
        ModItems.TABS.register(modBus);
        ModEntities.ENTITIES.register(modBus);
        ModEnchantments.ENCHANTMENTS.register(modBus);
        ModLootConditions.CONDITIONS.register(modBus);
        ModLootModifiers.SERIALIZERS.register(modBus);
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }
}
