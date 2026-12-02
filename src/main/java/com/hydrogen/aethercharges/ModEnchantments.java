package com.hydrogen.aethercharges;

import com.hydrogen.aethercharges.item.CrystalScepterItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

/**
 * 1.20.1 没有数据驱动附魔，三个附魔在这里注册；花费与上限照抄 1.21.1 分支的 JSON。
 */
public final class ModEnchantments {
    public static final DeferredRegister<Enchantment> ENCHANTMENTS =
            DeferredRegister.create(Registries.ENCHANTMENT, AetherCharges.MODID);

    public static final EnchantmentCategory SCEPTER =
            EnchantmentCategory.create("AETHER_CHARGES_SCEPTER", item -> item instanceof CrystalScepterItem);

    // weight 5 对应 UNCOMMON，weight 2 对应 RARE
    public static final RegistryObject<Enchantment> EMPOWERMENT = ENCHANTMENTS.register("empowerment",
            () -> new ScepterEnchantment(Enchantment.Rarity.UNCOMMON, 3, 15, 45));
    public static final RegistryObject<Enchantment> SWIFT = ENCHANTMENTS.register("swift",
            () -> new ScepterEnchantment(Enchantment.Rarity.UNCOMMON, 3, 12, 40));
    public static final RegistryObject<Enchantment> VOLLEY = ENCHANTMENTS.register("volley",
            () -> new ScepterEnchantment(Enchantment.Rarity.RARE, 1, 20, 50));

    public static int level(Level level, RegistryObject<Enchantment> enchantment, ItemStack stack) {
        return EnchantmentHelper.getItemEnchantmentLevel(enchantment.get(), stack);
    }

    /**
     * 读等级并按附魔自己定义的上限钳制：古卷、神化之类的“超等级”不会让数值失控。
     */
    public static int clamped(Level level, RegistryObject<Enchantment> enchantment, ItemStack stack) {
        Enchantment value = enchantment.get();
        return Math.min(EnchantmentHelper.getItemEnchantmentLevel(value, stack), value.getMaxLevel());
    }

    private static final class ScepterEnchantment extends Enchantment {
        private static final int PER_LEVEL = 25;
        private final int maxLevel;
        private final int minBase;
        private final int maxBase;

        private ScepterEnchantment(Rarity rarity, int maxLevel, int minBase, int maxBase) {
            super(rarity, SCEPTER, new EquipmentSlot[]{EquipmentSlot.MAINHAND});
            this.maxLevel = maxLevel;
            this.minBase = minBase;
            this.maxBase = maxBase;
        }

        @Override
        public int getMaxLevel() {
            return maxLevel;
        }

        @Override
        public int getMinCost(int level) {
            return minBase + PER_LEVEL * (level - 1);
        }

        @Override
        public int getMaxCost(int level) {
            return maxBase + PER_LEVEL * (level - 1);
        }

        // 1.21.1 分支里这三个附魔不在 in_enchanting_table / tradeable / on_random_loot 标签里：
        // 只靠本模组注入的附魔书获得。这里照样关掉附魔台、村民交易与随机战利品。
        @Override
        public boolean isTreasureOnly() {
            return true;
        }

        @Override
        public boolean isTradeable() {
            return false;
        }

        @Override
        public boolean isDiscoverable() {
            return false;
        }
    }

    private ModEnchantments() {
    }
}
