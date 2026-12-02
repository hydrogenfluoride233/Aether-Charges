package com.hydrogen.aethercharges.loot;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;

/**
 * 只在指定维度生效，用来把战利品限定在天境。
 */
public record InDimensionCondition(ResourceLocation dimension) implements LootItemCondition {
    @Override
    public boolean test(LootContext context) {
        return context.getLevel().dimension().location().equals(dimension);
    }

    @Override
    public LootItemConditionType getType() {
        return ModLootConditions.IN_DIMENSION.get();
    }

    public static final class Serializer implements net.minecraft.world.level.storage.loot.Serializer<InDimensionCondition> {
        @Override
        public void serialize(JsonObject json, InDimensionCondition condition, JsonSerializationContext context) {
            json.addProperty("dimension", condition.dimension().toString());
        }

        @Override
        public InDimensionCondition deserialize(JsonObject json, JsonDeserializationContext context) {
            return new InDimensionCondition(new ResourceLocation(GsonHelper.getAsString(json, "dimension")));
        }
    }
}
