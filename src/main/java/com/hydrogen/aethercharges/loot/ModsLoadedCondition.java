package com.hydrogen.aethercharges.loot;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.minecraftforge.fml.ModList;

import java.util.ArrayList;
import java.util.List;

/**
 * 按“这些模组是否全部加载”决定战利品是否注入。
 * loaded=true：全都装了才生效；loaded=false：只要有一个没装就生效。
 */
public record ModsLoadedCondition(List<String> mods, boolean loaded) implements LootItemCondition {
    @Override
    public boolean test(LootContext context) {
        boolean all = mods.stream().allMatch(id -> ModList.get().isLoaded(id));
        return all == loaded;
    }

    @Override
    public LootItemConditionType getType() {
        return ModLootConditions.MODS_LOADED.get();
    }

    public static final class Serializer implements net.minecraft.world.level.storage.loot.Serializer<ModsLoadedCondition> {
        @Override
        public void serialize(JsonObject json, ModsLoadedCondition condition, JsonSerializationContext context) {
            JsonArray array = new JsonArray();
            condition.mods().forEach(array::add);
            json.add("mods", array);
            json.addProperty("loaded", condition.loaded());
        }

        @Override
        public ModsLoadedCondition deserialize(JsonObject json, JsonDeserializationContext context) {
            List<String> mods = new ArrayList<>();
            for (JsonElement element : GsonHelper.getAsJsonArray(json, "mods")) {
                mods.add(GsonHelper.convertToString(element, "mod"));
            }
            return new ModsLoadedCondition(List.copyOf(mods), GsonHelper.getAsBoolean(json, "loaded", true));
        }
    }
}
